package net.sealing99.numericalCompution.utility;

import net.sealing99.numericalCompution.array.Matrix;
import net.sealing99.numericalCompution.array.NumericalArray;

public final class Functions {
    public static NumericalArray softmax(NumericalArray array) {
        NumericalArray result = NumericalArray.zeroes(array.size());
        double sum = 0.0;

        for (double val : array) {
            sum += exp(val);
        }

        for (int i = 0; i < array.size(); i++) {
            double val = array.get(i);
            result.set(i, exp(val) / sum);
        }

        return result;
    }

    public static double sum(NumericalArray array) {
        double result = 0.0;

        for (double val : array) {
            result += val;
        }

        return result;
    }

    public static double sum(Matrix matrix) {
        double result = 0.0;

        for (double val : matrix) {
            result += val;
        }

        return result;
    }

    public static double exp(double val) {
        return Math.exp(val);
    }

    public static NumericalArray exp(NumericalArray array) {
        NumericalArray result = NumericalArray.zeroes(array.size());

        for (int i = 0; i < array.size(); i++) {
            double val = array.get(i);
            double exp = exp(val);
            result.set(i, exp);
        }

        return result;
    }

    public static double expSum(NumericalArray array) {
        double sum = 0.0;

        for (double val : array) {
            sum += exp(val);
        }

        return sum;
    }
}
