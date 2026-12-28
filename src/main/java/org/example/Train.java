package org.example;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class Train {
    Neuron[] neuron = new Neuron[10];
    Neuron[] neuronHiddenLayer1;
    double[][] trainData;
    double[][] testData;
    double step;
    double step2;
    int corect;

    public Train(Neuron[] neuron, Neuron[] neuronHiddenLayer1, double[][] trainData, double[][] testData, double step, double step2) {
        this.neuron = neuron;
        this.neuronHiddenLayer1 = neuronHiddenLayer1;
        this.trainData = trainData;
        this.testData = testData;
        this.step = step;
        this.step2 = step2;
        corect = 0;
    }

    public void train() {
        System.out.println("Training...");
        for (int i = 1; i < trainData.length; i++) {
            //for (int i = 1; i < 5000; i++) {
            trainHidenLayer(i);
            trainNeuron();

            validate((int) trainData[i][0], step, i);
        }
    }

    private List<Double> trainHidenLayer(int row) {
        double[] list = new double[neuronHiddenLayer1.length];
        double output = 0.0;
        for (int i = 0; i < 128; i++) {
            list = neuronHiddenLayer1[i].weights;
            for (int j = 1; j < trainData[row].length - 1; j++) {
                output += (normalize(trainData[row][j], 255) * list[j - 1]);
            }
            output += (neuronHiddenLayer1[i].getBias());
            neuronHiddenLayer1[i].setOutput(relu(output));
            output = 0.0;
        }

        return null;
    }

    private List<Double> trainNeuron() {
        double[] list = new double[neuronHiddenLayer1.length];
        double output = 0.0;
        for (int i = 0; i < 10; i++) {
            list = neuron[i].weights;
            for (int j = 0; j < neuronHiddenLayer1.length; j++) {
                output += ((neuronHiddenLayer1[j].getOutput() * list[j]));
            }
            output += (neuron[i].getBias());
            neuron[i].setOutput(output);
            output = 0.0;
        }
        return null;
    }

    private void validate(int actual, double step, int row) {
        //    System.out.println("Validate, row = " + row);
        softmax();

        for (int i = 0; i < 10; i++) {
            if (i == actual) {
                neuron[i].setError(neuron[i].output - 1);
            } else {
                neuron[i].setError(neuron[i].output - 0);
            }
        }
        // hyden layer
        for (int i = 0; i < 128; i++) {
            double error = 0;
            error = 0;
            if (neuronHiddenLayer1[i].getOutput() > 0) {
                for (int k = 0; k < 10; k++) {
                    if (k == actual) {
                        error += (neuron[k].output - 1) * neuron[k].getWeights()[i];
                    } else {
                        error += (neuron[k].output) * neuron[k].getWeights()[i];
                    }
                }
                for (int j = 1; j < neuronHiddenLayer1[i].getWeights().length - 1; j++) {
                    neuronHiddenLayer1[i].getWeights()[j-1] = ( neuronHiddenLayer1[i].getWeights()[j - 1]- step * error * normalize(trainData[row][j], 255));

                }
                neuronHiddenLayer1[i].setBias(neuronHiddenLayer1[i].getBias() - step * error);
            }

        }
        //recalc neuron weights
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < neuron[i].weights.length; j++) {
                neuron[i].getWeights()[j] = neuron[i].getWeights()[j] - step * neuron[i].getError() * neuronHiddenLayer1[j].output;
            }
            neuron[i].setBias(neuron[i].getBias() - step * neuron[i].getError());
        }
        if (pred() == actual) {
            corect++;
        }
    }


    private double relu(double temp) {
        return Math.max(temp, 0.0);
    }

    private double normalize(double in, double normal) {
        if (in > 0)
            return in / normal;

        return in;
    }

    private int pred() {
        double max = 0;
        int pred = -1;
        for (int i = 0; i < 10; i++) {

            if (neuron[i].getOutput() > max) {
                max = neuron[i].getOutput();
                pred = i;
            }
        }
        return pred;
    }

    private void softmax() {
        double sum = 0;
        for (int i = 0; i < 10; i++) {
            neuron[i].setOutput(Math.pow(Math.E, neuron[i].getOutput()));
            sum += neuron[i].getOutput();
        }
        for (int i = 0; i < 10; i++) {
            neuron[i].setOutput(neuron[i].getOutput() / sum);
        }
    }

    public void test() {
        int ok = 0;
        for (int i = 1; i < testData.length; i++) {
            testHidenLayer(i);
            testNeuron();
            softmax();
            System.out.println("Prezis " + getResult() + " actual " + testData[i][0]);
            if (getResult() == (int) testData[i][0]) {
                ok++;
            }


        }
        System.out.println("OK procentaj = " + ((double) ok / (double) testData.length * 100));
    }

    private List<Double> testHidenLayer(int row) {
        double[] list = new double[neuronHiddenLayer1.length];
        double output = 0.0;
        for (int i = 0; i < 128; i++) {
            list = neuronHiddenLayer1[i].weights;
            for (int j = 1; j < testData[row].length - 1; j++) {
                output += (normalize(testData[row][j], 255) * list[j - 1]);
            }
            output += (neuronHiddenLayer1[i].getBias());
            neuronHiddenLayer1[i].setOutput(relu(output));
            output = 0.0;
        }

        return null;
    }

    private List<Double> testNeuron() {
        double[] list = new double[neuronHiddenLayer1.length];
        double output = 0.0;
        for (int i = 0; i < 10; i++) {
            list = neuron[i].weights;
            for (int j = 0; j < neuronHiddenLayer1.length; j++) {
                output += ((neuronHiddenLayer1[j].getOutput() * list[j]));
            }
            output += (neuron[i].getBias());
            neuron[i].setOutput(output);
            output = 0.0;
        }
        return null;
    }

    private int getResult() {
        int result = 0;
        double max = 0.0;
        for (int i = 0; i < 10; i++) {
            if (neuron[i].output > max) {
                max = neuron[i].output;
                result = i;
            }
            ;
        }
        return result;
    }
}
