require('dotenv').config();
const express = require('express');
const multer = require('multer');
const fs = require('fs');
const axios = require('axios');
const FormData = require('form-data');
const cors = require('cors');

const upload = multer({ dest: 'uploads/' });
const app = express();
app.use(cors());
app.use(express.json());

const OPENAI_KEY = process.env.OPENAI_API_KEY;
const GOOGLE_VISION_KEY = process.env.GOOGLE_VISION_API_KEY;
const APP_KEY = process.env.APP_KEY;
const PORT = process.env.PORT || 8080;

function hasAppKey() {
  return !!APP_KEY && APP_KEY !== 'change_this_to_secure_token';
}

app.use((req, res, next) => {
  if (!hasAppKey()) return next(); // allow if not configured (dev)
  const key = req.headers['x-app-key'] || req.query.app_key;
  if (!key || key !== APP_KEY) return res.status(401).json({ error: 'unauthorized' });
  next();
});

app.get('/', (req, res) => res.send('KH Backend running'));

app.post('/stt', upload.single('file'), async (req, res) => {
  try {
    if (!OPENAI_KEY) return res.status(500).json({ error: 'OPENAI_API_KEY not configured on server' });
    const filePath = req.file.path;
    const form = new FormData();
    form.append('model', 'whisper-1');
    form.append('file', fs.createReadStream(filePath));
    const response = await axios.post('https://api.openai.com/v1/audio/transcriptions', form, {
      headers: { ...form.getHeaders(), 'Authorization': `Bearer ${OPENAI_KEY}` },
      maxBodyLength: 50 * 1024 * 1024
    });
    fs.unlinkSync(filePath);
    return res.json({ transcript: response.data.text || response.data.transcript || '' });
  } catch (err) {
    console.error('STT error', err.response ? err.response.data : err.message);
    return res.status(500).json({ error: 'stt_failed', detail: err.response ? err.response.data : err.message });
  }
});

app.post('/vision', upload.single('file'), async (req, res) => {
  try {
    if (!GOOGLE_VISION_KEY) return res.status(500).json({ error: 'GOOGLE_VISION_API_KEY not configured on server' });
    const filePath = req.file.path;
    const imageBytes = fs.readFileSync(filePath).toString('base64');
    const visionReq = { requests: [{ image: { content: imageBytes }, features: [{ type: 'LABEL_DETECTION', maxResults: 8 }] }] };
    const visionResp = await axios.post(`https://vision.googleapis.com/v1/images:annotate?key=${GOOGLE_VISION_KEY}`, visionReq);
    fs.unlinkSync(filePath);
    const labels = (visionResp.data.responses && visionResp.data.responses[0].labelAnnotations) || [];
    return res.json({ labels: labels.map(l => ({ description: l.description, score: l.score })) });
  } catch (err) {
    console.error('Vision error', err.response ? err.response.data : err.message);
    return res.status(500).json({ error: 'vision_failed', detail: err.response ? err.response.data : err.message });
  }
});

app.listen(PORT, () => console.log(`Server running on port ${PORT}`));
