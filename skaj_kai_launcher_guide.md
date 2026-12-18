# راهنمای اتصال فرانت‌اند کافه کای به بک‌اند `Skaj` (ورود دوگانه)

1. فایل `KaiCoffeeUI.kt` را در مسیر زیر داخل پروژه همکارتان قرار دهید:
   `shared/src/commonMain/kotlin/org/example/project/ui/kai/KaiCoffeeUI.kt`

2. در فایل `App.kt`، بر اساس `KaiPortalConfig.showKaiCoffeeEntry` مسیر شروع برنامه را بین `ENTRY_PORTAL`، `KAI_COFFEE_FRONTEND` و `SKAJ_ORIGINAL_APP` هدایت کنید.

3. **خاموش/روشن کردن گزینه کافه کای توسط همکارتان:**
   - `showKaiCoffeeEntry = true` => نمایش صفحه انتخاب دوگانه (ورود به کافه کای / ورود به نرم‌افزار اسکج)
   - `showKaiCoffeeEntry = false` => ورود مستقیم به نرم‌افزار اصلی `Skaj`
