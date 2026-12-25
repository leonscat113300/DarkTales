# DarkTales — داستانهای تاریک | Dark Tales

<div dir="rtl">

**داستانهای تاریک** مجموعه‌ای از **۱۰۰۰ داستان ترسناکِ کامل** در **۱۰ دسته‌بندی** است — هر داستان حدود ۱۰ صفحه‌ی A4، به سبکِ **گزارش‌های واقعیِ شخص اول**، با متن **ساده، روان و باورپذیر** و شخصیت‌ها و مکان‌های **خارجی**. کاملاً آفلاین، با **۱۰۰۰ عکسِ اختصاصی و غیرتکراری** برای داستان‌ها و موسیقی محیطی مرموز.

**دو نسخه‌ی جداگانه:**
- `DarkTales-v4.0.0-Farsi-only.apk` — فقط فارسی
- `DarkTales-v4.0.0-English-only.apk` — فقط انگلیسی

</div>

---

**Dark Tales** is a collection of **1000 complete horror stories** in **10 categories** — each story about ten A4 pages, written as **simple, fluent, believable first-person true accounts**. Fully offline, with **1000 unique photorealistic covers** (one per story) and ambient horror music.

**Two separate builds:**
- `DarkTales-v4.0.0-Farsi-only.apk` — Persian-only
- `DarkTales-v4.0.0-English-only.apk` — English-only

## Features | امکانات

- 1000 stories x 10 categories (Crime, Ghosts, Folk Legends, Haunted Houses, Rituals, Cursed Objects, Cursed Forests, Creatures, Digital Fear, Nightmares) — 1000 داستان در ۱۰ دسته
- Two APKs: Farsi-only / English-only — text assets of the other language are not shipped — دو APK جدا؛ هر نسخه فقط محتوای زبان خودش
- True-account style: simple, fluent, believable prose — سبک گزارش واقعی با متن ساده و روان
- 1000 unique photorealistic story covers + 10 category photos — ۱۰۰۰ عکس اختصاصی و غیرتکراری + عکس هر دسته
- Ambient horror soundtrack with mute toggle — موسیقی محیطی با دکمه قطع صدا
- Reading history, favorites, font size, line spacing, dark/light theme — تاریخچه، علاقه‌مندی‌ها، اندازه فونت، پوسته

## Build | ساخت

```bash
# Android SDK 34 + Java 17 required
./gradlew assembleRelease -PapkLang=fa   # Farsi-only APK
./gradlew assembleRelease -PapkLang=en   # English-only APK
```

The release signing config reads `signing/darktales-release.keystore` — **not committed** to this repository on purpose. Keep your keystore and passwords private.

## Tech | فناوری

Kotlin, Jetpack Compose (Material 3), single Activity, lazy per-category asset loading (`assets/stories/*.txt` + lightweight index), MediaPlayer ambient loop, per-app locales (AppCompat).

## Version

v4.0.0 — rewritten believable corpus (fa/en), 1000 unique photoreal covers, fa-only + en-only APK builds, settings fixes.

> All stories are fiction. | همه‌ی داستان‌ها تخیلی‌اند.
