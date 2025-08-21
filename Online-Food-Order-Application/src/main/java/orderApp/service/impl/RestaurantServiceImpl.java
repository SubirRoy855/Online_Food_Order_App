package orderApp.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import orderApp.entity.FoodItem;
import orderApp.entity.Order;
import orderApp.entity.Restaurant;
import orderApp.repository.FoodItemRepository;
import orderApp.repository.RestaurantRepository;
import orderApp.service.RestaurantService;

@Service
public class RestaurantServiceImpl implements RestaurantService {

	@Autowired
	private RestaurantRepository restaurantRepository;

	@Autowired
	private FoodItemRepository foodItemRepository;

	@Override
	public Restaurant createRestaurant(Restaurant restaurant) {
		return restaurantRepository.save(restaurant);
	}

	@Override
	public Restaurant getById(Integer id) {
		Optional<Restaurant> optional = restaurantRepository.findById(id);
		if (optional.isPresent()) {
			return optional.get();
		} else {
			throw new NoSuchElementException("Restaurant ID " + id + " is not found!!");
		}
	}

	@Override
	public Page<Restaurant> findAll(int pageNumber, int pageSize, String sortBy) {
		Sort sort = Sort.by(sortBy).descending();
		Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);
		Page<Restaurant> page = restaurantRepository.findAll(pageable);
		return page;
	}

	@Override
	public Restaurant updateRestaurantById(Integer id, Restaurant updateRestaurant) {
		Restaurant existing = getById(id);

		existing.setAddress(updateRestaurant.getAddress());
		existing.setContactNumber(updateRestaurant.getContactNumber());
		existing.setEmail(updateRestaurant.getEmail());
		existing.setName(updateRestaurant.getName());

		return restaurantRepository.save(existing);
	}

	@Override
	public void deleteById(Integer id) {
		Restaurant restaurant = getById(id);
		restaurantRepository.delete(restaurant);

	}

	@Override
	public Restaurant assignFood(Integer restaurantId, Set<Integer> foodId) {
		Restaurant restaurant = getById(restaurantId);

		List<FoodItem> foodItems = new ArrayList<FoodItem>();

		for (Integer id : foodId) {
			FoodItem food = foodItemRepository.findById(id)
					.orElseThrow(() -> new NoSuchElementException("Food with ID: " + id + " not found"));
			foodItems.add(food);
		}

		restaurant.setFoodItems(foodItems);

		return restaurantRepository.save(restaurant);
	}

	@Override
	public List<FoodItem> findFoodByRestaurantId(Integer id) {
		List<FoodItem> food = restaurantRepository.findFoodByRestaurantId(id);
		if (food == null || food.size() == 0) {
			throw new NoSuchElementException(
					"Restaurant with id " + id + "not found or the food is not" + "assigned to restaurant");
		} else {
			return food;
		}
	}

	@Override
	public List<Order> findOrdersByRestaurantId(Integer id) {
		List<Order> orders=restaurantRepository.findOrderByRestaurant(id);
		if(orders==null || orders.size()==0) {
			throw new NoSuchElementException("Restaurant id is  not found or there are no food orderas");
		}else {
		return orders;
		}
	}

}
