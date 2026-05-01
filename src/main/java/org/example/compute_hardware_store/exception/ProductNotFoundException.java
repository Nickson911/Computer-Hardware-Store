package org.example.compute_hardware_store.exception;

/**
 * Exception indicating that a product with the specified id was not found.
 */
public class ProductNotFoundException extends RuntimeException {

    private final long id;

    /**
     * Creates an exception for the specified id.
     *
     * @param id product id
     */
    public ProductNotFoundException(long id) {
        super("Product not found: " + id);
        this.id = id;
    }

    /**
     * @return product id
     */
    public long getId() {
        return id;
    }
}
