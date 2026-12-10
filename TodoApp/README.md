# تطبيق المهام (TodoApp) - تطبيق أندرويد كامل

تطبيق قائمة مهام عصري ومكتمل المبني بـ **Kotlin + Jetpack Compose + Room Database** مع معمارية **MVVM**.

## 📱 الميزات

- ✅ **إضافة/تعديل/حذف المهام** مع عنوان ووصف
- ✅ **تمييز المهام كمكتملة/غير مكتملة** ب checkbox تفاعلي
- ✅ **فلترة المهام**: الكل / المعلقة / المكتملة
- ✅ **إحصائيات مباشرة**: عدد المهام المعلقة والمكتملة
- ✅ **حفظ دائم** باستخدام Room Database (SQLite)
- ✅ **واجهة عربية RTL** كاملة مع Material 3 Design
- ✅ **ثيم فاتح/داكن** تلقائي
- ✅ **Snackbar للإشعارات** (حفظ، حذف، أخطاء)
- ✅ **معمارية MVVM نظيفة** مع StateFlow و Flow

## 🏗️ التقنيات المستخدمة

| التقنية | الإصدار |
|----------|---------|
| **Kotlin** | 1.9.22 |
| **Jetpack Compose** | 2024.02.00 (BOM) |
| **Material 3** | أحدث |
| **Room Database** | 2.6.1 (مع KSP) |
| **Navigation Compose** | 2.7.7 |
| **Coroutines & Flow** | 1.8.0 |
| **Lifecycle/ViewModel** | 2.7.0 |
| **Min SDK** | 24 (Android 7.0) |
| **Target SDK** | 34 (Android 14) |
| **Compile SDK** | 34 |

## 📂 هيكل المشروع

```
TodoApp/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/todoapp/
│   │   │   ├── data/
│   │   │   │   ├── Task.kt              # Entity
│   │   │   │   ├── TaskDao.kt           # Data Access Object
│   │   │   │   ├── TodoDatabase.kt      # Room Database
│   │   │   │   └── TaskRepository.kt    # Repository Pattern
│   │   │   ├── ui/
│   │   │   │   ├── components/
│   │   │   │   │   ├── TaskItem.kt      # عنصر المهمة
│   │   │   │   │   ├── FilterChips.kt   # رقائق الفلترة
│   │   │   │   │   └── AddEditTaskDialog.kt  # حوار الإضافة/التعديل
│   │   │   │   ├── screens/
│   │   │   │   │   └── MainScreen.kt    # الشاشة الرئيسية
│   │   │   │   ├── theme/
│   │   │   │   │   └── Theme.kt         # Material 3 Theme
│   │   │   │   └── TaskViewModel.kt     # ViewModel
│   │   │   ├── TodoApplication.kt       # Application Class
│   │   │   └── MainActivity.kt          # Entry Point
│   │   ├── res/
│   │   │   ├── values/
│   │   │   │   ├── strings.xml          # النصوص العربية
│   │   │   │   ├── colors.xml           # ألوان Material 3
│   │   │   │   └── themes.xml           # الثيمات
│   │   │   └── xml/
│   │   │       ├── data_extraction_rules.xml
│   │   │       └── backup_rules.xml
│   │   └── AndroidManifest.xml
│   ├── build.gradle.kts
│   └── proguard-rules.pro
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
└── README.md
```

## 🚀 كيفية بناء وتشغيل التطبيق

### المتطلبات المسبقة

1. **Android Studio** (الأحدث - Ladybug 2024.2.1 أو أحدث)
2. **JDK 17** (مضمن مع Android Studio)
3. **Android SDK** مع API Level 34

### الخطوات

#### 1. فتح المشروع في Android Studio

```bash
# افتح Android Studio
# اختر "Open" → اختر مجلد TodoApp
# انتظر مزامنة Gradle
```

#### 2. بناء الـ APK (Debug)

**من Android Studio:**
1. `Build` → `Build Bundle(s) / APK(s)` → `Build APK(s)`
2. سيظهر إشعار في أسفل اليمين: "APK(s) generated successfully"
3. اضغط `locate` للعثور على الملف

**موقع ملف APK:**
```
app/build/outputs/apk/debug/app-debug.apk
```

#### 3. بناء الـ APK (Release - للتوزيع)

**من Android Studio:**
1. `Build` → `Generate Signed Bundle / APK`
2. اختر `APK` → `Next`
3. **إنشاء Keystore جديد** (لأول مرة):
   - اضغط `Create new`
   - املأ البيانات: Key store path, Password, Key alias, Key password, Validity (25+ سنة)
   - املأ معلومات الشهادة (اسمك، المؤسسة، الدولة)
4. اختر `release` → حدد `V1 (Jar Signature)` و `V2 (Full APK Signature)`
5. اضغط `Finish`

**موقع ملف APK الموقع:**
```
app/build/outputs/apk/release/app-release.apk
```

#### 4. من سطر الأوامر (Terminal)

```bash
# في مجلد المشروع
cd TodoApp

# Debug APK
./gradlew assembleDebug

# Release APK (يتطلب keystore في gradle.properties)
./gradlew assembleRelease
```

### تثبيت التطبيق على الجهاز

#### خيار أ: عبر Android Studio
1. وصّل الهاتف بـ USB مع تفعيل "USB Debugging"
2. اضغط زر التشغيل ▶️ في Android Studio

#### خيار ب: عبر ADB
```bash
# تثبيت Debug APK
adb install app/build/outputs/apk/debug/app-debug.apk

# تثبيت Release APK
adb install app/build/outputs/apk/release/app-release.apk
```

#### خيار ج: نقل ملف APK للهاتف
1. انسخ ملف `.apk` لهاتفك
2. افتح مدير الملفات واضغط على الملف
3. اسمح بـ "تثبيت من مصادر غير معروفة" إذا طُلب منك

## 🎨 لقطات الشاشة (المتوقعة)

- **الشاشة الرئيسية**: شريط علوي "مهامي" + إحصائيات + فلتر + قائمة مهام
- **إضافة مهمة**: حوارMaterial 3 مع حقل عنوان (إجباري) ووصف (اختياري)
- **تعديل مهمة**: نفس الحوار معبأ ببيانات المهمة
- **مهام مكتملة**: تظهر بخط مشطوب ولون أخضر فاتح
- **حالة فارغة**: أيقونة ورسالة تشجيعية حسب الفلتر المحدد

## 🔧 تخصيص التطبيق

### تغيير ألوان الثيم
عدّل `app/src/main/res/values/colors.xml` أو `ui/theme/Theme.kt`

### إضافة حقول جديدة للمهمة
1. عدّل `Task.kt` (Entity)
2. عدّل `TaskDao.kt` (Queries)
3. عدّل `AddEditTaskDialog.kt` (UI)
4. شغّل `Build` → `Clean Project` → `Rebuild Project`

### تغيير اللغة
ال textos في `strings.xml` - أضف ملفات `values-ar/`، `values-en/` للترجمة

## 🐛 استكشاف الأخطاء

| المشكلة | الحل |
|----------|-------|
| **Gradle Sync Failed** | `File` → `Invalidate Caches` → `Invalidate and Restart` |
| **KSP Error** | تأكد من تطابق إصدار KSP مع Kotlin في `build.gradle.kts` |
| **Room Schema Export** | أضف `ksp { arg("room.schemaLocation", "$projectDir/schemas") }` في `build.gradle.kts` |
| **Compose Preview لا يعمل** | تأكد من `buildFeatures { compose = true }` و `composeOptions` |

## 📄 الترخيص

هذا المشروع مفتوح المصدر للاستخدام التعليمي والشخصي.

## 🤝 المساهمة

مرحباً بالمساهمات! يرجى:
1. عمل Fork للمشروع
2. إنشاء فرع جديد (`git checkout -b feature/amazing-feature`)
3. Commit التغييرات (`git commit -m 'Add amazing feature'`)
4. Push للفرع (`git push origin feature/amazing-feature`)
5. فتح Pull Request

---

**تم إنشاؤه بـ ❤️ باستخدام Kotlin & Jetpack Compose**