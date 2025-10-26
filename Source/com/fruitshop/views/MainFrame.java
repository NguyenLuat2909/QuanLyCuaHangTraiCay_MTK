package com.fruitshop.views;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import com.fruitshop.services.*;
import com.fruitshop.models.*;
import com.fruitshop.decorators.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

/**
 * Giao diện chính của ứng dụng Quản lý Cửa hàng Trái cây
 * Tác giả: Nguyễn Thị Luật - 2212412
 */
public class MainFrame extends JFrame {
    private JTabbedPane tabbedPane;
    private ProductService productService;
    private CustomerService customerService;
    private OrderService orderService;

    public MainFrame() {
        // Khởi tạo services
        productService = new ProductService();
        customerService = new CustomerService();
        orderService = new OrderService();

        // Cấu hình JFrame
        setTitle("He Thong Quan Ly Cua Hang Trai Cay - Nguyen Thi Luat - 2212412");
        setSize(1400, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Tạo menu bar
        createMenuBar();

        // Tạo tabbed pane với style đẹp
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.BOLD, 14));
        tabbedPane.setBackground(Color.WHITE);
        tabbedPane.addTab("San pham", createProductPanel());
        tabbedPane.addTab("Khach hang", createCustomerPanel());
        tabbedPane.addTab("Don hang", createOrderPanel());
        tabbedPane.addTab("Thong ke", createStatisticsPanel());

        add(tabbedPane);
    }

    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        // Menu File
        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Thoát");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);

        // Menu Help
        JMenu helpMenu = new JMenu("Trợ giúp");
        JMenuItem aboutItem = new JMenuItem("Giới thiệu");
        aboutItem.addActionListener(e -> showAboutDialog());
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(helpMenu);

        setJMenuBar(menuBar);
    }

    private JPanel createProductPanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.setBackground(Color.WHITE);

        // Tiêu đề với background
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(46, 125, 50));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        JLabel titleLabel = new JLabel("QUAN LY SAN PHAM", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        panel.add(headerPanel, BorderLayout.NORTH);

        // Table với font rõ ràng
        String[] columns = {"ID", "Ten san pham", "Loai", "Don vi", "Gia ban", "Ton kho", "Xuat xu"};
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(tableModel);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(28);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(232, 245, 233));
        table.getTableHeader().setForeground(Color.BLACK);
        table.setSelectionBackground(new Color(200, 230, 201));
        table.setSelectionForeground(Color.BLACK);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        panel.add(scrollPane, BorderLayout.CENTER);

        // Button panel với màu sắc
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        
        JButton refreshBtn = createStyledButton("Lam moi", new Color(96, 125, 139));
        JButton addBtn = createStyledButton("Them", new Color(46, 125, 50));
        JButton editBtn = createStyledButton("Sua", new Color(251, 140, 0));
        JButton deleteBtn = createStyledButton("Xoa", new Color(229, 57, 53));
        
        JLabel searchLabel = new JLabel("  Tim kiem: ");
        searchLabel.setFont(new Font("Arial", Font.BOLD, 14));
        JTextField searchField = new JTextField(25);
        searchField.setFont(new Font("Arial", Font.PLAIN, 14));
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
        JButton searchBtn = createStyledButton("Tim", new Color(33, 150, 243));

        buttonPanel.add(refreshBtn);
        buttonPanel.add(addBtn);
        buttonPanel.add(editBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(searchLabel);
        buttonPanel.add(searchField);
        buttonPanel.add(searchBtn);

        panel.add(buttonPanel, BorderLayout.SOUTH);

        // Load dữ liệu
        refreshBtn.addActionListener(e -> loadProducts(tableModel));
        searchBtn.addActionListener(e -> searchProducts(tableModel, searchField.getText()));
        
        addBtn.addActionListener(e -> showAddProductDialog(tableModel));
        editBtn.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int productId = (int) tableModel.getValueAt(selectedRow, 0);
                showEditProductDialog(tableModel, productId);
            } else {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn sản phẩm cần sửa!");
            }
        });
        
        deleteBtn.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int productId = (int) tableModel.getValueAt(selectedRow, 0);
                deleteProduct(tableModel, productId);
            } else {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn sản phẩm cần xóa!");
            }
        });

        // Load initial data
        loadProducts(tableModel);

        return panel;
    }

    private JPanel createCustomerPanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.setBackground(Color.WHITE);

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(0, 121, 107));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        JLabel titleLabel = new JLabel("QUAN LY KHACH HANG", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        panel.add(headerPanel, BorderLayout.NORTH);

        // Table
        String[] columns = {"ID", "Ho va ten", "So dien thoai", "Email", "Dia chi", "Diem tich luy"};
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(tableModel);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(28);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(224, 242, 241));
        table.getTableHeader().setForeground(Color.BLACK);
        table.setSelectionBackground(new Color(178, 223, 219));
        table.setSelectionForeground(Color.BLACK);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        panel.add(scrollPane, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        
        JButton refreshBtn = createStyledButton("Lam moi", new Color(96, 125, 139));
        JButton addBtn = createStyledButton("Them", new Color(0, 121, 107));
        JButton editBtn = createStyledButton("Sua", new Color(251, 140, 0));
        JButton deleteBtn = createStyledButton("Xoa", new Color(229, 57, 53));

        buttonPanel.add(refreshBtn);
        buttonPanel.add(addBtn);
        buttonPanel.add(editBtn);
        buttonPanel.add(deleteBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        refreshBtn.addActionListener(e -> loadCustomers(tableModel));
        addBtn.addActionListener(e -> showAddCustomerDialog(tableModel));
        
        // Load initial data
        loadCustomers(tableModel);

        return panel;
    }

    private JPanel createOrderPanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.setBackground(Color.WHITE);

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(233, 30, 99));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        JLabel titleLabel = new JLabel("QUAN LY DON HANG", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        panel.add(headerPanel, BorderLayout.NORTH);

        // Table
        String[] columns = {"Ma DH", "Ma KH", "Ma NV", "Tong tien", "Giam gia", "Thanh tien", "Trang thai", "Ngay tao"};
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(tableModel);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(28);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(252, 228, 236));
        table.getTableHeader().setForeground(Color.BLACK);
        table.setSelectionBackground(new Color(248, 187, 208));
        table.setSelectionForeground(Color.BLACK);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        panel.add(scrollPane, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        
        JButton refreshBtn = createStyledButton("Lam moi", new Color(96, 125, 139));
        JButton createBtn = createStyledButton("Tao don hang", new Color(233, 30, 99));
        JButton viewBtn = createStyledButton("Xem chi tiet", new Color(63, 81, 181));
        JButton deleteBtn = createStyledButton("Xoa don", new Color(229, 57, 53));

        buttonPanel.add(refreshBtn);
        buttonPanel.add(createBtn);
        buttonPanel.add(viewBtn);
        buttonPanel.add(deleteBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        refreshBtn.addActionListener(e -> loadOrders(tableModel));
        createBtn.addActionListener(e -> showCreateOrderDialog(tableModel));
        viewBtn.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int orderId = (int) tableModel.getValueAt(selectedRow, 0);
                showOrderDetails(orderId);
            } else {
                JOptionPane.showMessageDialog(this, "Vui long chon don hang can xem!");
            }
        });
        deleteBtn.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int orderId = (int) tableModel.getValueAt(selectedRow, 0);
                deleteOrder(tableModel, orderId);
            } else {
                JOptionPane.showMessageDialog(this, "Vui long chon don hang can xoa!");
            }
        });
        
        // Load initial data
        loadOrders(tableModel);

        return panel;
    }

    private JPanel createStatisticsPanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.setBackground(Color.WHITE);

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(156, 39, 176));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        JLabel titleLabel = new JLabel("THỐNG KÊ HỆ THỐNG", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        panel.add(headerPanel, BorderLayout.NORTH);

        // Main stats panel với grid layout
        JPanel statsPanel = new JPanel(new GridLayout(3, 1, 20, 20));
        statsPanel.setBackground(Color.WHITE);
        statsPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        try {
            int productCount = productService.getAllProducts().size();
            int customerCount = customerService.getAllCustomers().size();
            int orderCount = orderService.getAllOrders().size();

            // Card sản phẩm
            JPanel productCard = createStatCard("Tổng số sản phẩm", String.valueOf(productCount), new Color(46, 125, 50));
            statsPanel.add(productCard);

            // Card khách hàng
            JPanel customerCard = createStatCard("Tổng số khách hàng", String.valueOf(customerCount), new Color(0, 121, 107));
            statsPanel.add(customerCard);

            // Card đơn hàng
            JPanel orderCard = createStatCard("Tổng số đơn hàng", String.valueOf(orderCount), new Color(233, 30, 99));
            statsPanel.add(orderCard);

        } catch (Exception e) {
            JLabel errorLabel = new JLabel("❌ Lỗi tải thống kê: " + e.getMessage());
            errorLabel.setFont(new Font("Arial", Font.BOLD, 16));
            errorLabel.setForeground(Color.RED);
            statsPanel.add(errorLabel);
        }

        panel.add(statsPanel, BorderLayout.CENTER);

        // Footer note
        JLabel noteLabel = new JLabel("📝 Dữ liệu được cập nhật theo thời gian thực", SwingConstants.CENTER);
        noteLabel.setFont(new Font("Arial", Font.ITALIC, 13));
        noteLabel.setForeground(new Color(100, 100, 100));
        noteLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 20, 10));
        panel.add(noteLabel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createStatCard(String title, String value, Color color) {
        JPanel card = new JPanel(new BorderLayout(10, 10));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color, 3),
            BorderFactory.createEmptyBorder(25, 30, 25, 30)
        ));

        // Title
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(color);
        card.add(titleLabel, BorderLayout.WEST);

        // Value
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 48));
        valueLabel.setForeground(color);
        valueLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    // Helper methods
    private void loadProducts(DefaultTableModel model) {
        model.setRowCount(0);
        try {
            List<Product> products = productService.getAllProducts();
            for (Product p : products) {
                model.addRow(new Object[]{
                    p.getId(), p.getName(), p.getCategory(), p.getUnit(),
                    String.format("%,.0f₫", p.getPrice()),
                    p.getStockQuantity(), p.getOrigin()
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage());
        }
    }

    private void searchProducts(DefaultTableModel model, String keyword) {
        model.setRowCount(0);
        try {
            List<Product> products = productService.searchProductsByName(keyword);
            for (Product p : products) {
                model.addRow(new Object[]{
                    p.getId(), p.getName(), p.getCategory(), p.getUnit(),
                    String.format("%,.0f₫", p.getPrice()),
                    p.getStockQuantity(), p.getOrigin()
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage());
        }
    }

    private void loadCustomers(DefaultTableModel model) {
        model.setRowCount(0);
        try {
            List<Customer> customers = customerService.getAllCustomers();
            for (Customer c : customers) {
                model.addRow(new Object[]{
                    c.getId(), c.getFullName(), c.getPhone(), 
                    c.getEmail(), c.getAddress(), c.getLoyaltyPoints()
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage());
        }
    }

    private void loadOrders(DefaultTableModel model) {
        model.setRowCount(0);
        try {
            List<Order> orders = orderService.getAllOrders();
            for (Order o : orders) {
                model.addRow(new Object[]{
                    o.getId(), o.getCustomerId(), o.getStaffId(),
                    String.format("%,.0f₫", o.getTotalAmount()),
                    String.format("%,.0f₫", o.getDiscount()),
                    String.format("%,.0f₫", o.getFinalAmount()),
                    o.getStatus(), o.getCreatedAt()
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage());
        }
    }

    private void showAddProductDialog(DefaultTableModel model) {
        JTextField nameField = new JTextField(20);
        JTextField categoryField = new JTextField(20);
        JTextField unitField = new JTextField(10);
        JTextField priceField = new JTextField(15);
        JTextField stockField = new JTextField(10);
        JTextField originField = new JTextField(20);
        JTextArea descArea = new JTextArea(3, 20);

        JPanel panel = new JPanel(new GridLayout(7, 2, 5, 5));
        panel.add(new JLabel("Tên sản phẩm:"));
        panel.add(nameField);
        panel.add(new JLabel("Loại:"));
        panel.add(categoryField);
        panel.add(new JLabel("Đơn vị:"));
        panel.add(unitField);
        panel.add(new JLabel("Giá:"));
        panel.add(priceField);
        panel.add(new JLabel("Số lượng:"));
        panel.add(stockField);
        panel.add(new JLabel("Xuất xứ:"));
        panel.add(originField);
        panel.add(new JLabel("Mô tả:"));
        panel.add(new JScrollPane(descArea));

        int result = JOptionPane.showConfirmDialog(this, panel, "Thêm sản phẩm mới", 
                                                   JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                Product product = new Product();
                product.setName(nameField.getText());
                product.setCategory(categoryField.getText());
                product.setUnit(unitField.getText());
                product.setPrice(Double.parseDouble(priceField.getText()));
                product.setStockQuantity(Double.parseDouble(stockField.getText()));
                product.setOrigin(originField.getText());
                product.setDescription(descArea.getText());

                // Sử dụng Decorator Pattern
                DatabaseOperation operation = new BaseDatabaseOperation("Thêm sản phẩm") {
                    @Override
                    public void execute() throws Exception {
                        productService.addProduct(product);
                    }
                };
                operation = new LoggingDecorator(operation, "CREATE", "Product", null, "Admin");
                operation.execute();

                loadProducts(model);
                JOptionPane.showMessageDialog(this, "Thêm sản phẩm thành công!");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage());
            }
        }
    }

    private void showEditProductDialog(DefaultTableModel model, int productId) {
        try {
            Product product = productService.getProductById(productId);
            if (product == null) return;

            JTextField nameField = new JTextField(product.getName(), 20);
            JTextField categoryField = new JTextField(product.getCategory(), 20);
            JTextField priceField = new JTextField(String.valueOf(product.getPrice()), 15);
            JTextField stockField = new JTextField(String.valueOf(product.getStockQuantity()), 10);

            JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));
            panel.add(new JLabel("Tên:"));
            panel.add(nameField);
            panel.add(new JLabel("Loại:"));
            panel.add(categoryField);
            panel.add(new JLabel("Giá:"));
            panel.add(priceField);
            panel.add(new JLabel("Tồn kho:"));
            panel.add(stockField);

            int result = JOptionPane.showConfirmDialog(this, panel, "Sửa sản phẩm", 
                                                       JOptionPane.OK_CANCEL_OPTION);
            if (result == JOptionPane.OK_OPTION) {
                product.setName(nameField.getText());
                product.setCategory(categoryField.getText());
                product.setPrice(Double.parseDouble(priceField.getText()));
                product.setStockQuantity(Double.parseDouble(stockField.getText()));

                DatabaseOperation operation = new BaseDatabaseOperation("Cập nhật sản phẩm") {
                    @Override
                    public void execute() throws Exception {
                        productService.updateProduct(product);
                    }
                };
                operation = new LoggingDecorator(operation, "UPDATE", "Product", productId, "Admin");
                operation.execute();

                loadProducts(model);
                JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage());
        }
    }

    private void deleteProduct(DefaultTableModel model, int productId) {
        int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn xóa?", 
                                                    "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                DatabaseOperation operation = new BaseDatabaseOperation("Xóa sản phẩm") {
                    @Override
                    public void execute() throws Exception {
                        productService.deleteProduct(productId);
                    }
                };
                operation = new LoggingDecorator(operation, "DELETE", "Product", productId, "Admin");
                operation.execute();

                loadProducts(model);
                JOptionPane.showMessageDialog(this, "Xóa thành công!");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage());
            }
        }
    }

    private void showAddCustomerDialog(DefaultTableModel model) {
        JTextField nameField = new JTextField(20);
        JTextField phoneField = new JTextField(15);
        JTextField emailField = new JTextField(20);
        JTextField addressField = new JTextField(30);

        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));
        panel.add(new JLabel("Họ tên:"));
        panel.add(nameField);
        panel.add(new JLabel("Số điện thoại:"));
        panel.add(phoneField);
        panel.add(new JLabel("Email:"));
        panel.add(emailField);
        panel.add(new JLabel("Địa chỉ:"));
        panel.add(addressField);

        int result = JOptionPane.showConfirmDialog(this, panel, "Thêm khách hàng", 
                                                   JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                Customer customer = new Customer();
                customer.setFullName(nameField.getText());
                customer.setPhone(phoneField.getText());
                customer.setEmail(emailField.getText());
                customer.setAddress(addressField.getText());

                DatabaseOperation operation = new BaseDatabaseOperation("Thêm khách hàng") {
                    @Override
                    public void execute() throws Exception {
                        customerService.addCustomer(customer);
                    }
                };
                operation = new LoggingDecorator(operation, "CREATE", "Customer", null, "Admin");
                operation.execute();

                loadCustomers(model);
                JOptionPane.showMessageDialog(this, "Thêm khách hàng thành công!");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage());
            }
        }
    }

    private void showCreateOrderDialog(DefaultTableModel model) {
        CreateOrderDialog dialog = new CreateOrderDialog(this);
        dialog.setVisible(true);
        
        // Nếu tạo đơn hàng thành công, reload danh sách
        if (dialog.isOrderCreated()) {
            loadOrders(model);
        }
    }
    
    private void showOrderDetails(int orderId) {
        try {
            Order order = orderService.getOrderById(orderId);
            if (order == null) {
                JOptionPane.showMessageDialog(this, "Không tìm thấy đơn hàng!");
                return;
            }
            
            StringBuilder details = new StringBuilder();
            details.append("═══════════ CHI TIẾT ĐƠN HÀNG ═══════════\n\n");
            details.append(String.format("Mã đơn hàng: %d\n", order.getId()));
            details.append(String.format("Mã khách hàng: %s\n", order.getCustomerId() != null ? order.getCustomerId() : "Khách vãng lai"));
            details.append(String.format("Mã nhân viên: %d\n", order.getStaffId()));
            details.append(String.format("Trạng thái: %s\n", order.getStatus()));
            details.append(String.format("Thanh toán: %s\n", order.getPaymentMethod()));
            details.append(String.format("Ngày tạo: %s\n\n", order.getCreatedAt()));
            
            details.append("───────── Danh sách sản phẩm ─────────\n");
            for (OrderDetail detail : order.getDetails()) {
                details.append(String.format("• %s - SL: %.1f - Giá: %,.0f₫ = %,.0f₫\n",
                    detail.getProductName(), detail.getQuantity(), 
                    detail.getUnitPrice(), detail.getSubtotal()));
            }
            
            details.append("\n══════════════════════════════════════\n");
            details.append(String.format("Tổng tiền:      %,15.0f₫\n", order.getTotalAmount()));
            details.append(String.format("Giảm giá:       %,15.0f₫\n", order.getDiscount()));
            details.append(String.format("Thành tiền:     %,15.0f₫\n", order.getFinalAmount()));
            details.append("══════════════════════════════════════\n");
            
            if (order.getNotes() != null && !order.getNotes().isEmpty()) {
                details.append(String.format("\nGhi chú: %s\n", order.getNotes()));
            }
            
            JTextArea textArea = new JTextArea(details.toString());
            textArea.setFont(new Font("Consolas", Font.PLAIN, 13));
            textArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setPreferredSize(new Dimension(500, 400));
            
            JOptionPane.showMessageDialog(this, scrollPane, 
                "Chi tiết đơn hàng #" + orderId, JOptionPane.INFORMATION_MESSAGE);
                
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage(), 
                "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void deleteOrder(DefaultTableModel model, int orderId) {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Bạn có chắc muốn xóa đơn hàng #" + orderId + "?\n" +
            "Thao tác này không thể hoàn tác!",
            "Xác nhận xóa", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                orderService.deleteOrder(orderId);
                loadOrders(model);
                JOptionPane.showMessageDialog(this, "Xóa đơn hàng thành công!");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Lỗi xóa đơn hàng: " + e.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void showAboutDialog() {
        JOptionPane.showMessageDialog(this,
            "Hệ thống Quản lý Cửa hàng Trái cây\n\n" +
            "Sinh viên: Nguyễn Thị Luật\n" +
            "MSSV: 2212412\n" +
            "Môn: Mẫu thiết kế\n\n" +
            "Design Patterns:\n" +
            "- Singleton Pattern: DatabaseManager\n" +
            "- Decorator Pattern: LoggingDecorator, ValidationDecorator",
            "Giới thiệu", JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Tạo button với style đẹp
     */
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        
        // Hover effect
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(bgColor.darker());
            }
            public void mouseExited(MouseEvent e) {
                button.setBackground(bgColor);
            }
        });
        
        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
