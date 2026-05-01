package org.example.compute_hardware_store.exception;

/**
 * Exception indicating a product serial number uniqueness conflict.
 */
public class DuplicateSerialNumberException extends RuntimeException {

    private final String serialNumber;

    /**
     * Creates an exception for the specified serial number.
     *
     * @param serialNumber serial number
     */
    public DuplicateSerialNumberException(String serialNumber) {
        super("Duplicate serial number: " + serialNumber);
        this.serialNumber = serialNumber;
    }

    /**
     * @return serial number that caused the conflict
     */
    public String getSerialNumber() {
        return serialNumber;
    }
}
