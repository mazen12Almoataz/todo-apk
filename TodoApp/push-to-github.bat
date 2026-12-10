@echo off
chcp 65001 >nul
echo ============================================
echo  رفع مشروع TodoApp إلى GitHub
echo ============================================
echo.

rem التحقق من وجود git
where git >nul 2>nul
if %errorlevel% neq 0 (
    echo [خطأ] Git غير مثبت على جهازك.
    echo حمل Git من: https://git-scm.com/download/win
    echo.
    pause
    exit /b 1
)

echo [1/6] تهيئة مستودع Git...
if not exist .git (
    git init
    echo تم تهيئة Git
) else (
    echo Git مهيأ مسبقاً
)

echo.
echo [2/6] إضافة جميع الملفات...
git add .

echo.
echo [3/6] عمل Commit أولي...
git commit -m "feat: initial commit - TodoApp with Kotlin, Compose, Room, MVVM" 2>nul
if %errorlevel% neq 0 (
    echo لا يوجد تغييرات جديدة للـ commit (قد يكون تم مسبقاً)
)

echo.
echo [4/6] تعيين الفرع الرئيسي كـ main...
git branch -M main

echo.
echo [5/6] ربط المستودع البعيد (GitHub)...
echo.
echo يرجى إنشاء مستودع جديد على GitHub أولاً:
echo   1. ادخل على: https://github.com/new
echo   2. اسم المستودع: TodoApp
echo   3. اجعله Public أو Private
echo   4. لا تهيئ README أو .gitignore أو License (موجودين بالفعل)
echo   5. اضغط "Create repository"
echo.
echo انسخ رابط المستودع (HTTPS) - سيكون بالشكل:
echo   https://github.com/اسم_المستخدم/TodoApp.git
echo.

set /p REPO_URL="أدخل رابط مستودع GitHub: "
if "%REPO_URL%"=="" (
    echo لم يتم إدخال رابط. الخروج...
    pause
    exit /b 1
)

git remote remove origin 2>nul
git remote add origin %REPO_URL%
echo تم ربط المستودع البعيد: %REPO_URL%

echo.
echo [6/6] دفع الكود إلى GitHub...
echo (قد يطلب منك تسجيل الدخول - استخدم Personal Access Token ككلمة مرور)
git push -u origin main

echo.
if %errorlevel% equ 0 (
    echo ============================================
    echo  ✅ تم بنجاح! الكود الآن على GitHub
    echo ============================================
    echo.
    echo الخطوة التالية:
    echo   1. ادخل على: %REPO_URL:~0,-4%/actions
    echo   2. ستجد "Build APK" قيد التشغيل أو منتهياً
    echo   3. اضغط على الـ workflow ثم "app-debug-apk" لتحميل الـ APK
    echo.
) else (
    echo ============================================
    echo  ❌ فشل في الدفع. تحقق من:
    echo   - رابط المستودع صحيح
    echo   - لديك صلاحية الكتابة
    echo   - تستخدم Personal Access Token (وليس كلمة مرور الحساب)
    echo ============================================
    echo.
    echo لإنشاء Personal Access Token:
    echo   1. GitHub Settings > Developer settings > Personal access tokens > Tokens (classic)
    echo   2. Generate new token (classic)
    echo   3. اختر صلاحيات: repo, workflow
    echo   4. استخدم التوكن ككلمة مرور عند الطلب
)

echo.
pause