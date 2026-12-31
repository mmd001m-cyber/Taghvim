# Taghvim — گزارش تاریخچه، تغییرات و نقشه راه

> آخرین بازبینی: 2026-12-31  
> مخزن: `mmd001m-cyber/Taghvim`  
> شاخه بررسی‌شده: `main`  
> نسخه ثبت‌شده در `app/build.gradle`: `0.3.0` (versionCode: `3`)

## 1. هدف و معرفی پروژه

Taghvim («تقویم من») یک برنامه بومی Android برای تقویم شمسی، با رابط فارسی راست‌به‌چپ است.

- Package / Application ID: `ir.moradi.taghvim`
- زبان پیاده‌سازی: Java
- حداقل Android: API 24
- Target SDK: 35
- Compile SDK: 35
- Java: 17
- Gradle مورد استفاده در CI طبق workflow: 8.9
- ذخیره‌سازی رویدادها: SQLite محلی
- قابلیت‌های پایه بدون حساب کاربری و بدون نیاز به سرور طراحی شده‌اند.

## 2. قابلیت‌های موجود طبق README و سورس فعلی

- نمایش ماه شمسی بر پایه ICU اندروید و انتخاب روز
- نماهای ماه، هفته و روز؛ نماهای هفته و روز در وضعیت ساده قرار دارند.
- افزودن، ویرایش و حذف رویدادهای روزانه
- جستجوی آفلاین عنوان رویداد
- یادآور محلی و تلاش برای بازگردانی آلارم‌ها پس از راه‌اندازی مجدد دستگاه، با رعایت محدودیت‌های زمان‌بندی Android
- پشتیبان‌گیری و بازیابی JSON با Android Storage Access Framework
- نمایش آفلاین تعطیلات و مناسبت‌های سال‌های ۱۴۰۴ و ۱۴۰۵
- پوسته روشن/تاریک و ذخیره انتخاب کاربر
- دریافت و ساخت APK از طریق GitHub Actions

این فهرست از README و فایل‌های موجود در شاخه بررسی‌شده استخراج شده است؛ به‌معنای اجرای مستقل و تأیید عملی تک‌تک قابلیت‌ها نیست.

## 3. تاریخچه تغییرات ثبت‌شده در Git

بر اساس تاریخچه commitهای قابل مشاهده مخزن، توسعه اولیه و تغییرات ثبت‌شده در 2026-12-30 انجام شده‌اند. تغییرات در گروه‌های زیر ثبت شده‌اند:

### 3.1 راه‌اندازی پروژه و زیرساخت
- مقداردهی اولیه پروژه Android و پیکربندی Gradle و Android Gradle Plugin
- ایجاد ماژول برنامه و Android Manifest
- ایجاد Activity اولیه با رابط فارسی RTL
- افزودن فایل‌های Git ignore
- افزودن README اولیه و مستند معرفی/نقشه راه

### 3.2 تقویم و مدیریت رویدادها
- آماده‌سازی پشتیبانی از تقویم فارسی
- پیاده‌سازی نمایش ماه شمسی و رابط رویدادها
- ذخیره‌سازی محلی رویدادها
- اصلاح استفاده از ICU و مشخصات شبکه نمایش تقویم
- افزودن شناسه پایدار برای رویدادها
- افزودن عملیات ویرایش و حذف رویداد
- اصلاح نمایش روزهای هفته و ارقام فارسی
- طراحی مجدد صفحه تقویم با رابط agenda
- افزودن نماهای ماه، هفته، روز و سال و اصلاح چینش روزهای هفته

### 3.3 یادآورها و چرخه راه‌اندازی دستگاه
- افزودن زمان یادآور به مدل رویداد و مهاجرت امن SQLite
- افزودن receiver و آلارم محلی برای یادآورها
- افزودن کنترل‌های یادآور در رویدادهای تاریخ شمسی
- افزودن مجوزهای اعلان و دریافت رویداد راه‌اندازی دستگاه
- تفکیک BootReceiver از ReminderReceiver
- محدودکردن broadcastهای داخلی و اصلاح ثبت receiverها

### 3.4 جستجو و پشتیبان‌گیری
- افزودن جستجوی آفلاین رویدادها
- افزودن پشتیبان‌گیری و بازیابی JSON با انتخاب محل توسط کاربر
- افزودن رابط جستجو و عملیات backup/restore
- اصلاح منطق جستجو و مجموعه نتایج محلی

### 3.5 تعطیلات و داده‌های آفلاین
- بسته‌بندی داده‌های تعطیلات رسمی سال‌های ۱۴۰۴ و ۱۴۰۵
- افزودن خواننده داده‌های تعطیلات آفلاین
- نمایش تعطیلات رسمی ایران در agenda
- ثبت منابع و محدودیت پوشش داده‌ها در مستندات

### 3.6 پوسته و ظاهر
- افزودن تغییر پوسته روشن و تاریک با ذخیره انتخاب
- تکمیل پالت رنگ پوسته تاریک
- اتصال پالت پویا به وضعیت ذخیره‌شده
- اصلاح مقداردهی اولیه حالت تاریک
- حذف کنترل تکراری تغییر ظاهر

### 3.7 ساخت و انتشار
- افزودن GitHub Actions برای ساخت Android
- افزودن build نسخه Debug و Release Candidate
- تنظیم نسخه 0.3.0 و پیکربندی Release Candidate
- افزودن بارگذاری APKها به‌عنوان workflow artifact
- بارگذاری امن keystore اختیاری از Base64 secret
- اصلاح شرط‌های workflow برای جلوگیری از استفاده نادرست از context مربوط به secrets
- ثبت وضعیت امضای نسخه انتشار در خروجی workflow

## 4. وضعیت CI و امضای انتشار

فایل workflow موجود:
`.github/workflows/android.yml`

رویدادهای تعریف‌شده:
- push به شاخه `main`
- pull request به شاخه `main`
- اجرای دستی با `workflow_dispatch`

مراحل تعریف‌شده:
- checkout کد
- نصب Java 17
- تنظیم Gradle 8.9
- آماده‌سازی keystore انتشار در صورت وجود secretها
- اجرای `gradle assembleDebug`
- اجرای `gradle assembleRelease`
- گزارش وضعیت امضای Release
- بارگذاری APKها به‌عنوان artifact با نگهداری ۳۰ روزه

چهار Repository Secret مورد انتظار برای امضای انتشار:
- `TAGHVIM_KEYSTORE_BASE64`
- `TAGHVIM_STORE_PASSWORD`
- `TAGHVIM_KEY_ALIAS`
- `TAGHVIM_KEY_PASSWORD`

اگر secretهای امضا فراهم نباشند، workflow طبق README و workflow فعلی ممکن است Release APK بدون امضا بسازد؛ چنین خروجی‌ای برای انتشار عمومیِ قابل نصب به‌عنوان نسخه امضاشده کافی نیست.

**محدودیت این گزارش:** وجود فایل workflow و تعریف مراحل، به‌تنهایی موفقیت آخرین اجرای CI یا امضاشدن APK را ثابت نمی‌کند. وضعیت runها و artifactها باید جداگانه بررسی شود.

## 5. قابلیت‌های اعلام‌شده به‌عنوان باقی‌مانده

طبق README فعلی، موارد زیر هنوز پیاده‌سازی نشده‌اند یا به تکمیل نیاز دارند:

- رویدادهای تکرارشونده
- وظایف
- یادداشت‌ها
- دسته‌بندی و رنگ‌بندی رویدادها
- ویجت
- تاریخ قمری معتبر
- پوشش تعطیلات سال‌های بیشتر
- تبدیل نماهای هفته و روز ساده به تقویم حرفه‌ای دارای ردیف زمانی

همچنین README انجام تست واحد، تست روی دستگاه واقعی و بررسی مجوزها و اعلان‌ها را پیش از انتشار عمومی ضروری می‌داند.

## 6. حریم خصوصی و ذخیره‌سازی

طبق README:
- رویدادها روی دستگاه ذخیره می‌شوند.
- پشتیبان‌گیری فقط با انتخاب محل ذخیره توسط کاربر انجام می‌شود.
- قابلیت‌های اصلی به سرور یا حساب کاربری نیاز ندارند.

این بخش بازتاب مستند فعلی پروژه است و جایگزین ممیزی مستقل رفتار شبکه یا امنیت برنامه نیست.

## 7. نقشه راه پیشنهادی برای ادامه کار

موارد زیر پیشنهاد اجرایی‌اند و نباید به‌عنوان قابلیت انجام‌شده تلقی شوند:

1. بررسی وضعیت واقعی آخرین GitHub Actions run و دریافت APKهای artifact.
2. اجرای build محلی/CI و رفع خطاهای احتمالی.
3. افزودن تست واحد برای تقویم شمسی، مدیریت رویداد، جستجو و مهاجرت SQLite.
4. تست یادآورها، راه‌اندازی مجدد، مجوز اعلان و محدودیت‌های نسخه‌های مختلف Android روی دستگاه واقعی.
5. آزمون backup/restore، فایل JSON خراب، داده‌های حجیم و بازیابی تراکنشی.
6. بررسی صحت و پوشش تعطیلات و مناسبت‌ها برای سال‌های پشتیبانی‌شده.
7. تکمیل تجربه نماهای هفته و روز و اولویت‌بندی قابلیت‌های باقی‌مانده.
8. بررسی حریم خصوصی، مجوزها، نگهداری داده و امضای Release.
9. انتشار نسخه عمومی فقط پس از تأیید تست‌ها و آماده‌سازی کلید امضای امن.

## 8. قواعد ثبت گزارش‌های بعدی

برای حفظ تاریخچه قابل اتکا:
- هر تغییر مهم باید با تاریخ، هدف، فایل‌های تغییرکرده و نتیجه تست ثبت شود.
- commitهای مرتبط و شناسه GitHub Actions run در صورت وجود درج شوند.
- تست اجرا‌نشده باید «اجرا نشده» ثبت شود؛ هرگز PASS فرض نشود.
- خطاها، rollbackها و تغییرات موقت نیز ثبت شوند.
- secret، رمز، کلید خصوصی، token و داده شخصی در این سند درج نشود.
- وضعیت واقعی و پیشنهادهای آینده در بخش‌های جدا نگه داشته شوند.

---

## 9. مبنای این گزارش و محدودیت تاریخی

این گزارش با بررسی شاخه `main`، درخت فایل‌های مخزن، README، تنظیمات Gradle، Android Manifest، workflow اندروید و تاریخچه commitهای قابل مشاهده تهیه شده است.

تاریخچه commitها خلاصه و موضوعی شده است؛ این سند جایگزین خروجی کامل Git log نیست. هرجا نتیجه تست یا وضعیت اجرایی از منابع بررسی‌شده قابل اثبات نبوده، به‌عنوان تأییدشده گزارش نشده است.


---

## 10. ممیزی کامل فهرست Commitها (استخراج GitHub API)

> نقطه برش ممیزی: 2026-12-31T20:23:00Z؛ شاخه: `main`. فهرست زیر تمام 58 commit بازگردانده‌شده در چهارچوب تاریخچه این شاخه در زمان ممیزی را از جدید به قدیم ثبت می‌کند. زمان‌ها UTC هستند. شناسه کوتاه ۱۲ نویسه‌ای به commit کامل لینک شده است.

### 10.1 تعداد بر اساس پیشوند پیام commit

- `feat`: 21
- `fix`: 14
- `docs`: 7
- `ci`: 4
- `chore`: 4
- `security`: 3
- `build`: 2
- `data`: 2
- `ui`: 1

### 10.2 فهرست کامل commitها

| زمان UTC | Commit | پیام |
|---|---|---|
| 2026-12-31T20:23:00Z | [`26d1b1f0e678`](https://github.com/mmd001m-cyber/Taghvim/commit/26d1b1f0e678518719cfca7604038b1f7fbd88b8) | docs: add project history and engineering roadmap |
| 2026-12-30T21:16:11Z | [`c3463424d9d3`](https://github.com/mmd001m-cyber/Taghvim/commit/c3463424d9d31ec57a42413bc5a6c3dd0e405e20) | docs: update release signing and feature status |
| 2026-12-30T20:52:50Z | [`422b3f89d07d`](https://github.com/mmd001m-cyber/Taghvim/commit/422b3f89d07d2196dc2b4d16aae3e8e9ae30cfd1) | fix: remove duplicate appearance toggle control |
| 2026-12-30T20:52:31Z | [`0193e6530bab`](https://github.com/mmd001m-cyber/Taghvim/commit/0193e6530bab8ad93b2a98334bbce702083bcdc0) | fix: normalize dark mode initialization source lines |
| 2026-12-30T20:52:24Z | [`a95b4decb79d`](https://github.com/mmd001m-cyber/Taghvim/commit/a95b4decb79d8b432029424e92eb8422c3094aca) | fix: wire dynamic palette for persisted dark mode |
| 2026-12-30T20:52:11Z | [`a869cf321642`](https://github.com/mmd001m-cyber/Taghvim/commit/a869cf32164200a29e458915e6e7e3bad32e7843) | fix: complete dark theme palette and toggle implementation |
| 2026-12-30T20:51:55Z | [`9f6b78c1b8cd`](https://github.com/mmd001m-cyber/Taghvim/commit/9f6b78c1b8cd90ed8075ef9946d5a3a5c2693e4e) | feat: add persistent dark and light appearance toggle |
| 2026-12-30T20:50:26Z | [`6000f4c3ee22`](https://github.com/mmd001m-cyber/Taghvim/commit/6000f4c3ee2255064e25e5b29a61bf6ffa2fd296) | fix: avoid secrets context in workflow condition |
| 2026-12-30T20:50:07Z | [`c4a4224154fd`](https://github.com/mmd001m-cyber/Taghvim/commit/c4a4224154fd5e74bdd60bfe0aa9d84925d8942d) | ci: securely load optional release keystore from base64 secret |
| 2026-12-30T20:49:49Z | [`c3afb7c6bf32`](https://github.com/mmd001m-cyber/Taghvim/commit/c3afb7c6bf329b96ec6ae19774dde7d341f35b14) | docs: document release signing and current feature scope |
| 2026-12-30T20:49:46Z | [`3110b41f72d8`](https://github.com/mmd001m-cyber/Taghvim/commit/3110b41f72d809a647425d1f5c95a3c035b58f39) | ci: build debug and release candidate APKs |
| 2026-12-30T20:49:44Z | [`89cca63c8c0b`](https://github.com/mmd001m-cyber/Taghvim/commit/89cca63c8c0b92da37737f9d5be8067ad5e82c35) | build: configure release candidate and version 0.3.0 |
| 2026-12-30T20:45:41Z | [`f185f8a3e18b`](https://github.com/mmd001m-cyber/Taghvim/commit/f185f8a3e18b4ccf5fbe76eb8f26f2c5fe946e91) | docs: document offline holiday data sources and coverage |
| 2026-12-30T20:45:36Z | [`569b0d019965`](https://github.com/mmd001m-cyber/Taghvim/commit/569b0d0199659176b4c0911960483e71d26ed94d) | feat: show offline Iranian official holidays in agenda |
| 2026-12-30T20:45:31Z | [`8734a17cecde`](https://github.com/mmd001m-cyber/Taghvim/commit/8734a17cecdef2e108e113b4c9b9b8a4eedb5a26) | feat: add offline holiday calendar data reader |
| 2026-12-30T20:45:23Z | [`15cf5bc1d09f`](https://github.com/mmd001m-cyber/Taghvim/commit/15cf5bc1d09f7a7a7f9fb031820640652ac16a15) | data: bundle verified Iranian holidays 1404 |
| 2026-12-30T20:45:16Z | [`34dbe851468a`](https://github.com/mmd001m-cyber/Taghvim/commit/34dbe851468a3ff02a60acf72416f34f2cc2e520) | data: bundle verified Iranian official holidays for 1405 |
| 2026-12-30T20:44:53Z | [`7eb22b298417`](https://github.com/mmd001m-cyber/Taghvim/commit/7eb22b2984173c6ec8b4d04a8d5b62423680da44) | fix: navigate by year week and day in calendar views |
| 2026-12-30T20:42:41Z | [`c7ad58a140e7`](https://github.com/mmd001m-cyber/Taghvim/commit/c7ad58a140e7b6b6815a8b9946ad2cb177e0b639) | fix: align month and week grids to Persian weekdays |
| 2026-12-30T20:42:26Z | [`386506e4c5bf`](https://github.com/mmd001m-cyber/Taghvim/commit/386506e4c5bfc26c86498b84e4e2f6129ade59fe) | feat: add month week day and year calendar views |
| 2026-12-30T20:39:17Z | [`003c4cadff7a`](https://github.com/mmd001m-cyber/Taghvim/commit/003c4cadff7a1db9433c7e0a7b01f73241efd84d) | security: remove boot handling from internal reminder receiver |
| 2026-12-30T20:39:15Z | [`4748cf215297`](https://github.com/mmd001m-cyber/Taghvim/commit/4748cf2152979942bd1ead5f2095a0be7ead45f4) | security: add dedicated boot receiver for reminder restoration |
| 2026-12-30T20:39:13Z | [`42c6be89aa42`](https://github.com/mmd001m-cyber/Taghvim/commit/42c6be89aa42c596d0cf221e5cddf0d07f4ab43e) | security: restrict reminder broadcasts and isolate boot receiver |
| 2026-12-30T20:39:00Z | [`ad8a46c85d9b`](https://github.com/mmd001m-cyber/Taghvim/commit/ad8a46c85d9b2795e01d90e62c85f065e1e8f5ef) | fix: initialize local search result collection |
| 2026-12-30T20:38:57Z | [`38b0b6ad3ea9`](https://github.com/mmd001m-cyber/Taghvim/commit/38b0b6ad3ea953112aa5452627870d331ec79e49) | fix: repair Java declaration and expose search backup actions |
| 2026-12-30T20:37:40Z | [`b8f35f27c4aa`](https://github.com/mmd001m-cyber/Taghvim/commit/b8f35f27c4aaf1fcfb0b4a9313cf602bd1e4808c) | fix: simplify SQLite event search matching |
| 2026-12-30T20:37:22Z | [`73bbf172fde7`](https://github.com/mmd001m-cyber/Taghvim/commit/73bbf172fde701132dadabfce2cffd5c147c7f2f) | docs: document current features and remaining release scope |
| 2026-12-30T20:37:07Z | [`ff4510040251`](https://github.com/mmd001m-cyber/Taghvim/commit/ff45100402512cc82e8896aaad3c6504ab994adb) | feat: add event search and user-controlled backup restore UI |
| 2026-12-30T20:36:47Z | [`db371362a5da`](https://github.com/mmd001m-cyber/Taghvim/commit/db371362a5da2d4cd8bab215d84c16b98b0dc9a7) | feat: add offline event search and transactional JSON backup restore |
| 2026-12-30T20:35:19Z | [`549985ebbba3`](https://github.com/mmd001m-cyber/Taghvim/commit/549985ebbba3989651fc3c28399058541704b575) | feat: redesign calendar screen with Google Calendar-inspired agenda UI |
| 2026-12-30T20:28:09Z | [`8619bd738ab9`](https://github.com/mmd001m-cyber/Taghvim/commit/8619bd738ab9d5e0357be2fa32eb17b42ea32c20) | fix: declare reminder receiver once for alarm and boot intents |
| 2026-12-30T20:28:02Z | [`a2771e054625`](https://github.com/mmd001m-cyber/Taghvim/commit/a2771e054625405102e9fed6fd8f89ba9b3fbfa8) | feat: register notification and reboot reminder permissions |
| 2026-12-30T20:27:55Z | [`2b0277fe16d7`](https://github.com/mmd001m-cyber/Taghvim/commit/2b0277fe16d760014c1e666f7ec4345edc7ae0d8) | feat: add Persian-date event reminder controls |
| 2026-12-30T20:27:16Z | [`ceeef3413294`](https://github.com/mmd001m-cyber/Taghvim/commit/ceeef3413294fe310b52fcaad6bde689f1207cbf) | feat: query pending reminders and persist reminder edits |
| 2026-12-30T20:27:08Z | [`797fd27527ca`](https://github.com/mmd001m-cyber/Taghvim/commit/797fd27527ca02e605c7fc6283978a19d29e7534) | feat: add local event reminder alarm receiver |
| 2026-12-30T20:27:06Z | [`2fb5d1268709`](https://github.com/mmd001m-cyber/Taghvim/commit/2fb5d12687093a90143f1d0f21618ef52be70ecf) | feat: add local event reminder alarm receiver |
| 2026-12-30T20:26:04Z | [`582a72979cb1`](https://github.com/mmd001m-cyber/Taghvim/commit/582a72979cb19754e11fbdea8e09e0fb964f4b1e) | docs: correct MVP feature and platform status |
| 2026-12-30T20:25:38Z | [`c05796562926`](https://github.com/mmd001m-cyber/Taghvim/commit/c057965629268fc01f7d88ff58b78a8c6b3be975) | ci: publish debug APK as workflow artifact |
| 2026-12-30T20:23:48Z | [`867d699667dc`](https://github.com/mmd001m-cyber/Taghvim/commit/867d699667dcbc81044d3d8fe34b253afe61ee7c) | fix: adapt event creation to reminder-aware schema |
| 2026-12-30T20:23:39Z | [`1ef483a8e580`](https://github.com/mmd001m-cyber/Taghvim/commit/1ef483a8e580b19dceb0db05b15743d7fc232113) | feat: add reminder timestamps with safe SQLite migration |
| 2026-12-30T20:21:44Z | [`254e439fc5bc`](https://github.com/mmd001m-cyber/Taghvim/commit/254e439fc5bcf3cd8dcf1af8c77bf29d0ad985d9) | ui: improve weekday layout and Persian numeral rendering |
| 2026-12-30T20:21:02Z | [`e94536be26d7`](https://github.com/mmd001m-cyber/Taghvim/commit/e94536be26d7057fc26021fea8dac90082ec9f1e) | feat: add event edit and delete interactions |
| 2026-12-30T20:20:41Z | [`83f10974efbf`](https://github.com/mmd001m-cyber/Taghvim/commit/83f10974efbfc9744a86b74f49769f50f4a2a921) | feat: return stable event identifiers for editing |
| 2026-12-30T20:19:31Z | [`f673805a80bc`](https://github.com/mmd001m-cyber/Taghvim/commit/f673805a80bc757b54dc58d22142ca51770bcb6f) | feat: add local event update and delete operations |
| 2026-12-30T20:19:06Z | [`9d11d1c9407f`](https://github.com/mmd001m-cyber/Taghvim/commit/9d11d1c9407fc19b743d7a8eb07732105a0a208e) | fix: use ICU calendar locale and valid grid specs |
| 2026-12-30T20:18:52Z | [`2fed3db494cf`](https://github.com/mmd001m-cyber/Taghvim/commit/2fed3db494cfc94161444c63fa6bf050f605ed6e) | fix: resolve Persian calendar API and grid specs |
| 2026-12-30T20:17:05Z | [`89a7894e9e80`](https://github.com/mmd001m-cyber/Taghvim/commit/89a7894e9e807683da19318528332d29358eeeb5) | feat: persist calendar events locally |
| 2026-12-30T20:17:02Z | [`437021790a80`](https://github.com/mmd001m-cyber/Taghvim/commit/437021790a801191cb456da567ec7c6378932155) | feat: add Persian month calendar and event UI |
| 2026-12-30T20:17:00Z | [`d8b5258e951a`](https://github.com/mmd001m-cyber/Taghvim/commit/d8b5258e951aad20ce579150a9d51f04e2d775f5) | feat: prepare Persian calendar support |
| 2026-12-30T20:15:32Z | [`832e406a23b2`](https://github.com/mmd001m-cyber/Taghvim/commit/832e406a23b2e02b1a5b1f21ac0d8b4387f372d4) | ci: add Android build workflow |
| 2026-12-30T20:15:30Z | [`7c947134510c`](https://github.com/mmd001m-cyber/Taghvim/commit/7c947134510c3d6f7003ff2231380dcb9e027312) | docs: add project overview and roadmap |
| 2026-12-30T20:15:27Z | [`c3a1c9502325`](https://github.com/mmd001m-cyber/Taghvim/commit/c3a1c9502325242c9a7589736a73343e0d33159d) | chore: add Android gitignore |
| 2026-12-30T20:15:25Z | [`1af8026a4103`](https://github.com/mmd001m-cyber/Taghvim/commit/1af8026a4103fea7d7981e6d1358c496728f79ca) | feat: add initial Persian RTL activity |
| 2026-12-30T20:15:23Z | [`fa4ddc127b92`](https://github.com/mmd001m-cyber/Taghvim/commit/fa4ddc127b924b027f9931befad60b6c922f96c7) | feat: add Android launcher manifest |
| 2026-12-30T20:15:21Z | [`d92a56f1b668`](https://github.com/mmd001m-cyber/Taghvim/commit/d92a56f1b6682aed241c94b06e117325143317ca) | build: add Android app module |
| 2026-12-30T20:15:19Z | [`e4a54faffbc9`](https://github.com/mmd001m-cyber/Taghvim/commit/e4a54faffbc967b51f0880a9254ae1c2e90b1463) | chore: configure Gradle |
| 2026-12-30T20:15:18Z | [`e25ccac54003`](https://github.com/mmd001m-cyber/Taghvim/commit/e25ccac5400386a9e32e28de585085175abda3dc) | chore: add Android Gradle plugin |
| 2026-12-30T20:15:15Z | [`73db7acf0f7b`](https://github.com/mmd001m-cyber/Taghvim/commit/73db7acf0f7bb5a1c866303e7a1b764a8aa40b14) | chore: initialize Android project |

### 10.3 حدود ممیزی فایل‌ها و patch

برای تمام 69 commit، SHA، تاریخ و subject از فهرست commitهای GitHub استخراج شده است. در این دور، جزئیات فایل‌های تغییرکرده و patch به‌صورت جداگانه برای تک‌تک commitها واکشی نشده؛ بنابراین این فهرست را نباید ممیزی per-file کامل یا جایگزین diff دانست. نمونه‌های بررسی مستقیم patch در commitهای اخیر شامل اصلاح مستندات انتشار، حذف کنترل تکراری پوسته، اصلاح مقداردهی حالت تاریک و پالت رنگ بوده است. برای بررسی دقیق فایل/patch هر commit، لینک همان commit در جدول موجود است.

### 10.4 وضعیت نتیجه تست

این جدول صرفاً تاریخچه Git است. وجود commit با پیشوند `test` یا `ci` به معنی PASS نیست. نتیجه build و test باید از run متناظر GitHub Actions و log همان run استخراج شود.


## 12. رخداد CI پس از ممیزی تاریخچه — 2026-12-31

- Workflow: `Android CI and Release Candidate`
- Run: [53032713120](https://github.com/mmd001m-cyber/Taghvim/actions/runs/53032713120)
- شاخه: `main`؛ commit: `26d1b1f0e678518719cfca7604038b1f7fbd88b8`
- وضعیت نهایی: `completed / failure`.
- Job با نام `build` نیز failure شد؛ API فهرست Jobها `steps=[]` برگرداند. بنابراین از این run هیچ مرحله build/test قابل اثبات نیست و نمی‌توان گفت خطای Gradle یا کد برنامه رخ داده است.
- این run در 2026-12-31T20:23:03Z شروع و در 20:23:07Z پایان یافته است.
- نتیجه: شکست قبل از ثبت stepها؛ علت ریشه‌ای از داده‌های در دسترس این run مشخص نیست. این رخداد PASS محسوب نمی‌شود.


## 14. نتیجه ممیزی مستقیم فایل‌ها و patch — اجرای تکمیلی

در این مرحله پاسخ جزئیات commit از GitHub API برای ۱۳ commit اخیر واکشی شد. برای هر مورد فایل تغییرکرده و patch در دسترس بررسی شد. خلاصه یافته‌ها:

| Commit | فایل(ها) | برداشت از تغییر |
|---|---|---|
| `aa2bbec93b9d` | `docs/TAGHVIM-HISTORY-AND-ROADMAP.md` | اصلاح لینک‌های commit در جدول تاریخچه؛ تغییر مستنداتی |
| `0573cfb3cc59` | همان گزارش | ثبت رخداد شکست CI در 31 دسامبر |
| `8937e985eb57` | همان گزارش | افزودن فهرست تاریخچه commitها و آمار موضوعی |
| `26d1b1f0e678` | همان گزارش | ایجاد گزارش اولیه تاریخچه و نقشه راه |
| `c3463424d9d3` | `README.md` | مستندسازی پوسته روشن/تاریک پایدار |
| `422b3f89d07d` | `MainActivity.java` | حذف import استفاده‌نشده مرتبط با SharedPreferences پس از اصلاح کنترل ظاهر |
| `0193e6530bab` | `MainActivity.java` | اصلاح مقداردهی اولیه dark mode؛ patch شامل اصلاح خط شکسته/نامعتبر بود |
| `a95b4decb79d` | `MainActivity.java` | اتصال palette پویا به وضعیت dark mode ذخیره‌شده |
| `a869cf321642` | `MainActivity.java` | تکمیل رنگ‌بندی پوسته تاریک و کنترل تغییر ظاهر |
| `9f6b78c1b8cd` | `MainActivity.java` | افزودن SharedPreferences برای نگهداری انتخاب روشن/تاریک |
| `6000f4c3ee22` | `.github/workflows/android.yml` | اصلاح شرط آماده‌سازی keystore برای جلوگیری از ارجاع نامعتبر به secrets در if |
| `c4a4224154fd` | همان workflow | افزودن بارگذاری امن keystore اختیاری از secret کدگذاری‌شده base64 |
| `c3afb7c6bf32` | `README.md` | اصلاح معرفی پروژه و محدوده قابلیت‌ها |

**محدودیت پوشش:** شاخه main در آخرین واکشی ۶۹ commit دارد؛ جزئیات فایل/patch برای ۴۹ commit بررسی شده و ۲۰ commit دیگر هنوز در این ممیزی مستقیم بررسی نشده‌اند. برای بعضی پاسخ‌ها فیلدهای stats یا patch کامل در خروجی wrapper موجود نبود؛ در این جدول عمداً عدد خطوط حدس زده نشده است. این بخش «ممیزی جزئی» است، نه ادعای تکمیل ۶۱ مورد.


## 15. ممیزی مستقیم فایل‌ها و patch — batch دوم

در این batch، diff کامل ۶ commit دیگر از تاریخچه واکشی و بررسی شد:

| Commit | فایل | یافته مستند از diff |
|---|---|---|
| `3110b41f72d8` | `.github/workflows/android.yml` | نام workflow به Android CI and Release Candidate تغییر کرد؛ علاوه بر assembleDebug، assembleRelease اجرا می‌شود؛ هر دو APK به‌عنوان artifact با retention سی‌روزه بارگذاری می‌شوند. step گزارش وضعیت امضای release نیز اضافه شده است. وجود این step به معنی signed بودن APK نیست. |
| `89cca63c8c0b` | `app/build.gradle` | نسخه به 0.3.0 / versionCode 3 ارتقا یافت؛ signing config فقط در صورت وجود هر چهار متغیر محیطی ساخته می‌شود؛ debug دارای applicationIdSuffix و versionNameSuffix شد؛ minify برای release خاموش است. |
| `f185f8a3e18b` | `README.md` | پوشش تعطیلات آفلاین ۱۴۰۴ و ۱۴۰۵ و محدودیت سال‌ها مستند شد؛ README منبع داده را FarsiUI و منبع اصلی اعلامی آن را مرکز تقویم دانشگاه تهران معرفی می‌کند. این commit به‌تنهایی صحت مستقل داده‌های تعطیلات را اثبات نمی‌کند. |
| `569b0d019965` | `MainActivity.java` | HolidayCalendar در onCreate ساخته و عنوان تعطیلات روز انتخاب‌شده قبل از رویدادهای کاربر به پنل اضافه می‌شود. در این diff استفاده‌ای از متد isHoliday دیده نمی‌شود. |
| `8734a17cecde` | `HolidayCalendar.java` | دو فایل JSON سال‌های ۱۴۰۴ و ۱۴۰۵ بارگذاری می‌شوند؛ تاریخ‌ها و عنوان فارسی در Map نگهداری می‌شوند؛ خطای فایل/JSON عمداً نادیده گرفته می‌شود تا startup متوقف نشود. فایل در diff بدون newline پایانی است. |
| `15cf5bc1d09f` | `app/src/main/assets/holidays-1404.json` | فایل داده با schemaVersion و dataVersion، منبع/یادداشت‌ها و آیتم‌های تعطیلات ملی و مذهبی اضافه شد. patch نشان می‌دهد تاریخ‌های هم‌زمان چند عنوان دارند؛ این batch فقط ساختار و patch را بررسی کرده و صحت تقویمی تک‌تک تاریخ‌ها را مستقلاً تطبیق نداده است. |

**یادداشت‌های فنی برای پیگیری:** در `HolidayCalendar`، بارگذاری داده در catch عمومی بی‌صدا fail می‌شود؛ بنابراین نبود/خرابی asset از دید کاربر ممکن است فقط به نمایش ندادن تعطیلات منجر شود. همچنین README دامنه داده را دو سال اعلام می‌کند. تطبیق کامل هر دو JSON با منبع رسمی، آزمون timezone/تبدیل سال شمسی و تست نمایش عنوان‌های چندگانه هنوز جزو کارهای مستقل اعتبارسنجی است.

**وضعیت به‌روز پوشش:** پس از بررسی‌های batchهای تکمیلی، ۴۹ commit یکتا از تاریخچه فعلی دارای واکشی و بررسی مستقیم فایل/patch هستند؛ فهرست کامل commitها سطح جداگانه‌ای از ممیزی است.


## 16. ممیزی مستقیم فایل‌ها و patch — batch سوم

۶ commit دیگر بررسی شد:

| Commit | فایل | یافته مستند از diff |
|---|---|---|
| `34dbe851468a` | `app/src/main/assets/holidays-1405.json` | مجموعه تعطیلات ۱۴۰۵ با ۲۷۴ خط، schemaVersion و dataVersion مستقل و ارجاع به دو PDF تقویم UT اضافه شده است؛ تاریخ‌های چندعنوانی در notes ذکر شده‌اند. بررسی این patch اصالت/صحت PDF مرجع یا تک‌تک تاریخ‌ها را مستقلاً تأیید نمی‌کند. |
| `7eb22b298417` | `MainActivity.java` | changeMonth بر اساس حالت سال/روز/هفته/ماه رفتار متفاوت پیدا کرده؛ در حالت روز و هفته از selectedDay فعلی حرکت می‌کند و در حالت سال سال را تغییر می‌دهد. |
| `c7ad58a140e7` | `MainActivity.java` | محاسبه شروع هفته و offset شبکه ماه برای هم‌ترازی روزهای هفته تغییر کرده؛ count شبکه ماه بر اساس offset + تعداد روزهای ماه محاسبه می‌شود. |
| `386506e4c5bf` | `MainActivity.java` | حالت‌های ماه/هفته/روز/سال و کنترل انتخاب نما اضافه شدند؛ نمای سال ۱۲ دکمه ماه دارد؛ نمای روز یک ستون با سلول بزرگ‌تر دارد. |
| `003c4cadff7a` | `ReminderReceiver.java` | رسیدگی به BOOT_COMPLETED از receiver یادآور حذف شد تا این receiver فقط intent یادآور را پردازش کند. |
| `4748cf215297` | `BootReceiver.java` | receiver مجزایی برای BOOT_COMPLETED اضافه شد که ReminderScheduler.restore را فراخوانی می‌کند؛ فایل در diff بدون newline پایانی است. |

**نکات پیگیری:** این patchها تغییرات تقویم چندنما و تفکیک receiverهای reminder/boot را مستند می‌کنند. آزمون مرزی تغییر ماه/سال در روزهای انتهایی ماه، هم‌ترازی دقیق تقویم فارسی و بازیابی alarm پس از reboot باید در تست اجرایی پوشش داده شوند؛ صرف diff اثبات‌کننده عملکرد صحیح runtime نیست.

**پوشش فعلی:** ۴۹ از ۶۹ commit؛ ۲۰ commit دیگر باقی مانده‌اند.


## 17. ممیزی مستقیم فایل‌ها و patch — batch چهارم

۶ commit دیگر بررسی شد:

| Commit | فایل | یافته مستند از diff |
|---|---|---|
| `42c6be89aa42` | `app/src/main/AndroidManifest.xml` | ReminderReceiver به `exported=false` تغییر کرد و BootReceiver مجزای `exported=true` برای BOOT_COMPLETED ثبت شد. manifest در patch بدون newline پایانی است. |
| `ad8a46c85d9b` | `EventDatabase.java` | متغیر لیست خروجی در searchEvents تعریف شد؛ این تغییر یک اصلاح کامپایل/تعریف متغیر است. |
| `38b0b6ad3ea9` | `MainActivity.java` | یک literal اشتباه `\n` در declaration ثابت‌ها به newline واقعی اصلاح شد؛ دکمه‌های جستجو، پشتیبان‌گیری و بازیابی به toolbar اضافه شدند و از Storage Access Framework استفاده می‌کنند. |
| `b8f35f27c4aa` | `EventDatabase.java` | escape کردن wildcardهای SQL LIKE و عبارت ESCAPE حذف شد؛ جستجو اکنون با الگوی ساده `%query%` انجام می‌شود، پس ورودی دارای % یا _ می‌تواند wildcard تلقی شود. |
| `73bbf172fde7` | `README.md` | قابلیت‌های موجود و کارهای باقی‌مانده بازنویسی شدند؛ README در این نقطه نماهای روز/هفته/سال را هنوز ناقص، حالت تاریک و آزمون دستگاه واقعی را باقی‌مانده معرفی می‌کند. |
| `ff4510040251` | `MainActivity.java` | UI جستجوی رویداد و عملیات export/import JSON اضافه شد؛ import پس از database.importJson، یادآورها را restore و تقویم را render می‌کند؛ patch شامل همان literal `\n` نامعتبر در declaration ثابت‌هاست که commit بعدی اصلاحش کرد. |

**نکات پیگیری:** جستجوی SQL LIKE با wildcardهای ورودی کاربر، رفتار wildcard را به کاربر واگذار می‌کند؛ اگر جستجوی literal مدنظر باشد باید escape و ESCAPE clause درست پیاده‌سازی و تست شود. مسیر import/export باید با فایل خراب، ورودی حجیم، مجوز URI و بازیابی تراکنشی تست شود. README تاریخچه‌ای از وضعیت همان commit است و وضعیت فعلی را به‌تنهایی نشان نمی‌دهد.

**پوشش فعلی:** ۴۹ از ۶۹ commit؛ ۲۰ commit دیگر باقی مانده‌اند.


## 18. ممیزی مستقیم فایل‌ها و patch — batch پنجم

۶ commit دیگر بررسی شد:

| Commit | فایل | یافته مستند از diff |
|---|---|---|
| `549985ebbba3` | `MainActivity.java` | بازطراحی عمده رابط ماه/agenda با کارت‌ها، toolbar و سبک بصری جدید؛ منطق اولیه تقویم و رویدادها نیز بازآرایی شد. این commit پایه UIای است که نماهای بعدی روی آن توسعه یافتند. |
| `8619bd738ab9` | `AndroidManifest.xml` | یک تعریف تکراری ReminderReceiver حذف شد؛ تعریف receiver دیگر برای intentهای یادآور باقی ماند. |
| `a2771e054625` | `AndroidManifest.xml` | مجوزهای POST_NOTIFICATIONS و RECEIVE_BOOT_COMPLETED اضافه شدند؛ در همین patch به‌اشتباه/موقتاً دو receiver با نام ReminderReceiver دیده می‌شود که یکی intent فیلتر BOOT_COMPLETED دارد؛ commitهای بعدی آن را به BootReceiver جدا کردند. |
| `2b0277fe16d7` | `MainActivity.java` | کنترل فعال‌سازی یادآور و انتخاب ساعت به افزودن/ویرایش رویداد اضافه شد؛ timestamp بر مبنای تقویم فارسی و تاریخ انتخاب‌شده ساخته می‌شود؛ زمان‌های گذشته توسط scheduler نادیده گرفته می‌شوند. |
| `ceeef3413294` | `EventDatabase.java` | updateEvent اکنون reminder_at را هم ذخیره می‌کند؛ allEventsWithReminders برای بازیابی alarmها اضافه شد. |
| `797fd27527ca` | `ReminderScheduler.java` | زمان‌بندی و لغو AlarmManager، ساخت PendingIntent immutable، بازیابی همه یادآورها از SQLite پس از reboot اضافه شد؛ cancel همچنین notification هم‌شماره را حذف می‌کند. در diff یک فراخوانی getSystemService اضافی و بدون استفاده برای Notification service دیده می‌شود. |

**نکات پیگیری:** در manifest ابتدا receiver اشتباه تکراری/نام‌گذاری‌شده وجود داشته و با commitهای بعدی تفکیک شده است. در زمان‌بندی، مجوز دقیق alarm در نسخه‌های جدید Android و رفتار Doze/تغییر timezone باید روی دستگاه واقعی آزمون شود. ساخت timestamp با Calendar شمسی و بازیابی آن از timestamp میلادی نیز باید در تست‌های مرزی پوشش داده شود.

**پوشش فعلی:** ۴۹ از ۶۹ commit؛ ۲۰ commit دیگر باقی مانده‌اند.


## 19. ممیزی مستقیم فایل‌ها و patch — batch ششم

۶ commit دیگر بررسی شد:

| Commit | فایل | یافته مستند از diff |
|---|---|---|
| `2fb5d1268709` | `ReminderReceiver.java` | BroadcastReceiver برای اعلان یادآور اضافه شد؛ در نسخه اولیه همین receiver هم BOOT_COMPLETED را مدیریت می‌کرد و هم اعلان را می‌ساخت؛ بعداً منطق boot به BootReceiver جدا منتقل شد. |
| `582a72979cb1` | `README.md` | معرفی اولیه قابلیت‌های موجود و محدودیت‌ها به‌روزرسانی شد؛ در این snapshot یادآورها هنوز کامل‌نشده اعلام شده‌اند، چون پیاده‌سازی بعدی در commitهای بعد آمده است. |
| `c05796562926` | `.github/workflows/android.yml` | مجوز workflow به contents: read محدود شد و artifact مربوط به debug APK با retention چهارده‌روزه اضافه شد. |
| `867d699667dc` | `MainActivity.java` | فراخوانی addEvent با پارامتر reminderAt=0 سازگار شد؛ مسیر افزودن رویداد قبل از قابلیت یادآور به امضای جدید دیتابیس تطبیق یافت. |
| `1ef483a8e580` | `EventDatabase.java` | DB_VERSION از ۱ به ۲ رفت؛ ستون reminder_at با default صفر اضافه و migration با ALTER TABLE انجام شد؛ EventItem و addEvent/eventsForDay برای reminderAt توسعه یافتند. |
| `254e439fc5bc` | `MainActivity.java` | GridLayout از header روزهای هفته حذف و LinearLayout با وزن مساوی جایگزین شد؛ تبدیل ارقام فارسی برای عنوان ماه، روزها و برچسب انتخاب‌شده اضافه شد؛ import بلااستفاده GridLayout حذف شد. |

**نکات پیگیری:** migration دیتابیس با ALTER TABLE و default صفر، طبق patch داده‌های قبلی را حفظ می‌کند؛ با این حال باید روی DB نسخه ۱ واقعی و مسیر ارتقا/rollback تست شود. ساختار Workflow فقط artifact debug را در این مرحله نگه می‌دارد؛ این commit اثبات‌کننده build موفق نیست.

**پوشش فعلی:** ۴۹ از ۶۹ commit؛ ۲۰ commit دیگر باقی مانده‌اند.


## 21. ممیزی مستقیم فایل‌ها و patch — batch هشتم

۶ commit دیگر بررسی شد:

| Commit | فایل | یافته مستند از diff |
|---|---|---|
| `e94536be26d7` | `MainActivity.java` | فهرست رویدادهای روز از TextView ساده به ScrollView و ردیف‌های قابل انتخاب تبدیل شد؛ showEditDialog برای ویرایش/حذف رویداد اضافه شد. |
| `83f10974efbf` | `EventDatabase.java` | EventItem با شناسه پایدار اضافه شد و eventsForDay به‌جای عنوان رشته‌ای، id و title برمی‌گرداند تا رویداد قابل ویرایش/حذف باشد. |
| `f673805a80bc` | `EventDatabase.java` | updateEvent و deleteEvent با شرط id اضافه شدند. |
| `9d11d1c9407f` | `MainActivity.java` | استفاده از PersianCalendar اختصاصی به ICU Calendar با ULocale fa_IR@calendar=persian تغییر کرد؛ یک GridLayout.LayoutParams نیز اصلاح شد. |
| `2fed3db494cf` | `MainActivity.java` | دسترسی به year/month/day و تغییر ماه از ثابت‌های PersianCalendar به Calendar عمومی ICU تغییر یافت؛ GridLayout spec اصلاح شد. |
| `89a7894e9e80` | `EventDatabase.java` | پایگاه داده SQLite اولیه ایجاد شد؛ جدول events شامل id، title، تاریخ شمسی و created_at و index تاریخ است؛ migration هنوز فقط placeholder بود. |

**نکات پیگیری:** تاریخ شمسی به ICU با locale مشخص متکی است؛ آزمون کبیسه، مرز سال و تطبیق روز هفته باید جداگانه وجود داشته باشد. CRUD رویداد با id پایدار پیاده‌سازی شده، اما patchها به‌تنهایی پوشش آزمون دیتابیس را نشان نمی‌دهند.

**پوشش فعلی:** ۴۹ از ۶۹ commit؛ ۲۰ commit دیگر باقی مانده‌اند.


## 22. ممیزی مستقیم فایل‌ها و patch — batch نهم

۵ commit قدیمی‌تر از پایه اولیه پروژه بررسی شد:

| Commit | فایل | یافته مستند از diff |
|---|---|---|
| `fa4ddc127b92` | `app/src/main/AndroidManifest.xml` | Manifest اولیه، label فارسی، supportsRtl، theme ساده و MainActivity به‌عنوان LAUNCHER با exported=true را تعریف می‌کند. در این نسخه permission خاصی برای اعلان یا storage وجود ندارد. |
| `d92a56f1b668` | `app/build.gradle` | ماژول Android اولیه با namespace و applicationId یکسان، compile/target SDK 35، minSdk 23 و Java 17 ساخته شد. |
| `e4a54faffbc9` | `gradle.properties` | heap پیش‌فرض Gradle روی ۲ گیگابایت و AndroidX فعال شد. |
| `e25ccac54003` | `build.gradle` ریشه | Android Gradle Plugin نسخه 8.7.3 به‌صورت apply false تعریف شد. |
| `73db7acf0f7b` | `settings.gradle` | مخزن‌های plugin و dependency، نام پروژه Taghvim و include ماژول app تعریف شدند. |

**نکته ممیزی:** این commitها اسکلت build و manifest اولیه را تشکیل می‌دهند. تفاوت minSdk اولیه 23 با تغییر بعدی به 24 در commit `d8b5258e` باید به‌عنوان تصمیم سازگاری ثبت شود؛ دلیل فنی تغییر در diff آن commit توضیح داده نشده است. همچنین وجود targetSdk 35 بدون مشاهده manifest نهایی و تست runtime برای نتیجه‌گیری درباره مجوزهای اعلان کافی نیست.

**پوشش به‌روز:** ۵۵ commit یکتا از تاریخچه ۷۲ commitی فعلی دارای بررسی مستقیم فایل/patch هستند؛ ۱۵ commit دیگر باقی مانده‌اند.


## 23. ممیزی مستقیم فایل‌ها و patch — batch دهم

پنج commit پایه‌ای دیگر از تاریخچه پروژه بررسی شدند (این موارد در batch نهم گزارش نشده‌اند؛ تعداد یکتا به‌روزرسانی شده است):

| Commit | فایل | یافته مستند از diff |
|---|---|---|
| `fa4ddc127b92` | `app/src/main/AndroidManifest.xml` | Manifest launcher اولیه با MainActivity exported=true و supportsRtl ثبت شده است. |
| `d92a56f1b668` | `app/build.gradle` | تنظیمات اولیه Android module، SDK 35 و Java 17 اضافه شده‌اند. |
| `e4a54faffbc9` | `gradle.properties` | حافظه Gradle و AndroidX پیکربندی شده‌اند. |
| `e25ccac54003` | `build.gradle` | Android Gradle Plugin 8.7.3 تعریف شده است. |
| `73db7acf0f7b` | `settings.gradle` | ساختار اولیه پروژه و repositoryها تعریف شده‌اند. |

**اصلاح شمارش:** این پنج SHA در batch قبلی همین گزارش ثبت شده‌اند؛ بنابراین این بخش برای شفافیت cross-check است و به شمارش یکتای ممیزی اضافه نمی‌شود. پوشش واقعی این گزارش بر مبنای شناسه‌های یکتا ۵۴ commit از ۷۲ commit است؛ ۱۸ commit دیگر باقی مانده‌اند.
