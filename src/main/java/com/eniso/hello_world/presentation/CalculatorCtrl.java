/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.eniso.hello_world.presentation;

import com.eniso.hello_world.enumeration.MathematicalOperations;
import com.eniso.hello_world.service.CalculatorService;
import javax.faces.bean.ManagedBean;

/**
 * Calculator controller for handling mathematical operations.
 *
 * @author Houssem
 */
@ManagedBean
public final class CalculatorCtrl {

    /**
     * Model instance.
     */
    private final Model model = new Model();

    /**
     * Calculator service instance.
     */
    private final CalculatorService service = new CalculatorService();

    /**
     * Gets the model.
     *
     * @return the model
     */
    public Model getModel() {
        return model;
    }

    /**
     * Calculates the result based on model values.
     */
    public void calculateResult() {
        getModel().setResult(service.result(getModel().getA(),
                getModel().getB(),
                getModel().getOperator()));
    }

    /**
     * Gets all available mathematical operations.
     *
     * @return array of mathematical operations
     */
    public MathematicalOperations[] getOperations() {
        return MathematicalOperations.values();
    }

    /**
     * Model class for calculator data.
     */
    public static final class Model {

        /**
         * First operand.
         */
        private int a;

        /**
         * Second operand.
         */
        private int b;

        /**
         * Mathematical operator.
         */
        private MathematicalOperations operator;

        /**
         * Calculation result.
         */
        private String result;

        /**
         * Gets the mathematical operator.
         *
         * @return the operator
         */
        public MathematicalOperations getOperator() {
            return operator;
        }

        /**
         * Sets the mathematical operator.
         *
         * @param operatorParam the operator to set
         */
        public void setOperator(final MathematicalOperations operatorParam) {
            this.operator = operatorParam;
        }

        /**
         * Gets the first operand.
         *
         * @return the first operand
         */
        public int getA() {
            return a;
        }

        /**
         * Sets the first operand.
         *
         * @param aParam the first operand to set
         */
        public void setA(final int aParam) {
            this.a = aParam;
        }

        /**
         * Gets the second operand.
         *
         * @return the second operand
         */
        public int getB() {
            return b;
        }

        /**
         * Sets the second operand.
         *
         * @param bParam the second operand to set
         */
        public void setB(final int bParam) {
            this.b = bParam;
        }

        /**
         * Gets the calculation result.
         *
         * @return the result
         */
        public String getResult() {
            return result;
        }

        /**
         * Sets the calculation result.
         *
         * @param resultParam the result to set
         */
        public void setResult(final String resultParam) {
            this.result = resultParam;
        }
    }
}





