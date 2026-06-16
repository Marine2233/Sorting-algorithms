package sorts;

import java.util.Random;

public class ComparingSorts {
    public static void main(String[] args) {

        int[] arr = new Random().ints(10000,0,1000).toArray();

        long start = System.currentTimeMillis();
        InsertionSort.sort(arr);
        int end = (int) (System.currentTimeMillis() - start);
        System.out.println("инсерт "+end);
        System.out.println();

        start = System.currentTimeMillis();
        SelectionSort.sort(arr);
        end = (int) (System.currentTimeMillis() - start);
        System.out.println("селект "+end);
        System.out.println();



        start = System.currentTimeMillis();
        BubbleSort.bubbleSort(arr);
        end = (int) (System.currentTimeMillis() - start);
        System.out.println("бабл "+end);


    }
}
