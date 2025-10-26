@echo off
REM Script biên dịch và chạy ứng dụng Quản lý Cửa hàng Trái cây
REM Tác giả: Nguyễn Thị Luật - 2212412

echo ========================================
echo  QUAN LY CUA HANG TRAI CAY
echo  Nguyen Thi Luat - 2212412
echo ========================================
echo.

REM Kiểm tra Java
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo Loi: Khong tim thay Java. Vui long cai dat Java JDK 11 tro len.
    pause
    exit /b 1
)

echo [1/3] Dang bien dich...
cd /d "%~dp0.."

REM Tạo thư mục bin nếu chưa có
if not exist "bin" mkdir bin

REM Tạo thư mục Database nếu chưa có
if not exist "Database" mkdir Database

REM Biên dịch từng thư mục
javac -encoding UTF-8 -d bin -cp "lib/*" Source/com/fruitshop/Main.java Source/com/fruitshop/models/*.java Source/com/fruitshop/database/*.java Source/com/fruitshop/decorators/*.java Source/com/fruitshop/services/*.java Source/com/fruitshop/views/*.java
if %errorlevel% neq 0 (
    echo Loi bien dich!
    pause
    exit /b 1
)

echo [2/3] Bien dich thanh cong!
echo [3/3] Dang khoi dong ung dung...
echo.

REM Chạy ứng dụng
java -cp "bin;lib/*" com.fruitshop.Main

pause
