# 🎙️ PodAgent

> AI 幫你「聽 Podcast → 整理摘要與重點」，使用者不需要真的聽完整集。

---

## ✨ 功能
- 📡 輸入 RSS URL，自動列出Episodes
- ⬇️ 下載 MP3 音訊並透過 FFmpeg 切段
- 🎙️ Whisper STT 語音轉文字
- 🗂️ 向量化後存入 Pinecone VectorStore
- 🤖 做 RAG Pipeline，再由 LLM 生成摘要與重點

---

## 📱 App 畫面流程

```
① 輸入 RSS URL
      ↓
② 選擇單集
      ↓
③ AI 分析中（Loading）
      ↓
④ 摘要 & 重點列表
```

---

## Screenshots
<p align="center">
  <img src="screenshots/podcast_screen.png" width="22%" />
  <img src="screenshots/episode_list_screen.png" width="22%" />
  <img src="screenshots/processing_screen.png" width="22%" />
  <img src="screenshots/summary_screen.png" width="22%" />
</p>

---

## Demo
<p align="center">
  <a href="demo/demo.mp4"><img src="demo/demo.gif" width="270" alt="PodAgent demo" /></a>
</p>

> 點擊動畫可觀看完整 MP4 影片
