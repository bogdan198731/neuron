package org.example;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class Neuron {
    List<Double> weights;
    double bias;
    double output;
    double error;

//    public Neuron(List<Double> weights) {
//        this.weights = weights;
//        bias = 0.0;
//    }
    public Neuron (int weightsNumber) {
        weights = new ArrayList<>();
        for(int j=0; j<weightsNumber; j++) {
            weights.add(Math.random());
        }
        bias = 0.0;
       output = 0.0;
    }

    public List<Double> getWeights() {
        return weights;
    }

    public void show() {
        System.out.println("Neuron weight :" + weights + " bias :" + bias);
    }
}
