package net.sealing99.numericalCompution.array;

import net.sealing99.numericalCompution.stat.ArrayStatistic;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class NumericalArray implements Iterable<Double> {
    private final List<Double> data;
    private final int size;

    private NumericalArray(List<Double> data) {
        int size = data.size();
        this.data = new ArrayList<>(data);
        this.size = size;
    }

    private NumericalArray(double[] data) {
        int size = data.length;
        ArrayList<Double> list = new ArrayList<>();
        for (double a : data) {
            list.add(a);
        }
        this.data = list;
        this.size = size;
    }

    private NumericalArray(NumericalArray copy) {
        this.data = new ArrayList<>(copy.data);
        this.size = copy.size;
    }

    public double get(int index) {
        return data.get(index);
    }

    public void set(int index, Double val) {
        this.data.set(index, val);
    }

    public NumericalArray add(NumericalArray array) {
        if (this.size != array.size) {
            throw new IllegalArgumentException("Invalid array size");
        }

        List<Double> data = array.data;

        if (this.data.size() != data.size()) {
            throw new IllegalArgumentException("Invalid array size");
        }

        NumericalArray newArray = NumericalArray.zeroes(size);

        for (int i = 0; i < data.size(); i++) {
            Double val1 = this.data.get(i);
            Double val2 = data.get(i);
            Double val3 = val1 + val2;
            newArray.data.set(i, val3);
        }

        return newArray;
    }

    public NumericalArray subtract(NumericalArray array) {
        if (this.size != array.size) {
            throw new IllegalArgumentException("Invalid array size");
        }

        List<Double> data = array.data;

        if (this.data.size() != data.size()) {
            throw new IllegalArgumentException("Invalid array size");
        }

        NumericalArray newArray = NumericalArray.zeroes(size);

        for (int i = 0; i < data.size(); i++) {
            Double val1 = this.data.get(i);
            Double val2 = data.get(i);
            Double val3 = val1 - val2;
            newArray.data.set(i, val3);
        }

        return newArray;
    }

    public NumericalArray add(double value) {
        NumericalArray newArray = NumericalArray.zeroes(size);

        for (int i = 0; i < data.size(); i++) {
            Double val1 = this.data.get(i);
            Double val2 = val1 + value;
            newArray.data.set(i, val2);
        }

        return newArray;
    }

    public NumericalArray subtract(double value) {
        NumericalArray newArray = NumericalArray.zeroes(size);

        for (int i = 0; i < data.size(); i++) {
            Double val1 = this.data.get(i);
            Double val2 = val1 - value;
            newArray.data.set(i, val2);
        }

        return newArray;
    }

    public double dot(NumericalArray array) {
        if (array.size() != this.size()) {
            throw new IllegalArgumentException("Invalid array size");
        }

        double result = 0.0;

        for (int i = 0; i < size(); i++) {
            double val1 = this.get(i);
            double val2 = array.get(i);
            double val3 = val1 * val2;
            result += val3;
        }

        return result;
    }

    public NumericalArray T() {
        NumericalArray newArray = NumericalArray.zeroes(size);

        for (int i = 0; i < size(); i++) {
            int index = size() - i - 1;
            newArray.set(index, data.get(i));
        }

        return newArray;
    }

    public NumericalArray sort() {
        List<Double> list = new ArrayList<>(this.data);
        list.sort(null);
        return NumericalArray.fromData(list);
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return this.data.isEmpty() || this.size() == 0;
    }

    public List<Double> toList() {
        return new ArrayList<>(data);
    }

    public NumericalArray copy() {
        return new NumericalArray(this);
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("NumericalArray(\n    size=" +
                size +
                ",\n    data=[");

        for (int i = 0; i < size; i++) {
            result.append(get(i));
            if (i != size - 1) {
                result.append(", ");
            }
        }

        result.append("]\n)");
        return result.toString();
    }

    public String toStringPreview() {
        StringBuilder result = new StringBuilder("NumericalArray(\n    size=" +
                size +
                ",\n    data=[");

        if (size > 7) {
            for (int i = 0; i < 3; i++) {
                result.append(get(i));
                if (i != 2) {
                    result.append(", ");
                }
            }
            result.append("  ...  ");
            for (int i = size - 3; i < size; i++) {
                result.append(get(i));
                if (i != size - 1) {
                    result.append(", ");
                }
            }
        } else {
            for (int i = 0; i < size; i++) {
                result.append(get(i));
                if (i != size - 1) {
                    result.append(", ");
                }
            }
        }

        result.append("]\n)");
        return result.toString();
    }

    public String toStringRaw() {
        StringBuilder result = new StringBuilder("[");

        for (int i = 0; i < size; i++) {
            result.append(get(i));
            if (i != size - 1) {
                result.append(", ");
            }
        }

        result.append("]");
        return result.toString();
    }

    public ArrayStatistic statistics() {
        return new ArrayStatistic(this);
    }

    public static @NotNull NumericalArray fromData(@NotNull List<Double> data) {
        return new NumericalArray(data);
    }

    public static @NotNull NumericalArray fromData(double @NotNull [] data) {
        return new NumericalArray(data);
    }

    public static @NotNull NumericalArray zeroes(int size) {
        double[] values = new double[size];
        return NumericalArray.fromData(values);
    }

    @Override
    public @NotNull Iterator<Double> iterator() {
        return this.data.iterator();
    }
}
