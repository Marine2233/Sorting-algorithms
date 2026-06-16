package sorts;

import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {
        int[]arrays  = {360,-72,257,12,1,54,92,-91};
        BubbleSort.bubbleSort(arrays);
        Arrays.stream(arrays).forEach(System.out::println);
    }
    /** @param arrays
     * внешний цикл до конца
     * внутренний до предпоследнего -i с целью сократить итерацию
     * принцип сравнения 2-х элементов*/
    public static void bubbleSort(int[]arrays){
        for (int i = 0; i < arrays.length; i++) {
            for (int j = 0; j < arrays.length -1 -i; j++) {
                if (arrays[j] < arrays[j+1])continue;
                swap(arrays, j,j+1);
            }
        }
    }
/**@param arrays
 * @param current
 * @param to
 * метод меняет местами значения */
    private static void swap(int[]arrays,int current,int to){
        int temp = arrays[current];
        arrays[current] = arrays[to];
        arrays[to] = temp;
    }
}
