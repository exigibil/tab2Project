# Family Hub app (GT-P5100)

Tiny app that shows /sdcard/FamilyHub/index.html (falls back to the bundled copy).
- Home-screen icon "Family Hub": full-screen hub.
- "Family Hub" screen saver (Daydream): starts when idle/charging, INTERACTIVE (taps work).
- The page's "Exit to Tablet" button calls Android.exit(): closes the hub / ends the daydream.

## Build the APK (pick one)
A) Android Studio: File > Open this folder > Build > Build APK(s). APK: app/build/outputs/apk/debug/app-debug.apk
B) No Android Studio: put this folder in a GitHub repo, open Actions > Build APK > download "FamilyHub-apk".

## Install
adb install -r app-debug.apk
Open "Family Hub" once from the app list and allow Storage.

## Turn on idle Ambient Mode
Settings > Display > Daydream (Screen saver) > select "Family Hub".
"When to daydream": While charging / Docked / Either. It starts when the screen would time out
(Display > Sleep). Tap "Start now" to test.

## Update the hub later
adb push index.html /sdcard/FamilyHub/index.html   (no rebuild needed)
