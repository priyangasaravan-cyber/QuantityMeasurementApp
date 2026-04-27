package com.apps.quantitymeasurement;

public class QuantityMeasurementAppTest {
    public static void main(String[] args) {
        QuantityMeasurementApp.Feet f1 = new QuantityMeasurementApp.Feet(1.0);
        QuantityMeasurementApp.Feet f2 = new QuantityMeasurementApp.Feet(1.0);

        System.out.println(f1.equals(f2));
    }
}