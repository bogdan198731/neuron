package org.example;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Data
public class Neuron {
    double[] weights;
    double bias;
    double output;
    double error;
    private static final Random RANDOM = new Random(42);


    //    public Neuron(List<Double> weights) {
//        this.weights = weights;
//        bias = 0.0;
//    }
    public Neuron (int weightsNumber) {
        weights = new double[weightsNumber];
        for(int j=0; j<weightsNumber; j++) {
            weights[j]=(RANDOM.nextGaussian() * Math.sqrt(2.0 / weightsNumber));
        }
        bias = 0.0;
       output = 0.0;
    }

    public double[] getWeights() {
        return weights;
    }

    public void show() {
        System.out.println("Neuron weight :" + weights + " bias :" + bias);
    }
}
