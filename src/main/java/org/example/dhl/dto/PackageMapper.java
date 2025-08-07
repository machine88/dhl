package org.example.dhl.dto;

import org.example.dhl.model.Packages;

public class PackageMapper {

    public static Packages toPackage(PackageDTO dto) {
        if (dto == null) return null;
        Packages pkg = new Packages();
        pkg.setDate(dto.date());
        pkg.setOriginatingAddress(AddressMapper.toEntity(dto.originatingAddress()));
        pkg.setDestinationAddress(AddressMapper.toEntity(dto.destinationAddress()));
        return pkg;
    }

    public static PackageDTO toPackageDTO(Packages pkg) {
        if (pkg == null) return null;
        return new PackageDTO(
                pkg.getId(),
                pkg.getDate(),
                AddressMapper.toDto(pkg.getOriginatingAddress()),
                AddressMapper.toDto(pkg.getDestinationAddress())
        );
    }
}