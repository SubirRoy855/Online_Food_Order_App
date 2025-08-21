package orderApp.controler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import orderApp.dto.BillResponse;
import orderApp.dto.OrderRequest;
import orderApp.dto.PaymentDto;
import orderApp.dto.ResponseStructure;
import orderApp.entity.Order;
import orderApp.entity.OrderStatus;
import orderApp.repository.OrderRepository;
import orderApp.service.OrderService;

@RestController
@RequestMapping("/orders/api")
public class OrderControler {

    private final OrderRepository orderRepository;

	@Autowired
	private OrderService orderService;

    OrderControler(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }
	
	@PostMapping("/generate-bill")
	public ResponseEntity<ResponseStructure<BillResponse>> generateBill(@RequestBody OrderRequest orderRequest){
		BillResponse response=orderService.generateBill(orderRequest);
		
		ResponseStructure<BillResponse> apiResponse=new ResponseStructure<BillResponse>();
		apiResponse.setData(response);
		apiResponse.setMassage("Bill has been generated!!");
		apiResponse.setStatusCode(HttpStatus.CREATED.value());
		return new  ResponseEntity<>(apiResponse,HttpStatus.CREATED);
		
	}
	@PostMapping("/pay-and-place-order")
	public ResponseEntity<ResponseStructure<String>> payAndPlaceOrder(@RequestBody PaymentDto payment){
		String data = orderService.payAndPlacedOrder(payment);
		ResponseStructure<String> apiResponse = new ResponseStructure<String>();
		apiResponse.setData(data);
		apiResponse.setMassage("Order placed");
		apiResponse.setStatusCode(HttpStatus.CREATED.value());
		
		return new ResponseEntity<>(apiResponse,HttpStatus.CREATED);
	}
	
	@GetMapping("/{id}/get")
	public ResponseEntity<ResponseStructure<Order>> getOrder(@PathVariable Integer id){
	Order order	=orderService.getOrder(id);
	ResponseStructure<Order> apiResponse=new ResponseStructure<Order>();
	apiResponse.setData(order);
	apiResponse.setMassage("Found");
	apiResponse.setStatusCode(HttpStatus.OK.value());
		return new ResponseEntity<>(apiResponse,HttpStatus.OK);
		
	}
	@DeleteMapping("/{id}/delete")
	public ResponseEntity deleteOrder(Integer id) {
		orderService.deleteOrder(id);
		return new ResponseEntity(HttpStatus.NO_CONTENT);
		
	}
	@PatchMapping("/{id}/update")
	public ResponseEntity<ResponseStructure<Order>> updateStatus(@PathVariable Integer id,@RequestParam OrderStatus status){
		Order order	=orderService.updateStatusByAdmin(status, id);
		ResponseStructure<Order> apiResponse=new ResponseStructure<Order>();
		apiResponse.setData(order);
		apiResponse.setMassage("Status update");
		apiResponse.setStatusCode(HttpStatus.OK.value());
			return new ResponseEntity<>(apiResponse,HttpStatus.OK);
			
		}
	@PatchMapping("/{id}/cancelOrder")
	public ResponseEntity<ResponseStructure<String>> cancelOrder(@PathVariable Integer id){
		String response	=orderService.cancelOrder(id);
		ResponseStructure<String> apiResponse=new ResponseStructure<String>();
		apiResponse.setData(response);
		apiResponse.setMassage("Status update");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		return new ResponseEntity<ResponseStructure<String>>(apiResponse,HttpStatus.OK);
			
		}
	
	
}
