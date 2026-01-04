package com.wareops.main;

import com.wareops.dao.*;
import com.wareops.util.*;
import com.wareops.entity.*;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

@SuppressWarnings("unused")
public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static WarehouseDAO warehouseDAO = new WarehouseDAO();
    private static SupplierDAO supplierDAO = new SupplierDAO();
    private static CustomerDAO customerDAO = new CustomerDAO();
    private static ProductDAO productDAO = new ProductDAO();
    private static BinDAO binDAO = new BinDAO();
    private static PurchaseReceiptDAO purchaseReceiptDAO = new PurchaseReceiptDAO();
    private static PurchaseItemDAO purchaseItemDAO = new PurchaseItemDAO();
    private static StockLedgerDAO stockLedgerDAO = new StockLedgerDAO();
    private static SalesOrderDAO salesOrderDAO = new SalesOrderDAO();
    private static OrderItemDAO orderItemDAO = new OrderItemDAO();
    private static DispatchDAO dispatchDAO = new DispatchDAO();
    private static ReturnLogDAO returnLogDAO = new ReturnLogDAO();

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("      WAREHOPS LITE SYSTEM v1.0        ");
        System.out.println("========================================");
        System.out.println("Hibernate + MySQL Console Application");
        System.out.println("No API, No Associations - IDs Only");
        System.out.println("========================================");
        
        showMainMenu();
        
        scanner.close();
        HibernateUtil.shutdown();
        System.out.println("System shutdown. Goodbye!");
    }

    private static void showMainMenu() {
        while (true) {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. CRUD Operations");
            System.out.println("2. HQL Reports");
            System.out.println("3. View All Records");
            System.out.println("4. Exit");
            System.out.print("Select option: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    showCRUDMenu();
                    break;
                case 2:
                    showReportMenu();
                    break;
                case 3:
                    showViewMenu();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void showCRUDMenu() {
        while (true) {
            System.out.println("\n===== CRUD OPERATIONS =====");
            System.out.println("1. Register Warehouse");
            System.out.println("2. Register Product");
            System.out.println("3. Register Supplier");
            System.out.println("4. Register Customer");
            System.out.println("5. Create Bin Location");
            System.out.println("6. Create Purchase Receipt");
            System.out.println("7. Create Sales Order");
            System.out.println("8. Dispatch Shipment");
            System.out.println("9. Confirm Delivery");
            System.out.println("10. Process Return");
            System.out.println("11. Deactivate Product");
            System.out.println("12. Back to Main Menu");
            System.out.print("Select option: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    registerWarehouse();
                    break;
                case 2:
                    registerProduct();
                    break;
                case 3:
                    registerSupplier();
                    break;
                case 4:
                    registerCustomer();
                    break;
                case 5:
                    createBin();
                    break;
                case 6:
                    createPurchaseReceipt();
                    break;
                case 7:
                    createSalesOrder();
                    break;
                case 8:
                    dispatchShipment();
                    break;
                case 9:
                    confirmDelivery();
                    break;
                case 10:
                    processReturn();
                    break;
                case 11:
                    deactivateProduct();
                    break;
                case 12:
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void showReportMenu() {
        while (true) {
            System.out.println("\n===== HQL REPORTS =====");
            System.out.println("1. Monthly Sales Revenue by Warehouse");
            System.out.println("2. Top Selling Products by Quantity");
            System.out.println("3. Low Stock Alert");
            System.out.println("4. Supplier Spend (Monthly)");
            System.out.println("5. Inbound vs Outbound Movement");
            System.out.println("6. Late Deliveries");
            System.out.println("7. Return Rate by Product");
            System.out.println("8. Customer Revenue Ranking");
            System.out.println("9. Revenue with Customer Names");
            System.out.println("10. Paged Order Listing");
            System.out.println("11. Bulk Close Old Returns");
            System.out.println("12. Bulk Delete Old Cancelled Orders");
            System.out.println("13. Back to Main Menu");
            System.out.print("Select report: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    monthlySalesRevenueByWarehouse();
                    break;
                case 2:
                    topSellingProductsByQuantity();
                    break;
                case 3:
                    lowStockAlert();
                    break;
                case 4:
                    supplierSpendMonthly();
                    break;
                case 5:
                    inboundOutboundMovement();
                    break;
                case 6:
                    lateDeliveries();
                    break;
                case 7:
                    returnRateByProduct();
                    break;
                case 8:
                    customerRevenueRanking();
                    break;
                case 9:
                    revenueWithCustomerNames();
                    break;
                case 10:
                    pagedOrderListing();
                    break;
                case 11:
                    bulkCloseOldReturns();
                    break;
                case 12:
                    bulkDeleteOldCancelledOrders();
                    break;
                case 13:
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void showViewMenu() {
        while (true) {
            System.out.println("\n===== VIEW ALL RECORDS =====");
            System.out.println("1. View All Warehouses");
            System.out.println("2. View All Products");
            System.out.println("3. View All Suppliers");
            System.out.println("4. View All Customers");
            System.out.println("5. View All Bins");
            System.out.println("6. View All Purchase Receipts");
            System.out.println("7. View All Sales Orders");
            System.out.println("8. View All Dispatches");
            System.out.println("9. View All Returns");
            System.out.println("10. Back to Main Menu");
            System.out.print("Select option: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    viewAllWarehouses();
                    break;
                case 2:
                    viewAllProducts();
                    break;
                case 3:
                    viewAllSuppliers();
                    break;
                case 4:
                    viewAllCustomers();
                    break;
                case 5:
                    viewAllBins();
                    break;
                case 6:
                    viewAllPurchaseReceipts();
                    break;
                case 7:
                    viewAllSalesOrders();
                    break;
                case 8:
                    viewAllDispatches();
                    break;
                case 9:
                    viewAllReturns();
                    break;
                case 10:
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    // UC-CRUD-01: Register Warehouse
    private static void registerWarehouse() {
        System.out.println("\n--- Register New Warehouse ---");
        
        System.out.print("Warehouse ID: ");
        int warehouseId = getIntInput();
        
        // Check if ID already exists
        if (warehouseDAO.getById(warehouseId) != null) {
            System.out.println("Error: Warehouse ID already exists!");
            return;
        }
        
        scanner.nextLine(); // Clear buffer
        System.out.print("Name: ");
        String name = scanner.nextLine();
        
        System.out.print("City: ");
        String city = scanner.nextLine();
        
        System.out.print("Status (ACTIVE/INACTIVE): ");
        String status = scanner.nextLine().toUpperCase();
        
        if (!status.equals("ACTIVE") && !status.equals("INACTIVE")) {
            System.out.println("Error: Status must be ACTIVE or INACTIVE");
            return;
        }
        
        Warehouse warehouse = new Warehouse();
        warehouse.setWarehouseId(warehouseId);
        warehouse.setName(name);
        warehouse.setCity(city);
        warehouse.setStatus(status);
        
        warehouseDAO.save(warehouse);
        System.out.println("Warehouse registered successfully!");
    }

    // UC-CRUD-02: Register Product
    private static void registerProduct() {
        System.out.println("\n--- Register New Product ---");
        
        System.out.print("Product ID: ");
        int productId = getIntInput();
        
        // Check if ID already exists
        if (productDAO.getById(productId) != null) {
            System.out.println("Error: Product ID already exists!");
            return;
        }
        
        scanner.nextLine(); // Clear buffer
        System.out.print("SKU: ");
        String sku = scanner.nextLine();
        
        System.out.print("Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Category: ");
        String category = scanner.nextLine();
        
        System.out.print("Unit Price: ");
        double unitPrice = getDoubleInput();
        
        System.out.print("Reorder Level: ");
        int reorderLevel = getIntInput();
        
        scanner.nextLine(); // Clear buffer
        System.out.print("Status (ACTIVE/INACTIVE): ");
        String status = scanner.nextLine().toUpperCase();
        
        Product product = new Product();
        product.setProductId(productId);
        product.setSku(sku);
        product.setName(name);
        product.setCategory(category);
        product.setUnitPrice(unitPrice);
        product.setReorderLevel(reorderLevel);
        product.setStatus(status);
        
        productDAO.save(product);
        System.out.println("Product registered successfully!");
    }

    // UC-CRUD-03: Register Supplier
    private static void registerSupplier() {
        System.out.println("\n--- Register New Supplier ---");
        
        System.out.print("Supplier ID: ");
        int supplierId = getIntInput();
        
        scanner.nextLine(); // Clear buffer
        System.out.print("Name: ");
        String name = scanner.nextLine();
        
        System.out.print("GST Number: ");
        String gstNumber = scanner.nextLine();
        
        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        
        System.out.print("City: ");
        String city = scanner.nextLine();
        
        System.out.print("Status (ACTIVE/INACTIVE): ");
        String status = scanner.nextLine().toUpperCase();
        
        Supplier supplier = new Supplier();
        supplier.setSupplierId(supplierId);
        supplier.setName(name);
        supplier.setGstNumber(gstNumber);
        supplier.setPhone(phone);
        supplier.setCity(city);
        supplier.setStatus(status);
        
        supplierDAO.save(supplier);
        System.out.println("Supplier registered successfully!");
    }

    // UC-CRUD-04: Register Customer
    private static void registerCustomer() {
        System.out.println("\n--- Register New Customer ---");
        
        System.out.print("Customer ID: ");
        int customerId = getIntInput();
        
        scanner.nextLine(); // Clear buffer
        System.out.print("Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        
        System.out.print("City: ");
        String city = scanner.nextLine();
        
        System.out.print("Customer Type (RETAIL/WHOLESALE): ");
        String customerType = scanner.nextLine().toUpperCase();
        
        Customer customer = new Customer();
        customer.setCustomerId(customerId);
        customer.setName(name);
        customer.setPhone(phone);
        customer.setCity(city);
        customer.setCustomerType(customerType);
        
        customerDAO.save(customer);
        System.out.println("Customer registered successfully!");
    }

    // UC-CRUD-05: Create Bin Location
    private static void createBin() {
        System.out.println("\n--- Create Bin Location ---");
        
        System.out.print("Bin ID: ");
        int binId = getIntInput();
        
        System.out.print("Warehouse ID: ");
        int warehouseId = getIntInput();
        
        // Check if warehouse exists
        if (warehouseDAO.getById(warehouseId) == null) {
            System.out.println("Error: Warehouse ID does not exist!");
            return;
        }
        
        scanner.nextLine(); // Clear buffer
        System.out.print("Code: ");
        String code = scanner.nextLine();
        
        System.out.print("Zone: ");
        String zone = scanner.nextLine();
        
        System.out.print("Capacity: ");
        int capacity = getIntInput();
        
        scanner.nextLine(); // Clear buffer
        System.out.print("Status (AVAILABLE/OCCUPIED): ");
        String status = scanner.nextLine().toUpperCase();
        
        Bin bin = new Bin();
        bin.setBinId(binId);
        bin.setWarehouseId(warehouseId);
        bin.setCode(code);
        bin.setZone(zone);
        bin.setCapacity(capacity);
        bin.setStatus(status);
        
        binDAO.save(bin);
        System.out.println("Bin created successfully!");
    }

    // UC-CRUD-06: Create Purchase Receipt
    private static void createPurchaseReceipt() {
        System.out.println("\n--- Create Purchase Receipt ---");
        
        System.out.print("Receipt ID: ");
        int receiptId = getIntInput();
        
        System.out.print("Warehouse ID: ");
        int warehouseId = getIntInput();
        
        System.out.print("Supplier ID: ");
        int supplierId = getIntInput();
        
        // Validate warehouse and supplier
        if (warehouseDAO.getById(warehouseId) == null) {
            System.out.println("Error: Warehouse ID does not exist!");
            return;
        }
        if (supplierDAO.getById(supplierId) == null) {
            System.out.println("Error: Supplier ID does not exist!");
            return;
        }
        
        scanner.nextLine(); // Clear buffer
        System.out.print("Invoice Number: ");
        String invoiceNo = scanner.nextLine();
        
        // Create receipt header
        PurchaseReceipt receipt = new PurchaseReceipt();
        receipt.setReceiptId(receiptId);
        receipt.setWarehouseId(warehouseId);
        receipt.setSupplierId(supplierId);
        receipt.setReceiptDate(new Date());
        receipt.setInvoiceNo(invoiceNo);
        
        // Add items
        System.out.print("Number of items: ");
        int itemCount = getIntInput();
        
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            
            // Save receipt
            session.save(receipt);
            
            double totalAmount = 0;
            
            for (int i = 1; i <= itemCount; i++) {
                System.out.println("\nItem #" + i);
                
                System.out.print("Product ID: ");
                int productId = getIntInput();
                
                // Validate product
                Product product = productDAO.getById(productId);
                if (product == null) {
                    System.out.println("Error: Product ID does not exist!");
                    transaction.rollback();
                    return;
                }
                
                System.out.print("Quantity: ");
                int qty = getIntInput();
                
                System.out.print("Unit Cost: ");
                double unitCost = getDoubleInput();
                
                // Create purchase item
                PurchaseItem item = new PurchaseItem();
                item.setPurchaseItemId(receiptId * 1000 + i);
                item.setReceiptId(receiptId);
                item.setProductId(productId);
                item.setQty(qty);
                item.setUnitCost(unitCost);
                
                session.save(item);
                
                // Create stock ledger entry for IN movement
                StockLedger ledger = new StockLedger();
                ledger.setLedgerId((int) (System.currentTimeMillis() % 1000000) + i);
                ledger.setWarehouseId(warehouseId);
                ledger.setProductId(productId);
                ledger.setMovementDate(new Date());
                ledger.setMovementType("IN");
                ledger.setQty(qty);
                ledger.setRefType("RECEIPT");
                ledger.setRefId(receiptId);
                
                session.save(ledger);
                
                totalAmount += qty * unitCost;
            }
            
            // Update total amount
            receipt.setTotalAmount(totalAmount);
            session.update(receipt);
            
            transaction.commit();
            System.out.println("Purchase receipt created successfully! Total: $" + totalAmount);
            
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.out.println("Error creating purchase receipt: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // UC-CRUD-07: Create Sales Order
    private static void createSalesOrder() {
        System.out.println("\n--- Create Sales Order ---");
        
        System.out.print("Order ID: ");
        int orderId = getIntInput();
        
        System.out.print("Warehouse ID: ");
        int warehouseId = getIntInput();
        
        System.out.print("Customer ID: ");
        int customerId = getIntInput();
        
        // Validate warehouse and customer
        if (warehouseDAO.getById(warehouseId) == null) {
            System.out.println("Error: Warehouse ID does not exist!");
            return;
        }
        if (customerDAO.getById(customerId) == null) {
            System.out.println("Error: Customer ID does not exist!");
            return;
        }
        
        scanner.nextLine(); // Clear buffer
        System.out.print("Promised Date (yyyy-MM-dd): ");
        String promisedDateStr = scanner.nextLine();
        
        SalesOrder order = new SalesOrder();
        order.setOrderId(orderId);
        order.setWarehouseId(warehouseId);
        order.setCustomerId(customerId);
        order.setOrderDate(new Date());
        order.setStatus("NEW");
        
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            order.setPromisedDate(sdf.parse(promisedDateStr));
        } catch (Exception e) {
            System.out.println("Invalid date format. Using current date.");
            order.setPromisedDate(new Date());
        }
        
        // Add items
        System.out.print("Number of items: ");
        int itemCount = getIntInput();
        
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            
            // Save order
            session.save(order);
            
            for (int i = 1; i <= itemCount; i++) {
                System.out.println("\nItem #" + i);
                
                System.out.print("Product ID: ");
                int productId = getIntInput();
                
                // Validate product
                Product product = productDAO.getById(productId);
                if (product == null) {
                    System.out.println("Error: Product ID does not exist!");
                    transaction.rollback();
                    return;
                }
                
                System.out.print("Quantity: ");
                int qty = getIntInput();
                
                System.out.print("Selling Price: ");
                double sellingPrice = getDoubleInput();
                
                // Create order item
                OrderItem item = new OrderItem();
                item.setOrderItemId(orderId * 1000 + i);
                item.setOrderId(orderId);
                item.setProductId(productId);
                item.setQty(qty);
                item.setSellingPrice(sellingPrice);
                
                session.save(item);
            }
            
            transaction.commit();
            System.out.println("Sales order created successfully!");
            
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.out.println("Error creating sales order: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // UC-CRUD-08: Dispatch Shipment
    private static void dispatchShipment() {
        System.out.println("\n--- Dispatch Shipment ---");
        
        System.out.print("Dispatch ID: ");
        int dispatchId = getIntInput();
        
        System.out.print("Warehouse ID: ");
        int warehouseId = getIntInput();
        
        System.out.print("Order ID: ");
        int orderId = getIntInput();
        
        // Get order
        SalesOrder order = salesOrderDAO.getById(orderId);
        if (order == null) {
            System.out.println("Error: Order ID does not exist!");
            return;
        }
        
        // Check if order is NEW or PACKED
        if (!order.getStatus().equals("NEW") && !order.getStatus().equals("PACKED")) {
            System.out.println("Error: Order status must be NEW or PACKED!");
            return;
        }
        
        scanner.nextLine(); // Clear buffer
        System.out.print("Courier: ");
        String courier = scanner.nextLine();
        
        System.out.print("Tracking Number: ");
        String trackingNo = scanner.nextLine();
        
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            
            // Create dispatch
            Dispatch dispatch = new Dispatch();
            dispatch.setDispatchId(dispatchId);
            dispatch.setWarehouseId(warehouseId);
            dispatch.setOrderId(orderId);
            dispatch.setDispatchDate(new Date());
            dispatch.setCourier(courier);
            dispatch.setTrackingNo(trackingNo);
            dispatch.setStatus("IN_TRANSIT");
            
            session.save(dispatch);
            
            // Update order status
            order.setStatus("DISPATCHED");
            session.update(order);
            
            // Get order items and create stock ledger OUT entries
            List<OrderItem> orderItems = orderItemDAO.getItemsByOrder(orderId);
            for (OrderItem item : orderItems) {
                StockLedger ledger = new StockLedger();
                ledger.setLedgerId((int) (System.currentTimeMillis() % 1000000) + item.getOrderItemId());
                ledger.setWarehouseId(warehouseId);
                ledger.setProductId(item.getProductId());
                ledger.setMovementDate(new Date());
                ledger.setMovementType("OUT");
                ledger.setQty(item.getQty());
                ledger.setRefType("ORDER");
                ledger.setRefId(orderId);
                
                session.save(ledger);
            }
            
            transaction.commit();
            System.out.println("Dispatch created and stock reduced successfully!");
            
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.out.println("Error creating dispatch: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // UC-CRUD-09: Confirm Delivery
    private static void confirmDelivery() {
        System.out.println("\n--- Confirm Delivery ---");
        
        System.out.print("Dispatch ID: ");
        int dispatchId = getIntInput();
        
        Dispatch dispatch = dispatchDAO.getById(dispatchId);
        if (dispatch == null) {
            System.out.println("Error: Dispatch ID does not exist!");
            return;
        }
        
        if (!dispatch.getStatus().equals("IN_TRANSIT")) {
            System.out.println("Error: Dispatch is not in transit!");
            return;
        }
        
        dispatch.setDeliveredDate(new Date());
        dispatch.setStatus("DELIVERED");
        
        dispatchDAO.update(dispatch);
        System.out.println("Delivery confirmed successfully!");
    }

    // UC-CRUD-10: Process Return
    private static void processReturn() {
        System.out.println("\n--- Process Return ---");
        
        System.out.print("Return ID: ");
        int returnId = getIntInput();
        
        System.out.print("Warehouse ID: ");
        int warehouseId = getIntInput();
        
        System.out.print("Order ID: ");
        int orderId = getIntInput();
        
        System.out.print("Product ID: ");
        int productId = getIntInput();
        
        // Validate order and product
        if (salesOrderDAO.getById(orderId) == null) {
            System.out.println("Error: Order ID does not exist!");
            return;
        }
        if (productDAO.getById(productId) == null) {
            System.out.println("Error: Product ID does not exist!");
            return;
        }
        
        System.out.print("Quantity: ");
        int qty = getIntInput();
        
        scanner.nextLine(); // Clear buffer
        System.out.print("Reason: ");
        String reason = scanner.nextLine();
        
        System.out.print("Refund Amount: ");
        double refundAmount = getDoubleInput();
        
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            
            // Create return log
            ReturnLog returnLog = new ReturnLog();
            returnLog.setReturnId(returnId);
            returnLog.setWarehouseId(warehouseId);
            returnLog.setOrderId(orderId);
            returnLog.setProductId(productId);
            returnLog.setReturnDate(new Date());
            returnLog.setQty(qty);
            returnLog.setReason(reason);
            returnLog.setRefundAmount(refundAmount);
            returnLog.setStatus("OPEN");
            
            session.save(returnLog);
            
            // Add stock ledger IN entry for return
            StockLedger ledger = new StockLedger();
            ledger.setLedgerId((int) (System.currentTimeMillis() % 1000000) + returnId);
            ledger.setWarehouseId(warehouseId);
            ledger.setProductId(productId);
            ledger.setMovementDate(new Date());
            ledger.setMovementType("IN");
            ledger.setQty(qty);
            ledger.setRefType("RETURN");
            ledger.setRefId(returnId);
            
            session.save(ledger);
            
            transaction.commit();
            System.out.println("Return processed successfully!");
            
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.out.println("Error processing return: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // UC-CRUD-11: Deactivate Product
    private static void deactivateProduct() {
        System.out.println("\n--- Deactivate Product ---");
        
        System.out.print("Product ID: ");
        int productId = getIntInput();
        
        Product product = productDAO.getById(productId);
        if (product == null) {
            System.out.println("Error: Product ID does not exist!");
            return;
        }
        
        product.setStatus("INACTIVE");
        productDAO.update(product);
        System.out.println("Product deactivated successfully!");
    }

    // RPT-01: Monthly Sales Revenue by Warehouse
    private static void monthlySalesRevenueByWarehouse() {
        System.out.println("\n--- Monthly Sales Revenue by Warehouse ---");
        
        System.out.print("Month (1-12): ");
        int month = getIntInput();
        
        System.out.print("Year: ");
        int year = getIntInput();
        
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        try {
            String hql = "select o.warehouseId, sum(i.qty * i.sellingPrice) " +
                        "from SalesOrder o, OrderItem i " +
                        "where o.orderId = i.orderId " +
                        "and month(o.orderDate)=:m and year(o.orderDate)=:y " +
                        "and o.status <> 'CANCELLED' " +
                        "group by o.warehouseId " +
                        "order by sum(i.qty * i.sellingPrice) desc";
            
            Query<Object[]> query = session.createQuery(hql, Object[].class);
            query.setParameter("m", month);
            query.setParameter("y", year);
            
            List<Object[]> results = query.list();
            
            System.out.println("\nWarehouse ID | Revenue");
            System.out.println("-------------|---------");
            for (Object[] row : results) {
                System.out.printf("%-12d | $%.2f%n", row[0], row[1]);
            }
            
            if (results.isEmpty()) {
                System.out.println("No data found for the specified period.");
            }
            
            System.out.println("\nInterpretation: Shows revenue generated by each warehouse.");
            System.out.println("Helps identify high-performing warehouses.");
            
        } catch (Exception e) {
            System.out.println("Error generating report: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // RPT-02: Top Selling Products by Quantity
    private static void topSellingProductsByQuantity() {
        System.out.println("\n--- Top Selling Products by Quantity ---");
        
        System.out.print("Month (1-12): ");
        int month = getIntInput();
        
        System.out.print("Year: ");
        int year = getIntInput();
        
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        try {
            String hql = "select i.productId, sum(i.qty) " +
                        "from SalesOrder o, OrderItem i " +
                        "where o.orderId = i.orderId " +
                        "and month(o.orderDate)=:m and year(o.orderDate)=:y " +
                        "and o.status <> 'CANCELLED' " +
                        "group by i.productId " +
                        "order by sum(i.qty) desc";
            
            Query<Object[]> query = session.createQuery(hql, Object[].class);
            query.setParameter("m", month);
            query.setParameter("y", year);
            
            List<Object[]> results = query.list();
            
            System.out.println("\nProduct ID | Total Quantity Sold");
            System.out.println("-----------|-------------------");
            for (Object[] row : results) {
                System.out.printf("%-10d | %d%n", row[0], row[1]);
            }
            
            if (results.isEmpty()) {
                System.out.println("No data found for the specified period.");
            }
            
            System.out.println("\nInterpretation: Identifies best-selling products for replenishment planning.");
            
        } catch (Exception e) {
            System.out.println("Error generating report: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // RPT-03: Low Stock Alert
    private static void lowStockAlert() {
        System.out.println("\n--- Low Stock Alert ---");
        
        System.out.print("Warehouse ID: ");
        int warehouseId = getIntInput();
        
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        try {
            String hql = "select p.productId, " +
                        "sum(case when l.movementType='IN' then l.qty else -l.qty end) as currentStock, " +
                        "p.reorderLevel " +
                        "from Product p, StockLedger l " +
                        "where p.productId = l.productId " +
                        "and l.warehouseId = :warehouseId " +
                        "group by p.productId, p.reorderLevel " +
                        "having sum(case when l.movementType='IN' then l.qty else -l.qty end) < p.reorderLevel " +
                        "order by p.productId asc";
            
            Query<Object[]> query = session.createQuery(hql, Object[].class);
            query.setParameter("warehouseId", warehouseId);
            
            List<Object[]> results = query.list();
            
            System.out.println("\nProduct ID | Current Stock | Reorder Level");
            System.out.println("-----------|---------------|--------------");
            for (Object[] row : results) {
                System.out.printf("%-10d | %-13d | %d%n", row[0], row[1], row[2]);
            }
            
            if (results.isEmpty()) {
                System.out.println("No low stock alerts. All products are above reorder level.");
            }
            
            System.out.println("\nInterpretation: Identifies products that need restocking.");
            System.out.println("Critical for preventing stock-outs.");
            
        } catch (Exception e) {
            System.out.println("Error generating report: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // RPT-04: Supplier Spend Monthly
    private static void supplierSpendMonthly() {
        System.out.println("\n--- Supplier Spend (Monthly Procurement) ---");
        
        System.out.print("Month (1-12): ");
        int month = getIntInput();
        
        System.out.print("Year: ");
        int year = getIntInput();
        
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        try {
            String hql = "select r.supplierId, sum(pi.qty * pi.unitCost) " +
                        "from PurchaseReceipt r, PurchaseItem pi " +
                        "where r.receiptId = pi.receiptId " +
                        "and month(r.receiptDate)=:m and year(r.receiptDate)=:y " +
                        "group by r.supplierId " +
                        "order by sum(pi.qty * pi.unitCost) desc";
            
            Query<Object[]> query = session.createQuery(hql, Object[].class);
            query.setParameter("m", month);
            query.setParameter("y", year);
            
            List<Object[]> results = query.list();
            
            System.out.println("\nSupplier ID | Total Spend");
            System.out.println("------------|------------");
            for (Object[] row : results) {
                System.out.printf("%-11d | $%.2f%n", row[0], row[1]);
            }
            
            if (results.isEmpty()) {
                System.out.println("No procurement data found for the specified period.");
            }
            
            System.out.println("\nInterpretation: Tracks procurement spending by supplier.");
            System.out.println("Helps in supplier relationship management.");
            
        } catch (Exception e) {
            System.out.println("Error generating report: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // RPT-05: Inbound vs Outbound Movement
    private static void inboundOutboundMovement() {
        System.out.println("\n--- Inbound vs Outbound Movement ---");
        
        System.out.print("Warehouse ID: ");
        int warehouseId = getIntInput();
        
        scanner.nextLine(); // Clear buffer
        System.out.print("From Date (yyyy-MM-dd): ");
        String fromStr = scanner.nextLine();
        
        System.out.print("To Date (yyyy-MM-dd): ");
        String toStr = scanner.nextLine();
        
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date fromDate = sdf.parse(fromStr);
            Date toDate = sdf.parse(toStr);
            
            String hql = "select l.movementDate, " +
                        "sum(case when l.movementType='IN' then l.qty else 0 end), " +
                        "sum(case when l.movementType='OUT' then l.qty else 0 end) " +
                        "from StockLedger l " +
                        "where l.warehouseId = :warehouseId " +
                        "and l.movementDate between :from and :to " +
                        "group by l.movementDate " +
                        "order by l.movementDate asc";
            
            Query<Object[]> query = session.createQuery(hql, Object[].class);
            query.setParameter("warehouseId", warehouseId);
            query.setParameter("from", fromDate);
            query.setParameter("to", toDate);
            
            List<Object[]> results = query.list();
            
            System.out.println("\nDate | In Qty | Out Qty");
            System.out.println("-----|--------|--------");
            for (Object[] row : results) {
                Date date = (Date) row[0];
                System.out.printf("%s | %-7d | %d%n", sdf.format(date), row[1], row[2]);
            }
            
            if (results.isEmpty()) {
                System.out.println("No movement data found for the specified period.");
            }
            
            System.out.println("\nInterpretation: Daily stock movement analysis.");
            System.out.println("Helps in capacity planning and identifying busy periods.");
            
        } catch (Exception e) {
            System.out.println("Error generating report: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // RPT-06: Late Deliveries
    private static void lateDeliveries() {
        System.out.println("\n--- Late Deliveries (SLA Breach) ---");
        
        System.out.print("Warehouse ID: ");
        int warehouseId = getIntInput();
        
        scanner.nextLine(); // Clear buffer
        System.out.print("From Date (yyyy-MM-dd): ");
        String fromStr = scanner.nextLine();
        
        System.out.print("To Date (yyyy-MM-dd): ");
        String toStr = scanner.nextLine();
        
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date fromDate = sdf.parse(fromStr);
            Date toDate = sdf.parse(toStr);
            
            String hql = "select d.dispatchId, d.orderId, o.promisedDate, d.deliveredDate, d.courier " +
                        "from Dispatch d, SalesOrder o " +
                        "where d.orderId = o.orderId " +
                        "and d.warehouseId = :warehouseId " +
                        "and d.deliveredDate is not null " +
                        "and d.deliveredDate > o.promisedDate " +
                        "and d.dispatchDate between :from and :to " +
                        "order by d.deliveredDate desc";
            
            Query<Object[]> query = session.createQuery(hql, Object[].class);
            query.setParameter("warehouseId", warehouseId);
            query.setParameter("from", fromDate);
            query.setParameter("to", toDate);
            
            List<Object[]> results = query.list();
            
            System.out.println("\nDispatch ID | Order ID | Promised Date | Delivered Date | Courier");
            System.out.println("------------|----------|---------------|----------------|--------");
            for (Object[] row : results) {
                System.out.printf("%-11d | %-8d | %-13s | %-14s | %s%n",
                    row[0], row[1], sdf.format((Date) row[2]), 
                    sdf.format((Date) row[3]), row[4]);
            }
            
            if (results.isEmpty()) {
                System.out.println("No late deliveries found for the specified period.");
            }
            
            System.out.println("\nInterpretation: Identifies deliveries that missed SLA.");
            System.out.println("Critical for service quality improvement.");
            
        } catch (Exception e) {
            System.out.println("Error generating report: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // RPT-07: Return Rate by Product
    private static void returnRateByProduct() {
        System.out.println("\n--- Return Rate by Product ---");
        
        System.out.print("Warehouse ID: ");
        int warehouseId = getIntInput();
        
        scanner.nextLine(); // Clear buffer
        System.out.print("From Date (yyyy-MM-dd): ");
        String fromStr = scanner.nextLine();
        
        System.out.print("To Date (yyyy-MM-dd): ");
        String toStr = scanner.nextLine();
        
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date fromDate = sdf.parse(fromStr);
            Date toDate = sdf.parse(toStr);
            
            String hql = "select r.productId, sum(r.qty) " +
                        "from ReturnLog r " +
                        "where r.warehouseId = :warehouseId " +
                        "and r.returnDate between :from and :to " +
                        "group by r.productId " +
                        "order by sum(r.qty) desc";
            
            Query<Object[]> query = session.createQuery(hql, Object[].class);
            query.setParameter("warehouseId", warehouseId);
            query.setParameter("from", fromDate);
            query.setParameter("to", toDate);
            
            List<Object[]> results = query.list();
            
            System.out.println("\nProduct ID | Return Quantity");
            System.out.println("-----------|----------------");
            for (Object[] row : results) {
                System.out.printf("%-10d | %d%n", row[0], row[1]);
            }
            
            if (results.isEmpty()) {
                System.out.println("No return data found for the specified period.");
            }
            
            System.out.println("\nInterpretation: Identifies products with high return rates.");
            System.out.println("Helps in quality control and supplier evaluation.");
            
        } catch (Exception e) {
            System.out.println("Error generating report: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // RPT-08: Customer Revenue Ranking
    private static void customerRevenueRanking() {
        System.out.println("\n--- Customer Revenue Ranking ---");
        
        System.out.print("Month (1-12): ");
        int month = getIntInput();
        
        System.out.print("Year: ");
        int year = getIntInput();
        
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        try {
            String hql = "select o.customerId, sum(i.qty * i.sellingPrice) " +
                        "from SalesOrder o, OrderItem i " +
                        "where o.orderId = i.orderId " +
                        "and month(o.orderDate)=:m and year(o.orderDate)=:y " +
                        "and o.status <> 'CANCELLED' " +
                        "group by o.customerId " +
                        "order by sum(i.qty * i.sellingPrice) desc";
            
            Query<Object[]> query = session.createQuery(hql, Object[].class);
            query.setParameter("m", month);
            query.setParameter("y", year);
            
            List<Object[]> results = query.list();
            
            System.out.println("\nCustomer ID | Revenue");
            System.out.println("------------|--------");
            for (Object[] row : results) {
                System.out.printf("%-11d | $%.2f%n", row[0], row[1]);
            }
            
            if (results.isEmpty()) {
                System.out.println("No sales data found for the specified period.");
            }
            
            System.out.println("\nInterpretation: Ranks customers by revenue generated.");
            System.out.println("Important for customer relationship management.");
            
        } catch (Exception e) {
            System.out.println("Error generating report: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // RPT-09: Revenue with Customer Names
    private static void revenueWithCustomerNames() {
        System.out.println("\n--- Revenue with Customer Names ---");
        
        System.out.print("Month (1-12): ");
        int month = getIntInput();
        
        System.out.print("Year: ");
        int year = getIntInput();
        
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        try {
            String hql = "select c.name, sum(i.qty * i.sellingPrice) " +
                        "from Customer c, SalesOrder o, OrderItem i " +
                        "where c.customerId = o.customerId and o.orderId = i.orderId " +
                        "and month(o.orderDate)=:m and year(o.orderDate)=:y " +
                        "and o.status <> 'CANCELLED' " +
                        "group by c.name " +
                        "order by sum(i.qty * i.sellingPrice) desc";
            
            Query<Object[]> query = session.createQuery(hql, Object[].class);
            query.setParameter("m", month);
            query.setParameter("y", year);
            
            List<Object[]> results = query.list();
            
            System.out.println("\nCustomer Name | Revenue");
            System.out.println("--------------|--------");
            for (Object[] row : results) {
                System.out.printf("%-13s | $%.2f%n", row[0], row[1]);
            }
            
            if (results.isEmpty()) {
                System.out.println("No sales data found for the specified period.");
            }
            
            System.out.println("\nInterpretation: Presentation-ready report with customer names.");
            System.out.println("Suitable for executive dashboards.");
            
        } catch (Exception e) {
            System.out.println("Error generating report: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // RPT-10: Paged Order Listing
    private static void pagedOrderListing() {
        System.out.println("\n--- Paged Order Listing ---");
        
        System.out.print("Warehouse ID: ");
        int warehouseId = getIntInput();
        
        System.out.print("Page Number: ");
        int pageNo = getIntInput();
        
        System.out.print("Page Size: ");
        int pageSize = getIntInput();
        
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        try {
            String hql = "from SalesOrder o where o.warehouseId = :warehouseId order by o.orderDate desc";
            
            Query<SalesOrder> query = session.createQuery(hql, SalesOrder.class);
            query.setParameter("warehouseId", warehouseId);
            query.setFirstResult((pageNo - 1) * pageSize);
            query.setMaxResults(pageSize);
            
            List<SalesOrder> orders = query.list();
            
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            
            System.out.println("\nOrder ID | Customer ID | Order Date | Status");
            System.out.println("---------|-------------|------------|--------");
            for (SalesOrder order : orders) {
                System.out.printf("%-8d | %-11d | %-10s | %s%n",
                    order.getOrderId(), order.getCustomerId(),
                    sdf.format(order.getOrderDate()), order.getStatus());
            }
            
            if (orders.isEmpty()) {
                System.out.println("No orders found for the specified warehouse.");
            }
            
            System.out.println("\nInterpretation: Operations view for order management.");
            System.out.println("Enables efficient order processing.");
            
        } catch (Exception e) {
            System.out.println("Error generating report: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // RPT-11: Bulk Close Old Returns
    private static void bulkCloseOldReturns() {
        System.out.println("\n--- Bulk Close Old Returns ---");
        
        scanner.nextLine(); // Clear buffer
        System.out.print("Cutoff Date (yyyy-MM-dd): ");
        String cutoffStr = scanner.nextLine();
        
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date cutoffDate = sdf.parse(cutoffStr);
            
            transaction = session.beginTransaction();
            
            String hql = "update ReturnLog r set r.status = 'CLOSED' " +
                        "where r.status = 'OPEN' and r.returnDate < :cutoffDate";
            
            Query<?> query = session.createQuery(hql);
            query.setParameter("cutoffDate", cutoffDate);
            
            int updatedCount = query.executeUpdate();
            transaction.commit();
            
            System.out.println("Updated " + updatedCount + " return records.");
            System.out.println("\nInterpretation: Operational cleanup of old open returns.");
            System.out.println("Maintains data hygiene and system performance.");
            
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // RPT-12: Bulk Delete Old Cancelled Orders
    private static void bulkDeleteOldCancelledOrders() {
        System.out.println("\n--- Bulk Delete Old Cancelled Orders ---");
        System.out.println("WARNING: This operation cannot be undone!");
        
        scanner.nextLine(); // Clear buffer
        System.out.print("Continue? (yes/no): ");
        String confirm = scanner.nextLine();
        
        if (!confirm.equalsIgnoreCase("yes")) {
            System.out.println("Operation cancelled.");
            return;
        }
        
        System.out.print("Cutoff Date (yyyy-MM-dd): ");
        String cutoffStr = scanner.nextLine();
        
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date cutoffDate = sdf.parse(cutoffStr);
            
            transaction = session.beginTransaction();
            
            String hql = "delete from SalesOrder o " +
                        "where o.status = 'CANCELLED' and o.orderDate < :cutoffDate";
            
            Query<?> query = session.createQuery(hql);
            query.setParameter("cutoffDate", cutoffDate);
            
            int deletedCount = query.executeUpdate();
            transaction.commit();
            
            System.out.println("Deleted " + deletedCount + " cancelled orders.");
            System.out.println("\nInterpretation: Data cleanup for cancelled orders.");
            System.out.println("Improves database performance and reduces storage.");
            
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // View All Methods
    private static void viewAllWarehouses() {
        System.out.println("\n--- All Warehouses ---");
        List<Warehouse> warehouses = warehouseDAO.getAll();
        if (warehouses.isEmpty()) {
            System.out.println("No warehouses found.");
        } else {
            System.out.println("ID | Name | City | Status");
            System.out.println("---|------|------|-------");
            for (Warehouse w : warehouses) {
                System.out.printf("%-2d | %-15s | %-10s | %s%n", 
                    w.getWarehouseId(), w.getName(), w.getCity(), w.getStatus());
            }
        }
    }
    
    private static void viewAllProducts() {
        System.out.println("\n--- All Products ---");
        List<Product> products = productDAO.getAll();
        if (products.isEmpty()) {
            System.out.println("No products found.");
        } else {
            System.out.println("ID | SKU | Name | Category | Price | Reorder | Status");
            System.out.println("---|-----|------|----------|-------|---------|-------");
            for (Product p : products) {
                System.out.printf("%-2d | %-5s | %-15s | %-8s | $%.2f | %-7d | %s%n",
                    p.getProductId(), p.getSku(), p.getName(), p.getCategory(),
                    p.getUnitPrice(), p.getReorderLevel(), p.getStatus());
            }
        }
    }
    
    private static void viewAllSuppliers() {
        System.out.println("\n--- All Suppliers ---");
        List<Supplier> suppliers = supplierDAO.getAll();
        if (suppliers.isEmpty()) {
            System.out.println("No suppliers found.");
        } else {
            System.out.println("ID | Name | GST | Phone | City | Status");
            System.out.println("---|------|-----|-------|------|-------");
            for (Supplier s : suppliers) {
                System.out.printf("%-2d | %-15s | %-8s | %-10s | %-8s | %s%n",
                    s.getSupplierId(), s.getName(), s.getGstNumber(),
                    s.getPhone(), s.getCity(), s.getStatus());
            }
        }
    }
    
    private static void viewAllCustomers() {
        System.out.println("\n--- All Customers ---");
        List<Customer> customers = customerDAO.getAll();
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
        } else {
            System.out.println("ID | Name | Phone | City | Type");
            System.out.println("---|------|-------|------|------");
            for (Customer c : customers) {
                System.out.printf("%-2d | %-15s | %-10s | %-8s | %s%n",
                    c.getCustomerId(), c.getName(), c.getPhone(),
                    c.getCity(), c.getCustomerType());
            }
        }
    }
    
    private static void viewAllBins() {
        System.out.println("\n--- All Bins ---");
        List<Bin> bins = binDAO.getAll();
        if (bins.isEmpty()) {
            System.out.println("No bins found.");
        } else {
            System.out.println("ID | Warehouse ID | Code | Zone | Capacity | Status");
            System.out.println("---|--------------|------|------|----------|-------");
            for (Bin b : bins) {
                System.out.printf("%-2d | %-12d | %-4s | %-4s | %-8d | %s%n",
                    b.getBinId(), b.getWarehouseId(), b.getCode(),
                    b.getZone(), b.getCapacity(), b.getStatus());
            }
        }
    }
    
    private static void viewAllPurchaseReceipts() {
        System.out.println("\n--- All Purchase Receipts ---");
        List<PurchaseReceipt> receipts = purchaseReceiptDAO.getAll();
        if (receipts.isEmpty()) {
            System.out.println("No purchase receipts found.");
        } else {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            System.out.println("ID | Warehouse ID | Supplier ID | Date | Invoice | Total");
            System.out.println("---|--------------|-------------|------|---------|-------");
            for (PurchaseReceipt pr : receipts) {
                System.out.printf("%-2d | %-12d | %-11d | %s | %-7s | $%.2f%n",
                    pr.getReceiptId(), pr.getWarehouseId(), pr.getSupplierId(),
                    sdf.format(pr.getReceiptDate()), pr.getInvoiceNo(), pr.getTotalAmount());
            }
        }
    }
    
    private static void viewAllSalesOrders() {
        System.out.println("\n--- All Sales Orders ---");
        List<SalesOrder> orders = salesOrderDAO.getAll();
        if (orders.isEmpty()) {
            System.out.println("No sales orders found.");
        } else {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            System.out.println("ID | Warehouse ID | Customer ID | Order Date | Promised Date | Status");
            System.out.println("---|--------------|-------------|------------|---------------|-------");
            for (SalesOrder so : orders) {
                System.out.printf("%-2d | %-12d | %-11d | %s | %s | %s%n",
                    so.getOrderId(), so.getWarehouseId(), so.getCustomerId(),
                    sdf.format(so.getOrderDate()), sdf.format(so.getPromisedDate()), so.getStatus());
            }
        }
    }
    
    private static void viewAllDispatches() {
        System.out.println("\n--- All Dispatches ---");
        List<Dispatch> dispatches = dispatchDAO.getAll();
        if (dispatches.isEmpty()) {
            System.out.println("No dispatches found.");
        } else {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            System.out.println("ID | Warehouse ID | Order ID | Dispatch Date | Courier | Status | Delivered Date");
            System.out.println("---|--------------|----------|---------------|---------|--------|----------------");
            for (Dispatch d : dispatches) {
                String deliveredStr = d.getDeliveredDate() != null ? 
                    sdf.format(d.getDeliveredDate()) : "Not Delivered";
                System.out.printf("%-2d | %-12d | %-8d | %s | %-10s | %-6s | %s%n",
                    d.getDispatchId(), d.getWarehouseId(), d.getOrderId(),
                    sdf.format(d.getDispatchDate()), d.getCourier(), d.getStatus(), deliveredStr);
            }
        }
    }
    
    private static void viewAllReturns() {
        System.out.println("\n--- All Returns ---");
        List<ReturnLog> returns = returnLogDAO.getAll();
        if (returns.isEmpty()) {
            System.out.println("No returns found.");
        } else {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            System.out.println("ID | Warehouse ID | Order ID | Product ID | Date | Qty | Reason | Status");
            System.out.println("---|--------------|----------|------------|------|-----|--------|-------");
            for (ReturnLog r : returns) {
                String reasonShort = r.getReason().length() > 10 ? 
                    r.getReason().substring(0, 10) + "..." : r.getReason();
                System.out.printf("%-2d | %-12d | %-8d | %-10d | %s | %-3d | %-10s | %s%n",
                    r.getReturnId(), r.getWarehouseId(), r.getOrderId(), r.getProductId(),
                    sdf.format(r.getReturnDate()), r.getQty(), reasonShort, r.getStatus());
            }
        }
    }

    // Utility methods
    private static int getIntInput() {
        while (true) {
            try {
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter a number: ");
            }
        }
    }

    private static double getDoubleInput() {
        while (true) {
            try {
                double value = Double.parseDouble(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter a decimal number: ");
            }
        }
    }
}