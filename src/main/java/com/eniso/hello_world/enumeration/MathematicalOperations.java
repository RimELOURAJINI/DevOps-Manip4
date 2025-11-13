package com.eniso.hello_world.enumeration;

/**
 * Mathematical operations enumeration.
 *
 * @author Houssem
 */
public enum MathematicalOperations {

    /**
     * Addition operation.
     */
    ADDITION("Addition"),

    /**
     * Subtraction operation.
     */
    SUBTRACTION("Subtraction"),

    /**
     * Multiplication operation.
     */
    MULTIPLICATION("Multiplication"),

    /**
     * Division operation.
     */
    DIVISION("Division");

    /**
     * Operation label.
     */
    private final String label;

    /**
     * Constructor for mathematical operations.
     *
     * @param operationLabel the label of the operation
     */
    MathematicalOperations(final String operationLabel) {
        this.label = operationLabel;
    }

    /**
     * Gets the label of the operation.
     *
     * @return the operation label
     */
    public String getLabel() {
        return label;
    }
}




