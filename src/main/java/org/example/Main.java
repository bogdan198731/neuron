package org.example;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    private static final String TRAIN_FILE = "C:/Users/bogda/PycharmProjects/date/mnist_train.csv";
    private static final String TEST_FILE = "C:/Users/bogda/PycharmProjects/date/mnist_test.csv";

    public static void main(String[] args) throws IOException {


        String[][] trainData = CsvHelper.readCsv(TRAIN_FILE);
        String[][] testData = CsvHelper.readCsv(TEST_FILE);

        printSummary("Train", trainData);
        printSummary("Test", testData);

        Neuron [] neuronHiddenLayer1 = new Neuron[128];
        for(int i=0; i<128; i++) {
            neuronHiddenLayer1[i] = new Neuron(784);
        }

        Neuron [] neuron = new Neuron[10];
        for(int i=0; i<10; i++) {
            neuron[i] = new Neuron(128);
        }

        Train train = new Train(neuron, neuronHiddenLayer1, trainData, testData, 0.1, 0.3);
        for (int i = 0; i < 10; i++) {
            train.step = (double) 1 /(i+4);
            train.step = 0.01;
            train.train();
            System.out.println("Training " + i + "  finished. Corect = " + (double)train.corect/600);

            train.corect = 0;
        }
        train.test();
    }

    private static void printSummary(String name, String[][] data) {
        System.out.println(name + ": " + data.length + " rows (including header), "
                + data[0].length + " columns");
        System.out.println("  header starts with: "
                + String.join(",", Arrays.copyOf(data[0], 5)) + ", ...");
        System.out.println("  first row label: " + data[1][0]);
    }
}
