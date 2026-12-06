package io.github.abdoheddaya.customerservice.commands.dto;

public record UpdateCustomerRequestDTO(
        String name,
        String address,
        String email,
        String phone
) {
}