package sorts;
import java.util.ArrayList;
import java.util.Arrays;

public class InsertionSort {
    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>(Arrays.asList(
                new Student(4.2,"7-A","Nik"),
                new Student(4.8,"7-A","Ann"),
                new Student(3.8,"10-A","Tim")));

        InsertionSort.sort(students);

        students.forEach(System.out::println);

    }
    /**
     * @param array
     * принцип сравнения текущего элемента с предыдущим */
    public static void sort(int[]array){
        int i = 0;
      while (i < array.length){
          if (i == 0 || array[i] >= array[i-1]){
              i++;
          }else {
              int temp = array[i];
              array[i] = array[i - 1];
              array[i - 1] = temp;
              i--;
          }
      }
    }
/**@param <T>
 * @param list
 */
    public static  <T extends  Comparable<T>>void sort(ArrayList<T>list) {
        int i = 0;
        while (i < list.size()) {
            if (i == 0 || list.get(i).compareTo(list.get(i - 1)) >= 0)
                i++;
            else {
                T temp = list.get(i);
                list.set(i, list.get(i - 1));
                list.set(i - 1, temp);
            }
        }
    }
}
