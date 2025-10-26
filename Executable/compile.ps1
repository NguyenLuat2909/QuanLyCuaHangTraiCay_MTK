# Compile script for PowerShell
# Tạo thư mục bin
if (!(Test-Path "bin")) {
    New-Item -ItemType Directory -Path "bin"
}

# Biên dịch từng package
Write-Host "Compiling Java files..." -ForegroundColor Green

javac -encoding UTF-8 -d bin -cp "lib/*" `
    Source/com/fruitshop/Main.java `
    Source/com/fruitshop/models/Product.java `
    Source/com/fruitshop/models/Customer.java `
    Source/com/fruitshop/models/Staff.java `
    Source/com/fruitshop/models/OrderDetail.java `
    Source/com/fruitshop/models/Order.java `
    Source/com/fruitshop/database/DatabaseManager.java `
    Source/com/fruitshop/decorators/DatabaseOperation.java `
    Source/com/fruitshop/decorators/BaseDatabaseOperation.java `
    Source/com/fruitshop/decorators/DatabaseOperationDecorator.java `
    Source/com/fruitshop/decorators/LoggingDecorator.java `
    Source/com/fruitshop/decorators/ValidationDecorator.java `
    Source/com/fruitshop/services/ProductService.java `
    Source/com/fruitshop/services/CustomerService.java `
    Source/com/fruitshop/services/OrderService.java `
    Source/com/fruitshop/views/CreateOrderDialog.java `
    Source/com/fruitshop/views/MainFrame.java

if ($LASTEXITCODE -eq 0) {
    Write-Host "Compilation successful!" -ForegroundColor Green
    Write-Host "Running application..." -ForegroundColor Yellow
    java -cp "bin;lib/*" com.fruitshop.Main
} else {
    Write-Host "Compilation failed!" -ForegroundColor Red
    exit 1
}
