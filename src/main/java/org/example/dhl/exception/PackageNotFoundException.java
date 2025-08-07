package org.example.dhl.exception;

import java.util.UUID;

public class PackageNotFoundException extends RuntimeException{
    public PackageNotFoundException(Long id){
        super("Package not found: " + id);
    }
}
