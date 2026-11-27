package net.sealing99.numericalCompution.stat;

import net.sealing99.numericalCompution.array.NumericalArray;
import net.sealing99.numericalCompution.utility.Functions;
import org.jetbrains.annotations.NotNull;

import java.util.*;

public class ArrayStatistic implements Iterable<Double> {
    private final NumericalArray array;
    private final boolean isEmpty;

    private final int size;
    private ArrayStatistic sort = null;
    private Double mean = null;
    private Double median = null;
    private Set<Double> modes = null;
    private Double mode = null;
    private Double q0 = null;
    private Double q1 = null;
    private Double q3 = null;
    private Double q4 = null;
    private List<Double> q = null;
    private List<Double> unique = null;
    private List<Double> deviations = null;
    private List<Double> deviationsSquared = null;
    private Double stdev = null;
    private NumericalArray softmax = null;

    public ArrayStatistic(NumericalArray array) {
        this.array = array;
        this.isEmpty = array == null || array.isEmpty();
        if (isEmpty) {
            this.size = -1;
        } else {
            this.size = array.size();
        }
    }

    public int size() {
        return size;
    }

    public NumericalArray sort() {
        if (isEmpty) return null;
        return array.sort();
    }

    public Double mean() {
        if (mean != null) {
            return mean;
        }

        if (isEmpty) return null;

        double sum = Functions.sum(array);
        mean = sum / size;
        return mean;
    }

    public Double median() {
        if (median != null) {
            return median;
        }

        if (isEmpty) return null;

        if (size % 2 == 1) {
            int index = (size / 2) - 1;
            median = sort().get(index);
        } else {
            int index1 = size / 2;
            int index2 = (size / 2) - 1;
            double sum = sort().get(index1) + sort().get(index2);
            median = sum / 2;
        }

        return median;
    }

    public Set<Double> modes() {
        if (modes != null) {
            return modes;
        }

        if (isEmpty) return null;

        Map<Double, Integer> frequencies = new HashMap<>();
        List<Double> unique = uniqueSort();

        for (Double val : unique) {
            if (frequencies.containsKey(val)) {
                frequencies.put(val, frequencies.get(val) + 1);
            } else {
                frequencies.put(val, 1);
            }
        }

        int maxFreq = Collections.max(frequencies.values());

        List<Double> maxValues = frequencies.entrySet().stream()
                .filter(entry -> Objects.equals(entry.getValue(), maxFreq))
                .map(Map.Entry::getKey)
                .toList();

        modes = new HashSet<>(maxValues);

        return modes;
    }

    public double mode() {
        if (mode != null) {
            return mode;
        }

        double sum = 0.0;
        Set<Double> modes = modes();

        for (double val : modes) {
            sum += val;
        }

        mode = sum / modes.size();

        return mode;
    }

    public Double q0() {
        if (q0 != null) {
            return q0;
        }

        if (isEmpty) return null;

        q0 = sort().get(0);

        return q0;
    }

    public Double q1() {
        if (q1 != null) {
            return q1;
        }

        if (isEmpty) return null;

        if (size <= 5) q1 = 0.0;
        else q1 = sort().get(Math.round(size() / 4.0f));

        return q1;
    }

    public Double q2() {
        return median();
    }

    public Double q3() {
        if (q3 != null) {
            return q3;
        }

        if (isEmpty) return null;

        if (size <= 5) q3 = 0.0;
        else q3 = sort().get(Math.round((3 * size) / 4.0f));

        return q3;
    }


    public Double q4() {
        if (q4 != null) {
            return q4;
        }

        if (isEmpty) return null;

        q4 = sort().get(size - 1);

        return q4;
    }

    public List<Double> q() {
        if (q != null) {
            return q;
        }

        q = List.of(q0(), q1(), q2(), q3(), q4());

        return q;
    }

    public List<Double> uniqueSort() {
        if (this.unique != null) {
            return this.unique;
        }

        List<Double> sorted = array.sort().toList();
        this.unique = new ArrayList<>(size());

        for (int i = 0; i < size; i++) {
            Double val = sorted.get(i);
            if (!this.unique.contains(val)) {
                this.unique.add(val);
            }
        }

        return this.unique;
    }

    public List<Double> deviationsSort() {
        if (deviations != null) {
            return deviations;
        }

        deviations = new ArrayList<>(Collections.nCopies(size(), 0.0));
        NumericalArray sort = sort();

        for (int i = 0; i < size(); i++) {
            double val = sort.get(i);
            deviations.set(i, val - mean);
        }

        return deviations;
    }

    public List<Double> deviationsSquared() {
        if (deviationsSquared != null) {
            return deviationsSquared;
        }

        deviationsSquared = new ArrayList<>(Collections.nCopies(size(), 0.0));
        List<Double> dev = deviationsSort();

        for (int i = 0; i < size(); i++) {
            double val = dev.get(i);
            deviationsSquared.set(i, val * val);
        }

        return deviationsSquared;
    }

    public Double stdev() {
        if (stdev != null) {
            return stdev;
        }

        double sumDev = 0.0;
        List<Double> devSq = deviationsSquared();

        for (double val : devSq) {
            sumDev += val;
        }

        double variance = sumDev / size();
        stdev = Math.sqrt(variance);

        return stdev;
    }

    public NumericalArray softmax() {
        if (softmax != null) {
            return softmax;
        }

        this.softmax = NumericalArray.zeroes(size());
        double expSum = Functions.expSum(array);

        for (int i = 0; i < size(); i++) {
            double val = array.get(i);
            double exp = Functions.exp(val);
            softmax.set(i, exp / expSum);
        }

        return softmax;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("ArrayStatistic(\n");

        result.append("    size=");
        result.append(size());
        result.append(",\n    data=[");
        for (int i = 0; i < size; i++) {
            result.append(array.get(i));
            if (i != size() - 1) {
                result.append(", ");
            }
        }
        result.append("],\n\n");

        result.append("    mean=");
        result.append(mean());
        result.append(",\n");

        result.append("    median=");
        result.append(median());
        result.append(",\n");

        result.append("    mode=");
        result.append(mode());
        result.append(",\n");

        result.append("    q0=");
        result.append(q0());
        result.append(", q1=");
        result.append(q1());
        result.append(", q2=");
        result.append(q2());
        result.append(", q3=");
        result.append(q3());
        result.append(", q4=");
        result.append(q4());
        result.append(",\n");

        result.append("    stdev=");
        result.append(stdev());
        result.append(",\n");

        result.append("    softmax=");
        result.append(softmax().toStringRaw());
        result.append("\n");

        result.append(")");

        return result.toString();
    }

    @Override
    public @NotNull Iterator<Double> iterator() {
        return array.iterator();
    }
}
