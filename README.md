# SayHi Reader

A free Android helper for reading the text that SayHi exposes through Android Accessibility, then handing the conversation to ChatGPT for Hindi translation and Iraqi Arabic reply drafting.

## Included in this build

- Floating **SR** button, visible only while SayHi is the active app.
- One-tap collection of currently visible/accessibility-exposed text.
- A prepared ChatGPT prompt requesting line-by-line Hindi translation, Iraqi dialect explanations, speaker/reply context, a short conversation summary, and a suggested Iraqi Arabic reply with Hindi meaning and pronunciation.
- Human approval: review, copy and send the suggested reply yourself.

## Install and use

1. Install the APK from the GitHub Actions artifact.
2. Open SayHi Reader and tap **Enable Accessibility**.
3. Enable **SayHi Reader overlay** in Android Accessibility settings.
4. Open a SayHi chat. The floating **SR** button should appear.
5. Tap **SR**, choose ChatGPT from Android's share sheet, and submit the prepared prompt.
6. Review the translation and suggested reply. Copy the reply, return to SayHi, and send it yourself.

## Important limitations

- This app does not contain an AI model and does not call ChatGPT's API. It relies on the ChatGPT app through Android's share sheet; you must choose ChatGPT and submit the prompt.
- No API key, paid API, subscription purchase, or local model is included. Normal ChatGPT account usage limits still apply.
- Android Accessibility can read only text that SayHi exposes in its accessibility tree. If messages are rendered in a way that hides text, they will not be captured. This build does not include screenshot OCR.
- It reads currently exposed screen content only, not guaranteed full chat history or unloaded messages. The order and speaker labels depend on what SayHi exposes.
- It does not type or send messages in SayHi. You approve and send every reply.
- The app must be tested on the target Infinix Android 10 phone and current SayHi version. A successful APK build does not prove that SayHi exposes its messages to Accessibility.

## Privacy

Text is collected only after you tap the floating button and is then offered to the Android share sheet. Review the content before sharing private conversations.
