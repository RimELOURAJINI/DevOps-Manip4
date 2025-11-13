/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.eniso.hello_world.service;

import com.eniso.hello_world.enumeration.MathematicalOperations;

/**
 * Calculator service for performing mathematical operations.
 *
 * @author Houssem
 */
public final class CalculatorService {

    /**
     * Example field - should have accessor methods if needed.
     */
    private int x;

    /**
     * Performs addition of two numbers.
     *
     * @param aParam the first operand
     * @param bParam the second operand
     * @return the result as string
     */
    public String addition(final float aParam, final float bParam) {
        return Float.toString(aParam + bParam);
    }

    /**
     * Performs subtraction of two numbers.
     *
     * @param aParam the first operand
     * @param bParam the second operand
     * @return the result as string
     */
    public String subtraction(final float aParam, final float bParam) {
        return Float.toString(aParam - bParam);
    }

    /**
     * Performs multiplication of two numbers.
     *
     * @param aParam the first operand
     * @param bParam the second operand
     * @return the result as string
     */
    public String multiplication(final float aParam, final float bParam) {
        return Float.toString(aParam * bParam);
    }

    /**
     * Performs division of two numbers.
     *
     * @param aParam the dividend
     * @param bParam the divisor
     * @return the result as string
     * @throws ArithmeticException if division by zero
     */
    public String division(final float aParam, final float bParam) {
        if (bParam == 0) {
            throw new ArithmeticException("Division by zero is impossible");
        }
        return Float.toString(aParam / bParam);
    }

    /**
     * Calculates result based on the specified operation.
     *
     * @param aParam the first operand
     * @param bParam the second operand
     * @param operationParam the mathematical operation to perform
     * @return the result as string or error message
     */
    public String result(final float aParam, final float bParam,
                         final MathematicalOperations operationParam) {
        try {
            if (operationParam.equals(MathematicalOperations.ADDITION)) {
                return addition(aParam, bParam);
            }
            if (operationParam.equals(MathematicalOperations.SUBTRACTION)) {
                return subtraction(aParam, bParam);
            }
            if (operationParam.equals(MathematicalOperations.MULTIPLICATION)) {
                return multiplication(aParam, bParam);
            }
            if (operationParam.equals(MathematicalOperations.DIVISION)) {
                return division(aParam, bParam);
            }
        } catch (ArithmeticException e) {
            // Gestion spécifique pour la division par zéro
            return "Error: " + e.getMessage();
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
            return "Error: Unexpected operation error";
        }
        return "ERROR OPERATOR";
    }

    /**
     * Gets the value of x.
     *
     * @return the value of x
     */
    public int getX() {
        return x;
    }

    /**
     * Sets the value of x.
     *
     * @param xParam the value to set
     */
    public void setX(final int xParam) {
        this.x = xParam;
    }
}







