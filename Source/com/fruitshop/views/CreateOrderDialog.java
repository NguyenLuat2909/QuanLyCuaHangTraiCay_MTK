package com.fruitshop.views;

import com.fruitshop.models.*;
import com.fruitshop.services.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Dialog tạo đơn hàng mới
 * Tác giả: Nguyễn Thị Luật - 2212412
 */
public class CreateOrderDialog extends JDialog {
    private CustomerService customerService;
    private ProductService productService;
    private OrderService orderService;
    
    private JComboBox<String> customerCombo;
    private JComboBox<String> staffCombo;
    private JComboBox<String> productCombo;
    private JTextField quantityField;
    private JTextField discountField;
    private JTextArea notesArea;
    private JComboBox<String> paymentCombo;
    
    private DefaultTableModel cartTableModel;
    private JTable cartTable;
    private JLabel totalLabel;
    private JLabel discountLabel;
    private JLabel finalLabel;
    
    private List<Customer> customers;
    private List<Product> products;
    private List<OrderDetail> cartItems;
    
    private double totalAmount = 0;
    private double discountAmount = 0;
    private double finalAmount = 0;
    
    private boolean orderCreated = false;

    public CreateOrderDialog(Frame parent) {
        super(parent, "Tạo đơn hàng mới", true);
        
        customerService = new CustomerService();
        productService = new ProductService();
        orderService = new OrderService();
        cartItems = new ArrayList<>();
        
        initComponents();
        loadData();
        
        setSize(1050, 850);
        setLocationRelativeTo(parent);
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(Color.WHITE);
        
        // Panel chính
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(Color.WHITE);
        
        // Panel thông tin đơn hàng
        JPanel infoPanel = createInfoPanel();
        
        // Panel sản phẩm
        JPanel productPanel = createProductPanel();
        
        // Panel giỏ hàng
        JPanel cartPanel = createCartPanel();
        
        // Panel tổng tiền
        JPanel summaryPanel = createSummaryPanel();
        
        // Panel buttons
        JPanel buttonPanel = createButtonPanel();
        
        // Thêm vào main panel
        JPanel topPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        topPanel.setBackground(Color.WHITE);
        topPanel.add(infoPanel);
        topPanel.add(productPanel);
        
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(cartPanel, BorderLayout.CENTER);
        
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.setBackground(Color.WHITE);
        bottomPanel.add(summaryPanel, BorderLayout.CENTER);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }

    private JPanel createInfoPanel() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(233, 30, 99), 2),
                "Thông tin đơn hàng",
                0,
                0,
                new Font("Arial", Font.BOLD, 15),
                new Color(233, 30, 99)
            ),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        // Khách hàng
        JLabel customerLabel = new JLabel("Khách hàng:");
        customerLabel.setFont(new Font("Arial", Font.BOLD, 13));
        customerLabel.setForeground(Color.BLACK);
        panel.add(customerLabel);
        customerCombo = new JComboBox<>();
        customerCombo.setFont(new Font("Arial", Font.PLAIN, 13));
        customerCombo.addItem("-- Khách vãng lai --");
        panel.add(customerCombo);
        
        // Nhân viên
        JLabel staffLabel = new JLabel("Nhân viên:");
        staffLabel.setFont(new Font("Arial", Font.BOLD, 13));
        staffLabel.setForeground(Color.BLACK);
        panel.add(staffLabel);
        staffCombo = new JComboBox<>();
        staffCombo.setFont(new Font("Arial", Font.PLAIN, 13));
        staffCombo.addItem("Nhân viên bán hàng (ID: 1)");
        panel.add(staffCombo);
        
        // Hình thức thanh toán
        JLabel paymentLabel = new JLabel("Thanh toán:");
        paymentLabel.setFont(new Font("Arial", Font.BOLD, 13));
        paymentLabel.setForeground(Color.BLACK);
        panel.add(paymentLabel);
        paymentCombo = new JComboBox<>(new String[]{"Tiền mặt", "Chuyển khoản", "Thẻ"});
        paymentCombo.setFont(new Font("Arial", Font.PLAIN, 13));
        panel.add(paymentCombo);
        
        return panel;
    }

    private JPanel createProductPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(46, 125, 50), 2),
                "Thêm sản phẩm",
                0,
                0,
                new Font("Arial", Font.BOLD, 15),
                new Color(46, 125, 50)
            ),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        JPanel inputPanel = new JPanel(new GridLayout(2, 3, 10, 8));
        inputPanel.setBackground(Color.WHITE);
        
        JLabel productLabel = new JLabel("Sản phẩm:");
        productLabel.setFont(new Font("Arial", Font.BOLD, 13));
        productLabel.setForeground(Color.BLACK);
        inputPanel.add(productLabel);
        
        JLabel quantityLabel = new JLabel("Số lượng:");
        quantityLabel.setFont(new Font("Arial", Font.BOLD, 13));
        quantityLabel.setForeground(Color.BLACK);
        inputPanel.add(quantityLabel);
        
        inputPanel.add(new JLabel("")); // Empty
        
        productCombo = new JComboBox<>();
        productCombo.setFont(new Font("Arial", Font.PLAIN, 13));
        inputPanel.add(productCombo);
        
        quantityField = new JTextField("1");
        quantityField.setFont(new Font("Arial", Font.PLAIN, 13));
        inputPanel.add(quantityField);
        
        JButton addButton = new JButton("Thêm vào giỏ");
        addButton.setFont(new Font("Arial", Font.BOLD, 13));
        addButton.setBackground(new Color(46, 125, 50));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        addButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        addButton.addActionListener(e -> addToCart());
        inputPanel.add(addButton);
        
        panel.add(inputPanel, BorderLayout.CENTER);
        
        return panel;
    }

    private JPanel createCartPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Giỏ hàng"));
        
        String[] columns = {"STT", "Tên sản phẩm", "Đơn giá", "Số lượng", "Thành tiền"};
        cartTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        cartTable = new JTable(cartTableModel);
        JScrollPane scrollPane = new JScrollPane(cartTable);
        scrollPane.setPreferredSize(new Dimension(0, 200));
        
        panel.add(scrollPane, BorderLayout.CENTER);
        
        JPanel cartButtonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton removeButton = new JButton("Xóa sản phẩm");
        removeButton.setBackground(new Color(231, 76, 60));
        removeButton.setForeground(Color.WHITE);
        removeButton.addActionListener(e -> removeFromCart());
        cartButtonPanel.add(removeButton);
        
        JButton clearButton = new JButton("Xóa tất cả");
        clearButton.addActionListener(e -> clearCart());
        cartButtonPanel.add(clearButton);
        
        panel.add(cartButtonPanel, BorderLayout.SOUTH);
        
        return panel;
    }

    private JPanel createSummaryPanel() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(156, 39, 176), 2),
                "Tổng kết",
                0,
                0,
                new Font("Arial", Font.BOLD, 15),
                new Color(156, 39, 176)
            ),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        JLabel totalTextLabel = new JLabel("Tổng tiền:");
        totalTextLabel.setFont(new Font("Arial", Font.BOLD, 14));
        totalTextLabel.setForeground(Color.BLACK);
        panel.add(totalTextLabel);
        totalLabel = new JLabel("0₫");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 14));
        totalLabel.setForeground(new Color(46, 125, 50));
        panel.add(totalLabel);
        
        JLabel discountTextLabel = new JLabel("Giảm giá:");
        discountTextLabel.setFont(new Font("Arial", Font.BOLD, 14));
        discountTextLabel.setForeground(Color.BLACK);
        panel.add(discountTextLabel);
        discountField = new JTextField("0");
        discountField.setFont(new Font("Arial", Font.PLAIN, 13));
        discountField.setForeground(Color.BLACK);
        discountField.addActionListener(e -> calculateTotal());
        JPanel discountPanel = new JPanel(new BorderLayout(5, 0));
        discountPanel.setBackground(Color.WHITE);
        discountPanel.add(discountField, BorderLayout.CENTER);
        JButton applyDiscountBtn = new JButton("Áp dụng");
        applyDiscountBtn.setFont(new Font("Arial", Font.BOLD, 12));
        applyDiscountBtn.setBackground(new Color(156, 39, 176));
        applyDiscountBtn.setForeground(Color.WHITE);
        applyDiscountBtn.setFocusPainted(false);
        applyDiscountBtn.addActionListener(e -> calculateTotal());
        discountPanel.add(applyDiscountBtn, BorderLayout.EAST);
        panel.add(discountPanel);
        
        JLabel finalTextLabel = new JLabel("Thành tiền:");
        finalTextLabel.setFont(new Font("Arial", Font.BOLD, 15));
        finalTextLabel.setForeground(Color.BLACK);
        panel.add(finalTextLabel);
        finalLabel = new JLabel("0₫");
        finalLabel.setFont(new Font("Arial", Font.BOLD, 15));
        finalLabel.setForeground(new Color(233, 30, 99));
        panel.add(finalLabel);
        
        JLabel notesLabel = new JLabel("Ghi chú:");
        notesLabel.setFont(new Font("Arial", Font.BOLD, 14));
        notesLabel.setForeground(Color.BLACK);
        panel.add(notesLabel);
        notesArea = new JTextArea(2, 20);
        notesArea.setFont(new Font("Arial", Font.PLAIN, 13));
        notesArea.setForeground(Color.BLACK);
        notesArea.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(3, 5, 3, 5)
        ));
        JScrollPane notesScroll = new JScrollPane(notesArea);
        panel.add(notesScroll);
        
        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        panel.setBackground(Color.WHITE);
        
        JButton createButton = new JButton("Tạo đơn hàng");
        createButton.setFont(new Font("Arial", Font.BOLD, 14));
        createButton.setBackground(new Color(233, 30, 99));
        createButton.setForeground(Color.WHITE);
        createButton.setFocusPainted(false);
        createButton.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
        createButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        createButton.addActionListener(e -> createOrder());
        panel.add(createButton);
        
        JButton cancelButton = new JButton("Hủy");
        cancelButton.setFont(new Font("Arial", Font.BOLD, 14));
        cancelButton.setBackground(new Color(96, 125, 139));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setFocusPainted(false);
        cancelButton.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
        cancelButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cancelButton.addActionListener(e -> dispose());
        panel.add(cancelButton);
        
        return panel;
    }

    private void loadData() {
        try {
            // Load customers
            customers = customerService.getAllCustomers();
            for (Customer customer : customers) {
                customerCombo.addItem(customer.getFullName() + " - " + customer.getPhone());
            }
            
            // Load products
            products = productService.getAllProducts();
            for (Product product : products) {
                productCombo.addItem(product.getName() + " - " + String.format("%,.0f₫/%s", product.getPrice(), product.getUnit()));
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, 
                "Lỗi tải dữ liệu: " + e.getMessage(),
                "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addToCart() {
        int productIndex = productCombo.getSelectedIndex();
        if (productIndex < 0 || products.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn sản phẩm!");
            return;
        }
        
        try {
            double quantity = Double.parseDouble(quantityField.getText().trim());
            if (quantity <= 0) {
                JOptionPane.showMessageDialog(this, "Số lượng phải lớn hơn 0!");
                return;
            }
            
            Product product = products.get(productIndex);
            
            // Kiểm tra tồn kho
            if (quantity > product.getStockQuantity()) {
                JOptionPane.showMessageDialog(this, 
                    "Không đủ hàng! Tồn kho hiện tại: " + product.getStockQuantity() + " " + product.getUnit(),
                    "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // Tạo order detail
            OrderDetail detail = new OrderDetail();
            detail.setProductId(product.getId());
            detail.setProductName(product.getName());
            detail.setQuantity(quantity);
            detail.setUnitPrice(product.getPrice());
            detail.calculateSubtotal();
            
            cartItems.add(detail);
            
            // Thêm vào table
            cartTableModel.addRow(new Object[]{
                cartItems.size(),
                detail.getProductName(),
                String.format("%,.0f₫", detail.getUnitPrice()),
                detail.getQuantity(),
                String.format("%,.0f₫", detail.getSubtotal())
            });
            
            calculateTotal();
            quantityField.setText("1");
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Số lượng không hợp lệ!");
        }
    }

    private void removeFromCart() {
        int selectedRow = cartTable.getSelectedRow();
        if (selectedRow >= 0) {
            cartItems.remove(selectedRow);
            cartTableModel.removeRow(selectedRow);
            
            // Cập nhật lại STT
            for (int i = 0; i < cartTableModel.getRowCount(); i++) {
                cartTableModel.setValueAt(i + 1, i, 0);
            }
            
            calculateTotal();
        } else {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn sản phẩm cần xóa!");
        }
    }

    private void clearCart() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Bạn có chắc muốn xóa tất cả sản phẩm?",
            "Xác nhận", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            cartItems.clear();
            cartTableModel.setRowCount(0);
            calculateTotal();
        }
    }

    private void calculateTotal() {
        totalAmount = 0;
        for (OrderDetail detail : cartItems) {
            totalAmount += detail.getSubtotal();
        }
        
        try {
            discountAmount = Double.parseDouble(discountField.getText().trim());
            if (discountAmount < 0) {
                discountAmount = 0;
                discountField.setText("0");
            }
            if (discountAmount > totalAmount) {
                JOptionPane.showMessageDialog(this, "Giảm giá không được lớn hơn tổng tiền!");
                discountAmount = 0;
                discountField.setText("0");
            }
        } catch (NumberFormatException e) {
            discountAmount = 0;
            discountField.setText("0");
        }
        
        finalAmount = totalAmount - discountAmount;
        
        totalLabel.setText(String.format("%,.0f₫", totalAmount));
        discountLabel = new JLabel(String.format("%,.0f₫", discountAmount));
        finalLabel.setText(String.format("%,.0f₫", finalAmount));
    }

    private void createOrder() {
        if (cartItems.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Giỏ hàng trống! Vui lòng thêm sản phẩm.");
            return;
        }
        
        try {
            // Tạo order
            Order order = new Order();
            
            // Khách hàng
            int customerIndex = customerCombo.getSelectedIndex() - 1; // Trừ 1 vì có "Khách vãng lai"
            if (customerIndex >= 0) {
                order.setCustomerId(customers.get(customerIndex).getId());
            }
            
            // Nhân viên (giả định ID = 1)
            order.setStaffId(1);
            
            order.setTotalAmount(totalAmount);
            order.setDiscount(discountAmount);
            order.setFinalAmount(finalAmount);
            order.setStatus("Hoàn thành");
            order.setPaymentMethod((String) paymentCombo.getSelectedItem());
            order.setNotes(notesArea.getText().trim());
            
            // Thêm chi tiết
            for (OrderDetail detail : cartItems) {
                order.addDetail(detail);
            }
            
            // Lưu vào database
            int orderId = orderService.createOrder(order);
            
            if (orderId > 0) {
                orderCreated = true;
                JOptionPane.showMessageDialog(this,
                    "Tạo đơn hàng thành công!\nMã đơn hàng: " + orderId,
                    "Thành công", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                    "Không thể tạo đơn hàng!",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Lỗi tạo đơn hàng: " + e.getMessage(),
                "Lỗi", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    public boolean isOrderCreated() {
        return orderCreated;
    }
}
