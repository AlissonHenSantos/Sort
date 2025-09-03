import java.util.*;

public class ShellSort<T> extends ObservableSort<T> {

    public T[] sort(T array[], Comparator<T> comparator) {
    int n = array.length;

    for (int gap = n / 2; gap > 0; gap /= 2) {
        for (int i = gap; i < n; i++) {
            T key = array[i];
            int j = i;
            while (j >= gap && comparator.compare(array[j - gap], key) > 0) {
                array[j] = array[j - gap];
                j -= gap;
            }
            array[j] = key;
        }
    }
    return array;
    
}
 public T[] sort(T[] array){
        return sort(array, (a,b)->((Comparable<T>) a).compareTo(b));
    }
}