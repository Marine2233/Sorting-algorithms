package sorts;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class SelectionSort {
    public static void main(String[] args) {
        ArrayList<Book>books = new ArrayList<>(Arrays.asList(
                new Book("Игорь", LocalDate.of(2020,4,18),"book1"),
                new Book("Матвей", LocalDate.of(2000,1,22),"book2"),
                new Book("Авдей", LocalDate.of(1992,6,8),"book3"),
                new Book("Альберт", LocalDate.of(1975,10,1),"book4")
        ));

        SelectionSort.selectionSort(books,Comparator.comparing(Book::getYear));
        books.forEach(System.out::println);
    }

    public static void sort(int[]arr){

        for (int i = 0; i < arr.length - 1; i++){
            int min = i;
            for (int j = i + 1; j < arr.length ; j++) {
                if (arr[j] < arr[min]){
                    min = j;
                }
            }
            if (min != i){
                int updateMin = arr[i];
                arr[i] = arr[min];
                arr[min] = updateMin;
            }
        }
    }

    public static <T>void selectionSort(ArrayList<T> arrayList, Comparator<T>comparator){
        for (int i = 0; i < arrayList.size() -1; i++) {
            T min = arrayList.get(i);
            for (int k = i + 1; k < arrayList.size(); k++) {
                if (comparator.compare(arrayList.get(k), min) < 0) {
                    min = arrayList.get(k);
                }
            }
        }
    }
}
