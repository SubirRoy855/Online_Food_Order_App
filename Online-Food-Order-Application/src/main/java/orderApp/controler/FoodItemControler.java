package orderApp.controler;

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
import orderApp.service.FoodItemService;

@RestController
@RequestMapping("/food/api")
public class FoodItemControler {

	@Autowired
	private FoodItemService foodItemService;

	@PostMapping("/save")
	public ResponseEntity<ResponseStructure<FoodItem>> createFood(@RequestBody FoodItem foodItem) {
		FoodItem food = foodItemService.createFood(foodItem);

		ResponseStructure<FoodItem> apiResponse = new ResponseStructure<FoodItem>();
		apiResponse.setData(food);
		apiResponse.setMassage("FoodImtem added successfully!");
		apiResponse.setStatusCode(HttpStatus.CREATED.value());

		return new ResponseEntity<>(apiResponse, HttpStatus.CREATED);

	}

	@GetMapping("/get/{id}")
	public ResponseEntity<ResponseStructure<FoodItem>> getById(@PathVariable Integer id) {
		FoodItem food = foodItemService.getFoodById(id);
		ResponseStructure<FoodItem> apiResponse = new ResponseStructure<FoodItem>();
		apiResponse.setData(food);
		apiResponse.setMassage("FoodImtem found successfully!");
		apiResponse.setStatusCode(HttpStatus.OK.value());

		return new ResponseEntity<>(apiResponse, HttpStatus.OK);

	}

	@GetMapping("/getAll")
	public ResponseEntity<ResponseStructure<Page<FoodItem>>> findAll(
			@RequestParam(defaultValue = "0", required = false) int pageNum,
			@RequestParam(defaultValue = "5", required = false) int pageSize) {
		Page<FoodItem> page = foodItemService.getAllFood(pageNum, pageSize);

		ResponseStructure<Page<FoodItem>> apiResponse = new ResponseStructure<>();
		apiResponse.setData(page);
		apiResponse.setMassage("Food object is sussfully found");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		return ResponseEntity.ok(apiResponse);

	}
	@PutMapping("/update/{id}")
	public ResponseEntity<ResponseStructure<FoodItem>> updateFood(@PathVariable Integer id,@RequestBody FoodItem updateFood) {
		FoodItem food =foodItemService.updateFood(updateFood, id);

		ResponseStructure<FoodItem> apiResponse = new ResponseStructure<>();
		apiResponse.setData(food);
		apiResponse.setMassage("Food object is sussfully updated");
		apiResponse.setStatusCode(HttpStatus.OK.value());

		return new ResponseEntity<>(apiResponse, HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<FoodItem> deleteById(@PathVariable Integer id) {
		foodItemService.deleteFood(id);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		
	}

}
