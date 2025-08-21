package orderApp.service;


import java.util.List;
import java.util.Set;

import org.springframework.data.domain.Page;

import orderApp.entity.FoodItem;
import orderApp.entity.Order;
import orderApp.entity.Restaurant;

public interface RestaurantService {
	
	Restaurant createRestaurant(Restaurant restaurant);
	
	Restaurant getById(Integer id);
	
	Page<Restaurant> findAll(int pageNumber,int pageSize,String sortBy);
	
	Restaurant updateRestaurantById(Integer id,Restaurant updateRestaurant);
	
	void deleteById(Integer id);
	
	Restaurant assignFood(Integer restaurantId,Set<Integer> foodId);
	
	List<FoodItem> findFoodByRestaurantId(Integer id);
	
	List<Order> findOrdersByRestaurantId(Integer id);
}
