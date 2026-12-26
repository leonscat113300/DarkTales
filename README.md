# DarkTales — داستانهایی بر اساس واقعیت | Stories Based on True Events

<div dir="rtl">

**داستانهایی بر اساس واقعیت** مجموعه‌ای از **۱۰۰۰ داستان ترسناکِ کامل** در **۱۰ دسته‌بندی** است — هر داستان حدود ۱۰ صفحه‌ی A4، به سبکِ **گزارش‌های واقعیِ شخص اول**، با متن **ساده، روان و باورپذیر** و شخصیت‌ها و مکان‌های **خارجی**. کاملاً آفلاین، با **۱۰۰۰ عکسِ اختصاصی و غیرتکراری** برای داستان‌ها و موسیقی محیطی مرموز.

**دو نسخه‌ی جداگانه (هر نسخه فقط محتوای زبان خودش را دارد):**
- `DarkTales-v10.0.0-Farsi.apk` — فقط فارسی
- `DarkTales-v10.0.0-English.apk` — فقط انگلیسی

</div>

---

**Stories Based on True Events** is a collection of **1000 complete horror stories** in **10 categories** — each story about ten A4 pages, written as **simple, fluent, believable first-person true accounts** with foreign names and places. Fully offline, with **1000 unique photorealistic covers** (one per story) and ambient horror music.

**Two separate builds (each ships only its own language's content):**
- `DarkTales-v10.0.0-Farsi.apk` — Persian-only
- `DarkTales-v10.0.0-English.apk` — English-only

## Features | امکانات

- 1000 stories x 10 categories (Crime, Ghosts, Folk Legends, Haunted Houses, Rituals, Cursed Objects, Cursed Forests, Creatures, Digital Fear, Nightmares) — ۱۰۰۰ داستان در ۱۰ دسته
- Two APKs: Farsi-only / English-only — text assets of the other language are not shipped — دو APK جدا؛ هر نسخه فقط محتوای زبان خودش
- True-account style: simple, fluent, believable prose — سبک گزارش واقعی با متن ساده و روان
- **v9:** all 10 category covers + creature & dream (200 stories) remade as photorealistic photos — نسخه‌ی ۹: عکس هر ۱۰ دسته و ۲۰۰ داستانِ «موجودات ناشناخته» و «کابوس‌های بی‌پایان» واقع‌گرایانه شد
- **v10:** folk & haunted (categories 3 & 4, 200 stories) remade as unique photorealistic, person-focused photos — نسخه‌ی ۱۰: ۲۰۰ داستانِ «افسانه‌های محلی» و «خانه‌های تسخیرشده» با عکس‌های واقع‌گرایانه و یکتا با محوریتِ شخصیت‌ها
- Ambient horror soundtrack with a mute toggle — موسیقی محیطی ترسناک با کلید قطع صدا
- Attractive horror splash screen and app icon — صفحه‌ی آغازین و آیکون ترسناک
- In-app back navigation (Android back button never exits mid-flow) — دکمه‌ی بازگشت همیشه درون برنامه ناوبری می‌کند

## Build | ساخت

```bash
./gradlew assembleRelease -PapkLang=fa   # Farsi-only APK
./gradlew assembleRelease -PapkLang=en   # English-only APK
```

Signing config lives in `app/build.gradle.kts` and reads `signing/darktales-release.keystore`.

## Tech | فناوری

Kotlin · Jetpack Compose (Material 3) · single Activity, custom navigation · RTL-first UI · Vazirmatn/Estedad fonts · minSdk 24 · R8 + resource shrinking · versionCatalog-free, single-module Gradle (8.9, AGP, Java 17).
