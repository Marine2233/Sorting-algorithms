package sorts;

import java.util.Arrays;

public class MergeSort {
    public static void main(String[] args) {
        int[]nums = {22,1,18,55,32,98,-7,126,-547};
        MergeSort.mergeSort(nums);
        Arrays.stream(nums).forEach(System.out::println);

    }
    /**@param array
     * метод делил массив рекурсивно на пополам до тех пор пока они не достигнут размера 0 или 1
     * параллельно копируя их под массивы
     * далее работает метод склеивания
     * */
    private static void mergeSort(int[]array){
        int middle = array.length / 2;
        if (array.length <= 1)return;

        int[]left = Arrays.copyOf(array,middle);
        int[]right = Arrays.copyOfRange(array,middle,array.length);

        mergeSort(left);
        mergeSort(right);
        merge(array,left,right);
    }
/**
 * @param array
 * @param l
 * @param r
 * внутри создаются переменные индексов всех массивов и при верном сравнении эл-в масс-в
 * собирается основной */
    private static void merge(int[] array,int[]l, int[]r){
        int iMerge = 0;
        int lI = 0;
        int rI = 0;

        while (lI < l.length && rI < r.length){
            if (l[lI] < r[rI]){
                array[iMerge++] = l[lI++];
            }else array[iMerge++] = r[rI++];
        }

        while (lI < l.length){
            array[iMerge++] = l[lI++];
        }
        while (rI < r.length){
            array[iMerge++] = r[rI++];
        }
    }
}