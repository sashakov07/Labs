
class MaxThread extends Thread {
    private int[] row;
    private int max;

    public MaxThread(int[] row) {
        this.row = row;
        max = row[0];
    }

    public void run() {
        for (int i = 0; i < row.length; i++) {
            if (row[i] > max) {
                max = row[i];
            }
        }
    }

    public int getMax() {
        return max;
    }
}

class Main2 {
    public static void main(String[] args) {
        int[][] matrix = {
                {5, 3, 9},
                {12, 7, 1},
                {4, 15, 8}
        };

        MaxThread[] threads = new MaxThread[matrix.length];

        for (int i = 0; i < matrix.length; i++) {
            threads[i] = new MaxThread(matrix[i]);
            threads[i].start();
        }

        int max = Integer.MIN_VALUE;

        for (int i = 0; i < threads.length; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }

            if (threads[i].getMax() > max) {
                max = threads[i].getMax();
            }
        }

        System.out.println("Максимальный элемент: " + max);
    }
}