package com.rikkei.mcp.dto;

import com.rikkei.mcp.entity.Shipment;
import java.time.LocalDate;

/**
 * Java Record DTO an toàn phục vụ tra cứu thông tin trạng thái vận đơn công khai qua MCP Tool.
 * 
 * NGUYÊN TẮC BẢO MẬT:
 * - Loại bỏ 100% các trường PII nhạy cảm: customerFullName, customerPhone, customerAddress, customerWalletBalance.
 * - Chỉ công bố các trường thông tin tối thiểu cần thiết theo nghiệp vụ.
 */
public record ShipmentPublicStatusDTO(
        String trackingCode,
        String status,
        String currentLocation,
        String shipperName,
        LocalDate estimatedDeliveryDate
) {
    /**
     * Hàm tiện ích ánh xạ từ JPA Entity sang Record DTO an toàn.
     */
    public static ShipmentPublicStatusDTO fromEntity(Shipment shipment) {
        if (shipment == null) {
            return null;
        }
        return new ShipmentPublicStatusDTO(
                shipment.getTrackingCode(),
                shipment.getStatus(),
                shipment.getCurrentLocation(),
                shipment.getShipperName(),
                shipment.getEstimatedDeliveryDate()
        );
    }
}
