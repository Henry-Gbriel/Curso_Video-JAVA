package OitavaAula;

import java.util.Arrays;

public class VetorFor {
    public static void main(String[] args) {
        double[] v = {3.5, 5.4, 7.8, 10.21, 43.78};

        Arrays.sort(v);

        for (double v2 : v) {
            System.out.format("%s \n", v2);
        }
    }
}
