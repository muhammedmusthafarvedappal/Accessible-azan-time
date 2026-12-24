# Accessible Azan Time 0.0 (versionCode 31)

Accessibility-first prayer times app. Blind-friendly: every screen works with TalkBack.

## Build
Needs JDK 17, Android build-tools 34 and platform 35.
Adjust the paths in `build.sh` (BT, AJ, JAVAC) and run `./build.sh`.
It produces a signed `AccessibleAzanTime-v0.0.apk`.

Signing: the APK must be signed with the same key as the released builds,
otherwise it will not install over the existing app.

## Audio files you must add
The adhan recordings are not included in this archive (size). Put them in
`res/raw/` with exactly these names:

azan_sunni_1.m4a ... azan_sunni_12.m4a
azan_sunni_makkah_fajr.m4a
fajr_mansoor.m4a
fajr_bahanan.m4a
azan_shia_1.m4a ... azan_shia_6.m4a
asma_audio.m4a   (Asma ul Husna recitation)

Chimes and beeps are included: chime1-4.wav, beep1-4.wav.

## Language strings
`lang/gen.py` regenerates `Lang.java`, `AboutText.java` and `PreviewText.java`
from the JSON files in `lang/`. 33 languages.

## Location and prayer times
`assets/locations.json` holds countries, states, districts (India) and about
23,000 places with coordinates. The app computes the five prayer times from the
chosen place: MWL angles (Fajr 18, Isha 18), Asr with shadow factor 1.
`PrayerCalc.java` does the astronomy, `Places.java` reads the asset, and
`LocationActivity.java` is the picker (country, state, district, place, each
with typed and voice search).
Once a day, if "Automatic location (IP)" is ticked, the app asks
ipapi.co for an approximate position and picks the nearest place. It never
asks for the Android location permission.

## Audio copyright
The source code here is free to read, use and change. The audio it plays is not
covered by that: the adhan recordings belong to their own reciters and
producers, and the chime and beep sounds are credited to their creators. They
are used in the app with credit to them and are not included in this archive.

## What changed in this build
- The log no longer reports a battery-optimization requirement, and the app no
  longer opens the battery-optimization settings page.
- New sound options: Chime 4 (longer, louder) and Beep 4 (one long continuous
  loud beep).
- Location picker with prayer time calculation, daily IP check, INTERNET
  permission, and the About text updated to match.
