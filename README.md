# اختيار رقم عشوائي — Kotlin Android

تطبيق Android أصلي بلغة Kotlin لاختيار رقم عشوائي بين حد أدنى وحد أقصى.

## المزايا

واجهة عربية تعمل من اليمين إلى اليسار، مع إدخال الحد الأدنى والحد الأقصى وزر لاختيار رقم عشوائي وزر لمسح النتيجة. يتضمن التطبيق تحققًا من القيم الفارغة والأرقام غير الصحيحة وترتيب النطاق.

## بناء APK من الجوال

المشروع يتضمن ملف GitHub Actions في المسار `.github/workflows/build-apk.yml`. بعد رفع محتويات المشروع إلى GitHub، افتح تبويب **Actions** وشغّل مهمة **Build APK**. بعد نجاحها نزّل الـ Artifact باسم `random-number-debug-apk` وستجد بداخله ملف `app-debug.apk`.

للتفاصيل، راجع ملف [BUILD_APK.md](BUILD_APK.md).

## التشغيل في Android Studio

افتح المجلد في Android Studio ثم شغّل مهمة `app > Tasks > build > assembleDebug` أو شغّل التطبيق على محاكي أو جهاز Android.

المشروع يستخدم Kotlin 2.0.21 وAndroid Gradle Plugin 8.7.3 وcompileSdk 35 وminSdk 24.
