package org.example.dhl.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;


public record AddressDTO(
        @NotEmpty(message = "Can't  be empty") String addressLine1,
        String addressLine2,

        @NotEmpty(message = "Can't  be empty")
        String city,

        @Size(min = 2, max = 2, message = "State must be 2 letters.")
        @NotEmpty(message = "Can't  be empty")
        String state,

        @Size(min = 5, max = 5, message = "Zip Code must be 2 letters")
        @NotEmpty(message = "Can't  be empty")
        String zipCode
) {
}