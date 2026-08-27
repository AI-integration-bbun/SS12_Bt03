package com.rikkei.mcp.tools;

import com.rikkei.mcp.dto.ShipmentPublicStatusDTO;
import com.rikkei.mcp.entity.Shipment;
import com.rikkei.mcp.repository.ShipmentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

/**
 * MCP Tool an toàn phục vụ tra cứu thông tin trạng thái đơn hàng.
 * Áp dụng nguyên tắc Least Privilege Data Exposure: Không bao giờ trả về JPA Entity trực tiếp.
 */
@Component
public class ShipmentTrackingTool {

    private static final Logger log = LoggerFactory.getLogger(ShipmentTrackingTool.class);

    private final ShipmentRepository shipmentRepository;

    public ShipmentTrackingTool(ShipmentRepository shipmentRepository) {
        this.shipmentRepository = shipmentRepository;
    }

    /**
     * Tra cứu thông tin trạng thái công khai của đơn hàng theo mã vận đơn.
     * 
     * @param trackingCode Mã vận đơn công khai (ví dụ: RK-88219)
     * @return ShipmentPublicStatusDTO Đối tượng DTO đã làm sạch 100% dữ liệu nhạy cảm PII
     */
    @Tool(name = "get_shipment_details", description = "Tra cứu thông tin trạng thái vận chuyển công khai của đơn hàng theo mã vận đơn (chỉ bao gồm trạng thái, vị trí, tên shipper, ngày dự kiến giao)")
    public ShipmentPublicStatusDTO getShipmentDetails(
            @ToolParam(description = "Mã vận đơn công khai cần tra cứu, ví dụ: RK-88219") String trackingCode) {
        
        log.info("[ShipmentTrackingTool] Tiếp nhận yêu cầu tra cứu mã vận đơn: [{}]", trackingCode);

        // 1. Truy vấn JPA Entity từ Cơ sở dữ liệu
        Shipment shipment = shipmentRepository.findByTrackingCode(trackingCode)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy thông tin vận đơn: " + trackingCode));

        // 2. BẢO MẬT: Chuyển đổi sang Record DTO an toàn trước khi trả về cho tầng MCP Gateway / LLM Context
        ShipmentPublicStatusDTO safeDTO = ShipmentPublicStatusDTO.fromEntity(shipment);

        log.info("[ShipmentTrackingTool] Tra cứu thành công mã [{}], dữ liệu PII đã được lọc bỏ an toàn", trackingCode);

        return safeDTO;
    }
}
