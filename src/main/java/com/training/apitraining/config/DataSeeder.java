package com.training.apitraining.config;

import com.training.apitraining.entity.Customer;
import com.training.apitraining.entity.CustomerOrder;
import com.training.apitraining.entity.OrderItem;
import com.training.apitraining.entity.Product;
import com.training.apitraining.repository.CustomerOrderRepository;
import com.training.apitraining.repository.CustomerRepository;
import com.training.apitraining.repository.OrderItemRepository;
import com.training.apitraining.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Configuration
@RequiredArgsConstructor
public class DataSeeder {

    private final ProductRepository productRepository;
    private final CustomerRepository customerRepository;
    private final CustomerOrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final Environment env;
    private final ApiKeyProperties apiKeyProperties;

    @Bean
    CommandLineRunner initData() {

        return args -> {

            if (productRepository.count() > 0) {
                return;
            }

            Random random = new Random();

            List<Product> products = new ArrayList<>();

            for (int i = 1; i <= 200; i++) {

                products.add(
                        Product.builder()
                                .code(String.format("P%04d", i))
                                .name("Product " + i)
                                .price(50 + random.nextDouble() * 5000)
                                .quantity(random.nextInt(1000))
                                .build()
                );
            }

            productRepository.saveAll(products);

            List<Customer> customers = new ArrayList<>();

            for (int i = 1; i <= 50; i++) {

                customers.add(
                        Customer.builder()
                                .customerCode(
                                        String.format("CUS%03d", i))
                                .fullName("Customer " + i)
                                .email("customer" + i + "@mail.com")
                                .phone(
                                        "090"
                                                + String.format("%07d", i))
                                .build()
                );
            }

            customerRepository.saveAll(customers);

            List<CustomerOrder> orders = new ArrayList<>();

            for (int i = 1; i <= 500; i++) {

                Customer customer =
                        customers.get(
                                random.nextInt(customers.size()));

                orders.add(
                        CustomerOrder.builder()
                                .orderNo(
                                        String.format("ORD%05d", i))
                                .customer(customer)
                                .orderDate(
                                        LocalDateTime.now()
                                                .minusDays(
                                                        random.nextInt(365)))
                                .totalAmount(0D)
                                .build()
                );
            }

            orderRepository.saveAll(orders);

            List<OrderItem> items = new ArrayList<>();

            for (CustomerOrder order : orders) {

                int itemCount = random.nextInt(4) + 1;

                double total = 0;

                for (int i = 0; i < itemCount; i++) {

                    Product product =
                            products.get(
                                    random.nextInt(products.size()));

                    int qty = random.nextInt(5) + 1;

                    total += product.getPrice() * qty;

                    items.add(
                            OrderItem.builder()
                                    .order(order)
                                    .product(product)
                                    .quantity(qty)
                                    .price(product.getPrice())
                                    .build()
                    );
                }

                order.setTotalAmount(
                        Math.round(total * 100.0) / 100.0);
            }

            orderRepository.saveAll(orders);

            orderItemRepository.saveAll(items);

            System.out.println("========== DATA SEEDED ==========");
            System.out.println("Products  : 200");
            System.out.println("Customers : 50");
            System.out.println("Orders    : 500");
            System.out.println("OrderItems: " + items.size());
            System.out.println("=================================");
            System.out.println("ENV_ADMIN=" + env.getProperty("ADMIN_API_KEY"));
            System.out.println("ENV_USER=" + env.getProperty("USER_API_KEY"));

            System.out.println("PROP_ADMIN=" + apiKeyProperties.getAdmin());
            System.out.println("PROP_USER=" + apiKeyProperties.getUser());
        };
    }
}