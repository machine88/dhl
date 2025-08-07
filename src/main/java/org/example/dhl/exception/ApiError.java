package org.example.dhl.exception;

public record ApiError(int status, String message) { }
