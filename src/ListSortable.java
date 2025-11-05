import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// E extends Comparable<E> ==> các obj có thể ss
public class ListSortable<E extends Comparable<? super E>> {
    private List<E> list;

    public ListSortable(List<E> list) {
        this.list = list;
    }

    public void print() {
        //
        Collections.sort(list);
        for (E k : list) {
            System.out.println(k);
        }
    }
}
