package net.sealing99.numericalCompution.array;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Matrix implements Iterable<Double> {
    private List<Double> data;
    private int rows;
    private int columns;

    private Matrix(List<Double> data, int rows, int columns) {
        if (data.size() != rows * columns) {
            throw new IllegalArgumentException();
        }
        this.data = new ArrayList<>(data);
        this.rows = rows;
        this.columns = columns;
    }

    private Matrix(double[] data, int rows, int columns) {
        if (data.length != rows * columns) {
            throw new IllegalArgumentException("Invalid data size");
        }
        ArrayList<Double> list = new ArrayList<>();
        for (double a : data) {
            list.add(a);
        }
        this.data = list;
        this.rows = rows;
        this.columns = columns;
    }

    public double get(int row, int column) {
        int index = flattenIndex(row, column);
        return data.get(index);
    }

    public NumericalArray getRow(int row) {
        if (row < 0 || row >= rows) {
            throw new IndexOutOfBoundsException("Row index out of bounds: " + row);
        }

        NumericalArray result = NumericalArray.zeroes(columns);

        for (int column = 0; column < columns; column++) {
            int index = (column * rows) + row;
            result.set(column, data.get(index));
        }

        return result;
    }

    public NumericalArray getColumn(int column) {
        if (column < 0 || column >= columns) {
            throw new IndexOutOfBoundsException("Column index out of bounds: " + column);
        }

        NumericalArray result = NumericalArray.zeroes(rows);
        int start = column * rows;

        for (int row = 0; row < rows; row++) {
            int index = start + row;
            result.set(row, data.get(index));
        }

        return result;
    }

    public void set(int row, int column, Double val) {
        int index = flattenIndex(row, column);
        this.data.set(index, val);
    }

    public Matrix add(Matrix matrix) {
        if (this.rows != matrix.rows || this.columns != matrix.columns) {
            throw new IllegalArgumentException("Invalid matrices size");
        }

        List<Double> data = matrix.data;

        if (this.data.size() != data.size()) {
            throw new IllegalArgumentException("Invalid matrices size");
        }

        Matrix newMatrix = Matrix.zeroes(columns, rows);

        for (int i = 0; i < data.size(); i++) {
            Double val1 = this.data.get(i);
            Double val2 = data.get(i);
            Double val3 = val1 + val2;
            newMatrix.data.set(i, val3);
        }

        return newMatrix;
    }

    public Matrix subtract(Matrix matrix) {
        if (this.rows != matrix.rows || this.columns != matrix.columns) {
            throw new IllegalArgumentException("Invalid matrices size");
        }

        List<Double> data = matrix.data;

        if (this.data.size() != data.size()) {
            throw new IllegalArgumentException("Invalid matrices size");
        }

        Matrix newMatrix = Matrix.zeroes(rows, columns);

        for (int i = 0; i < data.size(); i++) {
            Double val1 = this.data.get(i);
            Double val2 = data.get(i);
            Double val3 = val1 - val2;
            newMatrix.data.set(i, val3);
        }

        return newMatrix;
    }

    public Matrix add(double value) {
        Matrix newMatrix = Matrix.zeroes(rows, columns);

        for (int i = 0; i < data.size(); i++) {
            Double val1 = this.data.get(i);
            Double val2 = val1 + value;
            newMatrix.data.set(i, val2);
        }

        return newMatrix;
    }

    public Matrix subtract(double value) {
        Matrix newMatrix = Matrix.zeroes(rows, columns);

        for (int i = 0; i < data.size(); i++) {
            Double val1 = this.data.get(i);
            Double val2 = val1 - value;
            newMatrix.data.set(i, val2);
        }

        return newMatrix;
    }

    public Matrix multiply(Matrix matrix) {
        if (columns != matrix.rows) {
            throw new IllegalArgumentException("Invalid matrices size");
        }

        Matrix newMatrix = Matrix.zeroes(rows, matrix.columns);

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < matrix.columns; j++) {
                double dot = getRow(i).dot(matrix.getColumn(j));
                newMatrix.set(i, j, dot);
            }
        }

        return newMatrix;
    }

    public Matrix dot(Matrix matrix) {
        return multiply(matrix);
    }

    public int[] getSize() {
        return new int[]{rows, columns};
    }

    @Deprecated
    public List<Double> getData() {
        return data;
    }

    public void resize(int rows, int columns, @NotNull List<Double> data) {
        this.data = data;
        this.rows = rows;
        this.columns = columns;
    }

    @Deprecated
    public void resize(int rows, int columns, boolean crop) {
        if (this.rows < rows || this.columns < columns) {
            if (!crop) {
                throw new IllegalArgumentException();
            } else {
                this.rows = rows;
                this.columns = columns;
            }
        }
        List<Double> newData = new ArrayList<>(columns * rows);
        for (int i = 0; i < columns; i++) {
            for (int j = 0; j < rows; j++) {
                int newIndex = (columns * j) + i;
                int oldIndex = flattenIndex(i, j);
                Double oldVal;
                try {
                    oldVal = this.data.get(oldIndex);
                } catch (IndexOutOfBoundsException _) {
                    oldVal = 0.0;
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
                newData.set(newIndex, oldVal);
            }
        }
        this.data = newData;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("Matrix(\n    shape={" +
                rows + ", " + columns + "}" +
                ",\n    data=[\n");

        for (int i = 0; i < rows; i++) {
            result.append("        [");
            for (int j = 0; j < columns; j++) {
                result.append(get(i, j));
                if (j != columns - 1) {
                    result.append(", ");
                }
            }
            if (i == rows - 1) {
                result.append("]\n");
            } else {
                result.append("],\n");
            }
        }

        result.append("    ]\n)");
        return result.toString();
    }

    public String toStringPreview() {
        StringBuilder result = new StringBuilder("Matrix(\n    shape={" +
                rows + ", " + columns + "}" +
                ",\n    data=[\n");

        boolean compactRows = rows > 7;
        boolean compactColumns = columns > 7;

        if (compactRows) {
            if (compactColumns) {
                for (int row = 0; row < 3; row++) {
                    result.append("        [");
                    for (int column = 0; column < 3; column++) {
                        result.append(get(row, column));
                        if (column == 2) {
                            result.append("  ...  ");
                        } else {
                            result.append(", ");
                        }
                    }

                    for (int column = columns - 3; column < columns; column++) {
                        result.append(get(row, column));
                        if (column != columns - 1) {
                            result.append(", ");
                        }
                    }

                    if (row == rows - 1) {
                        result.append("]\n");
                    } else {
                        result.append("],\n");
                    }
                }

                result.append("          :     :     :          :     :     :\n");

                for (int row = rows - 3; row < rows; row++) {
                    result.append("        [");
                    for (int column = 0; column < 3; column++) {
                        result.append(get(row, column));
                        if (column == 2) {
                            result.append("  ...  ");
                        } else {
                            result.append(", ");
                        }
                    }

                    for (int column = columns - 3; column < columns; column++) {
                        result.append(get(row, column));
                        if (column != columns - 1) {
                            result.append(", ");
                        }
                    }

                    if (row == rows - 1) {
                        result.append("]\n");
                    } else {
                        result.append("],\n");
                    }
                }
            } else {
                for (int row = 0; row < 3; row++) {
                    result.append("        [");
                    for (int column = 0; column < columns; column++) {
                        result.append(get(row, column));
                        if (column != columns - 1) {
                            result.append(", ");
                        }
                    }
                    if (row == rows - 1) {
                        result.append("]\n");
                    } else {
                        result.append("],\n");
                    }
                }

                result.append("     ");
                for (int i = 0; i < columns; i++) {
                    result.append("     :");
                }
                result.append("\n");

                for (int row = rows - 3; row < rows; row++) {
                    result.append("        [");
                    for (int column = 0; column < columns; column++) {
                        result.append(get(row, column));
                        if (column != columns - 1) {
                            result.append(", ");
                        }
                    }
                    if (row == rows - 1) {
                        result.append("]\n");
                    } else {
                        result.append("],\n");
                    }
                }
            }
        } else {
            if (compactColumns) {
                for (int row = 0; row < rows; row++) {
                    result.append("        [");
                    for (int column = 0; column < 3; column++) {
                        result.append(get(row, column));
                        if (column == 2) {
                            result.append("  ...  ");
                        } else {
                            result.append(", ");
                        }
                    }

                    for (int column = columns - 3; column < columns; column++) {
                        result.append(get(row, column));
                        if (column != columns - 1) {
                            result.append(", ");
                        }
                    }

                    if (row == rows - 1) {
                        result.append("]\n");
                    } else {
                        result.append("],\n");
                    }
                }
            } else {
                for (int i = 0; i < rows; i++) {
                    result.append("        [");
                    for (int j = 0; j < columns; j++) {
                        result.append(get(i, j));
                        if (j != columns - 1) {
                            result.append(", ");
                        }
                    }
                    if (i == rows - 1) {
                        result.append("]\n");
                    } else {
                        result.append("],\n");
                    }
                }
            }
        }

        result.append("    ]\n)");
        return result.toString();
    }

    private int flattenIndex(int row, int column) {
        if (row < 0 || row >= rows || column < 0 || column >= columns) {
            throw new IndexOutOfBoundsException(
                    "Matrix index out of bounds: (" + row + ", " + column + ")");
        }
        return (rows * column) + row;
    }

    public static @NotNull Matrix fromData(@NotNull List<Double> data, int rows, int columns) {
        return new Matrix(data, rows, columns);
    }

    public static @NotNull Matrix fromData(double @NotNull [] data, int rows, int columns) {
        return new Matrix(data, rows, columns);
    }

    public static @NotNull Matrix zeroes(int rows, int columns) {
        int size = rows * columns;
        double[] values = new double[size];
        return Matrix.fromData(values, rows, columns);
    }

    @Deprecated
    @Override
    public @NotNull Iterator<Double> iterator() {
        return this.data.iterator();
    }
}
