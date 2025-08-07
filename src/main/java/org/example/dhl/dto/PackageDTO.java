package org.example.dhl.dto;

import jakarta.validation.Valid;

import java.time.LocalDateTime;

public record PackageDTO(

        Long id,
        LocalDateTime date,

        @Valid
        AddressDTO originatingAddress,

        @Valid
        AddressDTO destinationAddress
) {}