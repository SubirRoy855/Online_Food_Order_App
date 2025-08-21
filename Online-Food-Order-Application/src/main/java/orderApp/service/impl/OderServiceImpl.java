package orderApp.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import orderApp.dto.BillResponse;
import orderApp.dto.OrderItemRequest;
import orderApp.dto.OrderRequest;
import orderApp.dto.PaymentDto;
import orderApp.entity.FoodItem;
import orderApp.entity.Order;
import orderApp.entity.OrderItem;
import orderApp.entity.OrderStatus;
import orderApp.entity.Restaurant;
import orderApp.exception.PaymentFailedExcption;
import orderApp.repository.OrderRepository;
import orderApp.service.FoodItemService;
import orderApp.service.OrderService;
import orderApp.service.RestaurantService;

@Service
@RequiredArgsConstructor
public class OderServiceImpl implements OrderService {

	private final RestaurantService restaurantService;
	private final FoodItemService foodItemService;
	private final OrderRepository orderRepository;

	@Override
	public BillResponse generateBill(OrderRequest orderRequeste) {
		Restaurant restaurant = restaurantService.getById(orderRequeste.getRestaurantId());
		StringBuilder summary = new StringBuilder();

		float totalPrice = 0;

		for (OrderItemRequest orderItem : orderRequeste.getOrderItemRequests()) {
			FoodItem food = foodItemService.getFoodById(orderItem.getFoodId());

			float price = food.getPrice() * orderItem.getQuantity();
			totalPrice += price;

			summary.append(food.getName()).append(" x ").append(orderItem.getQuantity()).append(" = ").append(price)
					.append("\n");

		}

		return  new BillResponse(restaurant.getName(),summary.toString(),totalPrice);
	}

	@Override
	public String payAndPlacedOrder(PaymentDto payment) {
		if (payment.isPaymentSuccessful()) {
			Order order = new Order();
			order.setStatus(OrderStatus.PLACED);

			Restaurant restaurant = restaurantService.getById(payment.getRestaurantId());
			// set restaurant to order
			order.setRestaurant(restaurant);

			List<OrderItem> items = new ArrayList<OrderItem>();
			double totalPrice = 0;
			for (OrderItemRequest request : payment.getOrderItem()) {
				FoodItem food = foodItemService.getFoodById(request.getFoodId());

				OrderItem orderItem = new OrderItem();
				orderItem.setFoodItem(food);
				orderItem.setQuantity(request.getQuantity());
				orderItem.setOrder(order);

				items.add(orderItem);

				double price = food.getPrice() * request.getQuantity();
				totalPrice += price;

			}
			order.setTotalPrice(totalPrice);
			order.setOrderItems(items);
			orderRepository.save(order);
			return "Order has been placed";

		} else {
			throw new PaymentFailedExcption("Payment is not successfull");
		}

	}

	@Override
	public void deleteOrder(Integer id) {
	Order order=getOrder(id);
	orderRepository.delete(order);
		
	}

	@Override
	public Order getOrder(Integer id) {
		Optional<Order> optional=orderRepository.findById(id);
		if(optional.isPresent()) {
			return optional.get();
		}
	throw new NoSuchElementException("Order with id "+id +"does not exist");
	}

	@Override
	public Order updateStatusByAdmin(OrderStatus status, Integer id) {
		Order order=getOrder(id);
		order.setStatus(status);
		return orderRepository.save(order);
		
	}

	@Override
	public String cancelOrder(Integer id) {
		Order order=getOrder(id);
		order.setStatus(OrderStatus.CANCELLED);
		orderRepository.save(order);
		return "Order cancelled,your money will be refunded in 2 hours";
	} 
	

}
