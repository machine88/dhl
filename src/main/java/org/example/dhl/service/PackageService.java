package org.example.dhl.service;

import lombok.RequiredArgsConstructor;
import org.example.dhl.dto.AddressMapper;
import org.example.dhl.dto.PackageDTO;
import org.example.dhl.dto.PackageMapper;
import org.example.dhl.exception.PackageNotFoundException;
import org.example.dhl.model.Packages;
import org.example.dhl.repository.PackageRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PackageService {

    private final PackageRepository repository;

    public PackageDTO createPackage(PackageDTO dto) {
        Packages entity = PackageMapper.toPackage(dto);
        return PackageMapper.toPackageDTO(repository.save(entity));
    }

    public List<PackageDTO> findPackages() {
        return repository.findAll().stream()
                .map(PackageMapper::toPackageDTO)
                .toList();
    }

    public PackageDTO findPackage(long id) {
        Packages entity = repository.findById(id)
                .orElseThrow(() -> new PackageNotFoundException(id));
        return PackageMapper.toPackageDTO(entity);
    }

    @Transactional
    public void deletePackage(long id) {
        repository.findById(id)
                .ifPresentOrElse(
                        pkg -> repository.deleteById(id),
                        () -> { throw new PackageNotFoundException(id); }
                );
    }

    @Transactional
    public PackageDTO updatePackage(long id, PackageDTO dto) {
        Packages existing = repository.findById(id)
                .orElseThrow(() -> new PackageNotFoundException(id));
        existing.setOriginatingAddress(AddressMapper.toEntity(dto.originatingAddress()));
        existing.setDestinationAddress(AddressMapper.toEntity(dto.destinationAddress()));
        existing.setDate(dto.date());
        // Set other fields as needed
        return PackageMapper.toPackageDTO(repository.save(existing));
    }
}