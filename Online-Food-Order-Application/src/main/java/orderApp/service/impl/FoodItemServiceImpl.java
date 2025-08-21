package orderApp.service.impl;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import orderApp.entity.FoodItem;
import orderApp.entity.Restaurant;
import orderApp.repository.FoodItemRepository;
import orderApp.repository.RestaurantRepository;
import orderApp.service.FoodItemService;

@Service
public class FoodItemServiceImpl implements FoodItemService {

    private final RestaurantRepository restaurantRepository;

	@Autowired
	private FoodItemRepository foodItemRepository;

    FoodItemServiceImpl(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

	@Override
	public FoodItem createFood(FoodItem foodItem) {

		return foodItemRepository.save(foodItem);
	}

	@Override
	public FoodItem getFoodById(Integer id) {
		Optional<FoodItem> optional = foodItemRepository.findById(id);
		if (optional.isPresent()) {
			return optional.get();
		} else {
			throw new NoSuchElementException("Food ID " + id + " is not found!!");
		}

	}

	@Override
	public Page<FoodItem> getAllFood(Integer pageNum, Integer pageSize) {
		
		Pageable pageable = PageRequest.of(pageNum, pageSize);
		Page<FoodItem> page = foodItemRepository.findAll(pageable);
		return page;

	}

	@Override
	public FoodItem updateFood(FoodItem foodItem, Integer id) {
		FoodItem existing = getFoodById(id);
		existing.setName(foodItem.getName());
		existing.setDescription(foodItem.getDescription());
		existing.setPrice(foodItem.getPrice());
		return foodItemRepository.save(existing);
	}

	@Override
	public void deleteFood(Integer id) {
		FoodItem foodItem = getFoodById(id);
		List<Restaurant> restaurants=foodItem.getRestaurants();
		if(restaurants.size()==0) {
			foodItemRepository.delete(foodItem);
			return;
		}
		for(Restaurant restaurant:restaurants) {
			restaurant.getFoodItems().remove(foodItem);
		}
		restaurantRepository.saveAll(restaurants);
		foodItemRepository.delete(foodItem);
		

	}

}
