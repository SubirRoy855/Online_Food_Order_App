package orderApp.controler;
import java.util.List;
import java.util.Set;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import orderApp.dto.ResponseStructure;
import orderApp.entity.FoodItem;
import orderApp.entity.Order;
import orderApp.entity.Restaurant;
import orderApp.service.RestaurantService;

@RestController
@RequestMapping("/restaurant/api")
public class RestaurantControler {
	@Autowired
	private RestaurantService restaurantService;

	@PostMapping("/save")
	public ResponseEntity<ResponseStructure<Restaurant>> createRestaurant(@RequestBody Restaurant restaurant) {
		Restaurant saveObject = restaurantService.createRestaurant(restaurant);

		// Response Structure class part present in dto package
		ResponseStructure<Restaurant> apiResponse = new ResponseStructure<>();
		apiResponse.setData(saveObject);
		apiResponse.setMassage("Restaurant object is sussfully found");
		apiResponse.setStatusCode(HttpStatus.CREATED.value());

		return new ResponseEntity<>(apiResponse, HttpStatus.CREATED);
	}

	@GetMapping("/get/{id}")
	public ResponseEntity<ResponseStructure<Restaurant>> getById(@PathVariable Integer id) {
		Restaurant restaurant = restaurantService.getById(id);

		ResponseStructure<Restaurant> apiResponse = new ResponseStructure<>();
		apiResponse.setData(restaurant);
		apiResponse.setMassage("Restaurant object is sussfully found");
		apiResponse.setStatusCode(HttpStatus.OK.value());

		return new ResponseEntity<>(apiResponse, HttpStatus.OK);
	}

	@GetMapping("/getAll")
	public ResponseEntity<ResponseStructure<Page>> findAll(
			@RequestParam(defaultValue = "0", required = false) int pageNumber,
			@RequestParam(defaultValue = "5", required = false) int pageSize,
			@RequestParam(defaultValue = "createdAt", required = false) String sortBy) {
		Page<Restaurant> page = restaurantService.findAll(pageNumber, pageSize, sortBy);

		ResponseStructure<Page> apiResponse = new ResponseStructure<Page>();
		apiResponse.setData(page);
		apiResponse.setMassage("Restaurant object is sussfully found");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		return ResponseEntity.ok(apiResponse);

	}
	@PutMapping("/update/{id}")
	public ResponseEntity<ResponseStructure<Restaurant>> updateResturant(@PathVariable Integer id,@RequestBody Restaurant updateRestaurant) {
		Restaurant restaurant = restaurantService.updateRestaurantById(id, updateRestaurant);

		ResponseStructure<Restaurant> apiResponse = new ResponseStructure<>();
		apiResponse.setData(restaurant);
		apiResponse.setMassage("Restaurant object is sussfully updated");
		apiResponse.setStatusCode(HttpStatus.OK.value());

		return new ResponseEntity<>(apiResponse, HttpStatus.OK);
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Restaurant> deleteById(@PathVariable Integer id) {
		restaurantService.deleteById(id);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		
	}
	@PostMapping("/{restaurantId}/assignFood")
	public ResponseEntity<ResponseStructure<Restaurant>> assignFood(@PathVariable Integer restaurantId, @RequestBody Set<Integer> food){
		Restaurant restaurant = restaurantService.assignFood(restaurantId, food);
		ResponseStructure<Restaurant> apiResponse = new ResponseStructure<>();
		apiResponse.setData(restaurant);
		apiResponse.setMassage("Assigned");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		return ResponseEntity.ok(apiResponse);
	}
	@GetMapping("/getAll/{id}")
	public ResponseEntity<ResponseStructure<List<FoodItem>>> getFoodByRestaurnat(@PathVariable Integer id){
		            ResponseStructure<List<FoodItem>> apiResponse=new ResponseStructure<>();
		            apiResponse.setData(restaurantService.findFoodByRestaurantId(id));
		            apiResponse.setMassage("Food Items found");
		            apiResponse.setStatusCode(HttpStatus.OK.value());
		
			return new  ResponseEntity<>(apiResponse,HttpStatus.OK);
			
	}
	
	@GetMapping("/getAllOrders/{id}")
	public ResponseEntity<ResponseStructure<List<Order>>> findOrdersByRestaurantId(@PathVariable Integer id){
		ResponseStructure<List<Order>> apiResponse=new ResponseStructure<List<Order>>();
		apiResponse.setData(restaurantService.findOrdersByRestaurantId(id));
		apiResponse.setMassage("Order found");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		return new ResponseEntity<>(apiResponse,HttpStatus.OK);
		
	} 
	

}