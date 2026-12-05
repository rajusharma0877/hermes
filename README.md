# SayHi Reader

Android helper for collecting chat text that SayHi exposes through its Accessibility tree, then sharing that text to ChatGPT for Hindi translation and Iraqi Arabic reply help.

## Build APK

1. Open the **Actions** tab in this repository.
2. Select **Build SayHi Reader APK** and choose **Run workflow** on branch `sayhi-reader`.
3. Open the completed run and download the `SayHiReader-debug-apk` artifact.
4. Extract the artifact and install `app-debug.apk` on the Android phone.

The workflow also runs when app source files are pushed to `sayhi-reader`.

## First-time setup

1. Install and open SayHi Reader.
2. Tap **Open Accessibility Settings**.
3. Enable **SayHi Reader overlay**.
4. Open SayHi and enter the group chat. Tap the floating **SR** button.
5. Choose ChatGPT in the Android share sheet and submit the prepared prompt.

## Important limitations

- The app reads only text exposed by SayHi's Android Accessibility tree. If SayHi renders messages as images or hides their text from accessibility, those messages will not be captured.
- It collects the currently exposed screen content, not the entire chat history or messages that have not been loaded.
- Android shares the text to ChatGPT; it does not call a paid API or automatically submit messages. You choose the ChatGPT target and send the request.
- No local AI model, API key, subscription, or paid service is included.
- This is an initial build and must be tested on the target phone and SayHi version.

## Privacy

Text is collected only after the floating button is tapped. Review the text before sharing it. Do not share private group messages without considering the participants' privacy.
