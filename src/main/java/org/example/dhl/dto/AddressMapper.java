package org.example.dhl.dto;

import org.example.dhl.model.Address;

public class AddressMapper {
    public static Address toEntity(AddressDTO dto) {
        if (dto == null) return null;
        return new Address(
                null,
                dto.addressLine1(),
                dto.addressLine2(),
                dto.city(),
                dto.state(),
                dto.zipCode()
        );
    }

    public static AddressDTO toDto(Address entity) {
        if (entity == null) return null;
        return new AddressDTO(
                entity.getAddressLine1(),
                entity.getAddressLine2(),
                entity.getCity(),
                entity.getState(),
                entity.getZipCode()
        );
    }
}