package sorts;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;


public class QuickSort {
    public static void main(String[] args) {
        ArrayList<Player>gamers = new ArrayList<>(
                Arrays.asList(new Player("A",1800),
                        new Player("B",800),
                        new Player("C",1600)));
        gamers.forEach(System.out::println);

        QuickSort quick = new QuickSort();
        quick.sort(gamers, 0, gamers.size()-1, Comparator.comparing(Player::getPoint));
        System.out.println();
        gamers.forEach(System.out::println);


    }

    public <T>void sort(ArrayList<T>list, int start, int end, Comparator<T> comparator){
        if (start > end)return;
        int pivot = partition(list,start,end,comparator);

        sort(list,start,pivot - 1,comparator);
        sort(list, pivot + 1, end ,comparator);
    }

    private <T>int partition(ArrayList<T>list, int start, int end,Comparator<T> comparator) {
        T pivot =  list.get(end);
        int min = start - 1;

        for (int i = start; i < end; i++){
            if (comparator.compare(list.get(i),pivot) < 0){
                min++;
                swap(list,min,i);
            }
        }
        swap(list,min+1,end);
        return min + 1;
    }

    private <T>void swap(ArrayList<T> list, int start, int end) {
        T tmp = list.get(start);
        list.set(start, list.get(end));
        list.set(end, tmp);
    }
}
