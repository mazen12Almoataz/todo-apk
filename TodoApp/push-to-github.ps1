<#
.SYNOPSIS
    يرفع مشروع TodoApp إلى GitHub ويفعل GitHub Actions لبناء APK

.DESCRIPTION
    هذا السكريبت يهيئ Git، يعمل commit، يربط المستودع البعيد، ويدفع الكود.
    بعد الدفع، سيبدأ GitHub Actions ببناء الـ APK تلقائياً.
#>

Write-Host "============================================" -ForegroundColor Cyan
Write-Host "  رفع مشروع TodoApp إلى GitHub" -ForegroundColor Cyan
Write-Host "============================================" -ForegroundColor Cyan
Write-Host ""

# التحقق من وجود Git
try {
    $gitVersion = git --version
    Write-Host "[✓] Git متوفر: $gitVersion" -ForegroundColor Green
} catch {
    Write-Host "[✗] Git غير مثبت!" -ForegroundColor Red
    Write-Host "حمل Git من: https://git-scm.com/download/win" -ForegroundColor Yellow
    Read-Host "اضغط Enter للخروج"
    exit 1
}

Write-Host ""
Write-Host "[1/6] تهيئة مستودع Git..." -ForegroundColor Yellow
if (-not (Test-Path ".git")) {
    git init
    Write-Host "  تم تهيئة Git" -ForegroundColor Green
} else {
    Write-Host "  Git مهيأ مسبقاً" -ForegroundColor Gray
}

Write-Host ""
Write-Host "[2/6] إضافة جميع الملفات..." -ForegroundColor Yellow
git add .

Write-Host ""
Write-Host "[3/6] عمل Commit أولي..." -ForegroundColor Yellow
try {
    git commit -m "feat: initial commit - TodoApp with Kotlin, Compose, Room, MVVM"
    Write-Host "  تم الـ Commit" -ForegroundColor Green
} catch {
    Write-Host "  لا يوجد تغييرات جديدة (قد يكون تم مسبقاً)" -ForegroundColor Gray
}

Write-Host ""
Write-Host "[4/6] تعيين الفرع الرئيسي كـ main..." -ForegroundColor Yellow
git branch -M main

Write-Host ""
Write-Host "[5/6] ربط المستودع البعيد (GitHub)..." -ForegroundColor Yellow
Write-Host ""
Write-Host "يرجى إنشاء مستودع جديد على GitHub أولاً:" -ForegroundColor Cyan
Write-Host "  1. ادخل على: https://github.com/new" -ForegroundColor Gray
Write-Host "  2. اسم المستودع: TodoApp" -ForegroundColor Gray
Write-Host "  3. اجعله Public أو Private" -ForegroundColor Gray
Write-Host "  4. لا تهيئ README أو .gitignore أو License (موجودين بالفعل)" -ForegroundColor Gray
Write-Host "  5. اضغط 'Create repository'" -ForegroundColor Gray
Write-Host ""
Write-Host "انسخ رابط المستودع (HTTPS) - سيكون بالشكل:" -ForegroundColor Cyan
Write-Host "  https://github.com/اسم_المستخدم/TodoApp.git" -ForegroundColor Gray
Write-Host ""

$REPO_URL = Read-Host "أدخل رابط مستودع GitHub"
if (-not $REPO_URL) {
    Write-Host "لم يتم إدخال رابط. الخروج..." -ForegroundColor Red
    Read-Host "اضغط Enter للخروج"
    exit 1
}

git remote remove origin 2>$null
git remote add origin $REPO_URL
Write-Host "  تم ربط المستودع البعيد: $REPO_URL" -ForegroundColor Green

Write-Host ""
Write-Host "[6/6] دفع الكود إلى GitHub..." -ForegroundColor Yellow
Write-Host "(قد يطلب منك تسجيل الدخول - استخدم Personal Access Token ككلمة مرور)" -ForegroundColor Gray
Write-Host ""

try {
    git push -u origin main
    Write-Host ""
    Write-Host "============================================" -ForegroundColor Cyan
    Write-Host "  ✅ تم بنجاح! الكود الآن على GitHub" -ForegroundColor Green
    Write-Host "============================================" -ForegroundColor Cyan
    Write-Host ""
    Write-Host "الخطوة التالية:" -ForegroundColor Cyan
    Write-Host "  1. ادخل على: $($REPO_URL.TrimEnd('.git'))/actions" -ForegroundColor Gray
    Write-Host "  2. ستجد 'Build APK' قيد التشغيل أو منتهياً" -ForegroundColor Gray
    Write-Host "  3. اضغط على الـ workflow ثم 'app-debug-apk' لتحميل الـ APK" -ForegroundColor Gray
    Write-Host ""
} catch {
    Write-Host ""
    Write-Host "============================================" -ForegroundColor Red
    Write-Host "  ❌ فشل في الدفع" -ForegroundColor Red
    Write-Host "============================================" -ForegroundColor Red
    Write-Host ""
    Write-Host "تحقق من:" -ForegroundColor Yellow
    Write-Host "  - رابط المستودع صحيح" -ForegroundColor Gray
    Write-Host "  - لديك صلاحية الكتابة" -ForegroundColor Gray
    Write-Host "  - تستخدم Personal Access Token (وليس كلمة مرور الحساب)" -ForegroundColor Gray
    Write-Host ""
    Write-Host "لإنشاء Personal Access Token:" -ForegroundColor Cyan
    Write-Host "  1. GitHub Settings > Developer settings > Personal access tokens > Tokens (classic)" -ForegroundColor Gray
    Write-Host "  2. Generate new token (classic)" -ForegroundColor Gray
    Write-Host "  3. اختر صلاحيات: repo, workflow" -ForegroundColor Gray
    Write-Host "  4. استخدم التوكن ككلمة مرور عند الطلب" -ForegroundColor Gray
    Write-Host ""
}

Read-Host "اضغط Enter للخروج"