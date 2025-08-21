package orderApp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BillResponse {
	private String restaruantName;
	private String orderSummary;
	private float totalPrice;

}
