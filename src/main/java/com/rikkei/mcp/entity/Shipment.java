package com.rikkei.mcp.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Thực thể JPA đại diện cho một đơn hàng vận chuyển trong hệ thống RikkeiExpress.
 * Chứa cả các trường dữ liệu nghiệp vụ công khai lẫn các trường thông tin cá nhân (PII) nhạy cảm.
 */
@Entity
@Table(name = "shipments")
public class Shipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String trackingCode;

    // --- CÁC TRƯỜNG PII SIÊU NHẠY CẢM (CẦN ĐƯỢC BẢO VỆ TUYỆT ĐỐI) ---
    @Column(nullable = false)
    private String customerFullName; // Họ tên khách hàng (PII)

    @Column(nullable = false)
    private String customerPhone; // Số điện thoại khách hàng (PII)

    @Column(nullable = false)
    private String customerAddress; // Địa chỉ nhà riêng của khách hàng (PII)

    @Column(nullable = false)
    private BigDecimal customerWalletBalance; // Số dư ví điện tử khách hàng (PII)

    // --- CÁC TRƯỜNG THÔNG TIN VẬN CHUYỂN CÔNG KHAI ---
    private String shipperName;
    private String currentLocation;
    private String status; // IN_TRANSIT, DELIVERED, DELAYED
    private LocalDate estimatedDeliveryDate;

    public Shipment() {
    }

    public Shipment(Long id, String trackingCode, String customerFullName, String customerPhone, 
                    String customerAddress, BigDecimal customerWalletBalance, String shipperName, 
                    String currentLocation, String status, LocalDate estimatedDeliveryDate) {
        this.id = id;
        this.trackingCode = trackingCode;
        this.customerFullName = customerFullName;
        this.customerPhone = customerPhone;
        this.customerAddress = customerAddress;
        this.customerWalletBalance = customerWalletBalance;
        this.shipperName = shipperName;
        this.currentLocation = currentLocation;
        this.status = status;
        this.estimatedDeliveryDate = estimatedDeliveryDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTrackingCode() {
        return trackingCode;
    }

    public void setTrackingCode(String trackingCode) {
        this.trackingCode = trackingCode;
    }

    public String getCustomerFullName() {
        return customerFullName;
    }

    public void setCustomerFullName(String customerFullName) {
        this.customerFullName = customerFullName;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public String getCustomerAddress() {
        return customerAddress;
    }

    public void setCustomerAddress(String customerAddress) {
        this.customerAddress = customerAddress;
    }

    public BigDecimal getCustomerWalletBalance() {
        return customerWalletBalance;
    }

    public void setCustomerWalletBalance(BigDecimal customerWalletBalance) {
        this.customerWalletBalance = customerWalletBalance;
    }

    public String getShipperName() {
        return shipperName;
    }

    public void setShipperName(String shipperName) {
        this.shipperName = shipperName;
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public void setCurrentLocation(String currentLocation) {
        this.currentLocation = currentLocation;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getEstimatedDeliveryDate() {
        return estimatedDeliveryDate;
    }

    public void setEstimatedDeliveryDate(LocalDate estimatedDeliveryDate) {
        this.estimatedDeliveryDate = estimatedDeliveryDate;
    }
}
