package orderApp.service;

import org.springframework.data.domain.Page;

import orderApp.entity.FoodItem;

public interface FoodItemService {
	
	FoodItem createFood(FoodItem foodItem);
	
	FoodItem getFoodById(Integer id);
	
	Page<FoodItem> getAllFood(Integer pageNum,Integer pageSize);
	
	FoodItem updateFood(FoodItem foodItem,Integer id);
	
	void deleteFood(Integer id);


	
	

}
