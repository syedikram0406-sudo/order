package com.customer.runner;

import com.customer.entity.Customer;
import com.customer.entity.Order;
import com.customer.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class DataRunner implements CommandLineRunner {

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=================================================");
        System.out.println("STARTING ONE-TO-MANY DATA PERSISTENCE RUNNER");
        System.out.println("=================================================");

        // 1. Create a new Customer
        Customer customer = new Customer("John Doe");
        System.out.println("Created Customer: " + customer.getName());

        // 2. Create multiple Orders for the Customer
        Order order1 = new Order("Laptop", customer);
        Order order2 = new Order("Smartphone", customer);
        Order order3 = new Order("Headphones", customer);
        System.out.println("Created 3 Orders for: " + customer.getName());

        // 3. Map orders to customer (bi-directional mapping)
        List<Order> orders = Arrays.asList(order1, order2, order3);
        customer.setOrders(orders);

        // 4. Save Customer (CascadeType.ALL will save Orders as well)
        System.out.println("Saving Customer with orders...");
        Customer savedCustomer = customerRepository.save(customer);

        System.out.println("SUCCESS: Saved Customer ID: " + savedCustomer.getId());
        System.out.println("Total Orders Saved: " + savedCustomer.getOrders().size());
        
        System.out.println("Stored Orders:");
        savedCustomer.getOrders().forEach(o -> System.out.println(" - " + o.getProductName() + " (ID: " + o.getId() + ")"));
        
        System.out.println("=================================================");
    }
}
