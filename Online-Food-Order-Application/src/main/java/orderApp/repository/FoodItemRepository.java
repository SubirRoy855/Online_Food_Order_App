package orderApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import orderApp.entity.FoodItem;

public interface FoodItemRepository extends JpaRepository<FoodItem,Integer> {

}
