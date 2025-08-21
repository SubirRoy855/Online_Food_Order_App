package orderApp.dto;

import java.util.List;

import lombok.Data;

@Data
public class OrderRequest {
	
	private List<OrderItemRequest> orderItemRequests;
	private Integer restaurantId;
}
