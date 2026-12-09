# SevaDarshan — Play Store & AdMob Guide

## Step 1: Free Cloud Build (.apk aur .aab kaise banayein)
Kyunki phone par Android SDK/Java heavy hota hai, aap **GitHub Actions (100% Free)** se `.apk` aur `.aab` bana sakte hain:
1. GitHub par ek naya repository banayein (e.g., `sevadarshan-android`).
2. Is project folder ko GitHub par push karein.
3. GitHub repo ke **Actions** tab mein **"Build SevaDarshan Android APK & AAB"** workflow run karein.
4. Build complete hone par neeche Artifacts se:
   - `sevadarshan-debug-apk` download karke apne phone par install & test karein.
   - `sevadarshan-release-aab` Play Store release ke liye use karein (Play Store par upload karne se pehle apne keystore se sign karein — Android Studio mein *Build > Generate Signed Bundle / APK* sabse aasaan tareeka hai).

---

## Step 2: Apna Google AdMob ID kaise lagayein (Earning Setup)
Abhi code mein Google ke **official test Ad IDs** lage hain (Play Store par real ads ke liye inhein badalna zaroori hai):
1. [Google AdMob](https://admob.google.com/) par account banayein aur nayi Android App add karein (`SevaDarshan`).
2. `app/src/main/AndroidManifest.xml` mein `com.google.android.gms.ads.APPLICATION_ID` ki value apni **AdMob App ID** se badlein.
3. `app/build.gradle.kts` ke `release { ... }` block mein ye 3 IDs apne AdMob console se copy karke daalein:
   - `ADMOB_BANNER_ID`
   - `ADMOB_INTERSTITIAL_ID`
   - `ADMOB_REWARDED_ID`

*(Dhyaan rahe: Play Store publish karne se pehle test karne ke liye hamesha `debug` build mein test IDs hi rakhein, apni real ads par khud click na karein.)*

---

## Step 3: Google Play Store Checklist
1. **Package Name (`applicationId`):** `app/build.gradle.kts` mein `com.sevadarshan.app` ko apni unique ID (jaise `com.yourname.sevadarshan`) mein badal sakte hain.
2. **Privacy Policy Link:** `PRIVACY_POLICY.md` mein apna email daal kar GitHub Pages / Google Sites par publish karein aur URL Play Console mein daalein.
3. **Data Safety Form (Play Console):**
   - Batayein ki app khud koi personal data collect nahi karti, sirf **Google AdMob SDK** ads ke liye Device ID / App interactions use karta hai.
4. **App Icon & Screenshots:** Play Console par 512×512 icon, 1024×500 feature graphic, aur 4–6 phone screenshots upload karein.
