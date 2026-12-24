# DarkTales — داستانهای تاریک | Dark Tales

<div dir="rtl">

**داستانهای تاریک** مجموعه‌ای از **۱۰۰۰ داستان ترسناکِ کامل** در **۱۰ دسته‌بندی** است — هر داستان حدود ۱۰ صفحه‌ی A4، به سبکِ **گزارش‌های واقعیِ شخص اول**، با شخصیت‌ها و مکان‌های **خارجی** (آمریکا، بریتانیا، آلمان، ژاپن، روسیه، مکزیک). کاملاً آفلاین، **دوزبانه (فارسی/English)** با موسیقی محیطی مرموز و عکس‌های واقع‌گرایانه.

</div>

---

**Dark Tales** is a collection of **1000 complete horror stories** in **10 categories** — each story about ten A4 pages, written as **first-person true accounts** set in small towns across America, Britain, Germany, Japan, Russia and Mexico. Fully offline, **bilingual (Persian/English)**, with ambient horror music and photorealistic cover art.

## Features | امکانات

- 1000 stories x 10 categories (Crime, Ghosts, Folk Legends, Haunted Houses, Rituals, Cursed Objects, Cursed Forests, Creatures, Digital Fear, Nightmares) — 1000 داستان در ۱۰ دسته
- Bilingual: full Persian & English interface and story texts, instant in-app language switch — رابط و متن داستان‌ها به فارسی و انگلیسی با سوییچ فوری
- True-account style: forum posts, diaries, letters, statements, tape transcripts, inherited retellings — سبک گزارش واقعی با فرم‌های متنوع
- 110 photorealistic horror covers — ۱۱۰ کاور واقع‌گرایانه
- Ambient horror soundtrack with mute toggle — موسیقی محیطی با دکمه قطع صدا
- Reading history, favorites, font size, line spacing, dark/light theme — تاریخچه، علاقه‌مندی‌ها، اندازه فونت، پوسته

## Build | ساخت

```bash
# Android SDK 34 + Java 17 required
./gradlew assembleRelease   # signed with your own keystore (see app/build.gradle.kts)
```

The release signing config reads `signing/darktales-release.keystore` — **not committed** to this repository on purpose. Keep your keystore and passwords private.

## Tech | فناوری

Kotlin, Jetpack Compose (Material 3), single Activity, lazy per-category asset loading (`assets/stories/*.txt` + lightweight index), MediaPlayer ambient loop, per-app locales (AppCompat).

## Version

v2.0.0 — rewritten true-account corpus (fa+en), real photos, bilingual UI.

> All stories are fiction. | همه‌ی داستان‌ها تخیلی‌اند.
