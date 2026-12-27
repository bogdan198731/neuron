package org.example;

import lombok.Data;

@Data
public class HelpData {
    int pred[];
    double[] vals1;

    HelpData (int[] pred, double[] vals1) {
        this.pred = pred;
        this.vals1 = vals1;
    }
}
