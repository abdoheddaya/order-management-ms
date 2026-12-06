package io.github.abdoheddaya.customerservice.commands.dto;

public record AddCustomerRequestDTO(
        String name,
        String address,
        String email,
        String phone
) {
}