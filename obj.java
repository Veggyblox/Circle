import java.util.Arrays;

class Dataset {
    private double[] data;
    private int dataSize;
    private double sum;

    public Dataset() {
        data = new double[100];
        dataSize = 0;
        sum = 0;  
    }

    public void add(double value) {
        if (dataSize == data.length) {
            System.out.println("Dataset is full!");
            return;
        }
        data[dataSize] = value;
        dataSize++;
        sum += value;
    }

    public double getAverage() {
        return (dataSize == 0 ? 0 : sum / dataSize);
    }

    public double getStandardDeviation() {
        if (dataSize == 0) return 0;

        double mean = getAverage();
        double sumOfSquares = 0.0;

        for (int i = 0; i < dataSize; i++) {
            double diff = data[i] - mean;
            sumOfSquares += diff * diff;
        }
        return Math.sqrt(sumOfSquares / dataSize);
    }

    public static double calculateAverage(Dataset[] datasets) {
        double total = 0.0;
        for (Dataset ds : datasets) {
            total += ds.getAverage();
        }
        return total / datasets.length;
    }

    @Override
    public String toString() {
        return "Dataset{" + "data=" + Arrays.toString(data) + ", dataSize=" + dataSize + ", sum=" + sum + '}';
    }
}

public class obj {
    public static void main(String[] args) {
        Dataset dataset = new Dataset();
        dataset.add(10.0);
        dataset.add(3.7);
        dataset.add(4.5);
        System.out.println("Standard Deviation: " + dataset.getStandardDeviation());

        Dataset d1 = new Dataset();
        d1.add(20.0);
        d1.add(30.0);
        d1.add(40.0);
    }
}