# بناء التطبيق من الجوال عبر GitHub

## 1. إنشاء مستودع GitHub

1. افتح تطبيق GitHub أو الموقع من المتصفح.
2. اضغط **New repository**.
3. سمِّ المستودع مثلًا `random-number-kotlin`.
4. اجعله Public أو Private كما تفضّل.
5. لا تضف README أو `.gitignore` جديدًا، لأنهما موجودان داخل المشروع.

## 2. رفع الملفات

1. افتح المستودع الجديد.
2. اختر **Add file** ثم **Upload files**.
3. ارفع محتويات مجلد `random-number-kotlin`، وليس ملف ZIP نفسه.
4. تأكد أن الملفات تظهر بهذا الشكل في الصفحة الرئيسية:

```text
app/
build.gradle.kts
settings.gradle.kts
.github/workflows/build-apk.yml
```

5. اضغط **Commit changes**.

## 3. تشغيل بناء APK

بعد رفع الملفات، افتح تبويب **Actions** في المستودع. ستجد مهمة باسم **Build APK**.

- إذا بدأ البناء تلقائيًا، انتظر حتى تظهر علامة النجاح.
- أو اختر **Build APK** ثم اضغط **Run workflow** ثم **Run workflow** مرة أخرى.

## 4. تنزيل APK

1. افتح عملية البناء الناجحة.
2. انزل إلى قسم **Artifacts**.
3. اضغط `random-number-debug-apk` لتنزيل ملف ZIP.
4. فك ضغط الملف على الجوال، وستجد داخله:

```text
app-debug.apk
```

5. افتح ملف APK وثبّته. قد تحتاج إلى السماح بالتثبيت من هذا المصدر في إعدادات Android.

## ملاحظات

هذا ملف APK تجريبي Debug مناسب للتجربة والمشاركة الخاصة. للنشر على Google Play ستحتاج لاحقًا إلى إصدار Release موقّع بمفتاح رفع خاص.
