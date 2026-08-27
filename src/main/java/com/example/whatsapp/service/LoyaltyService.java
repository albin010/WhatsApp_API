package com.example.whatsapp.service;

import com.example.whatsapp.entity.Customer;
import com.example.whatsapp.repository.CustomerRepository;

import org.springframework.stereotype.Service;

@Service
public class LoyaltyService {

    private final CustomerRepository customerRepository;

    public LoyaltyService(
            CustomerRepository customerRepository) {

        this.customerRepository = customerRepository;
    }

    public Customer findOrCreateCustomer(
            String phoneNumber) {

        return customerRepository
                .findByPhoneNumber(phoneNumber)
                .orElseGet(() -> {

                    Customer customer =
                            new Customer(
                                    phoneNumber,
                                    "WhatsApp Customer"
                            );

                    return customerRepository.save(customer);
                });
    }

    public String getCustomerMenu(String phoneNumber) {

        Customer customer =
                findOrCreateCustomer(phoneNumber);

        return """
                Welcome %s! 👋

                🚗 Car Wash Loyalty

                1️⃣ My Points
                2️⃣ Rewards
                3️⃣ Offers
                4️⃣ Membership

                Reply with a number to continue.
                """.formatted(customer.getName());
    }

    public String getPoints(String phoneNumber) {

        Customer customer =
                findOrCreateCustomer(phoneNumber);

        return """
                🎉 Your Loyalty Points

                You currently have %d points.

                Keep visiting us to earn more rewards!
                """.formatted(customer.getLoyaltyPoints());
    }
}