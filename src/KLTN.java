// implements Comparable<KLTN<T, V>> để có thể ss
public class KLTN<T, V> implements Comparable<KLTN<T, V>> {
    private T student;
    private V instructor;
    private String name;

    public KLTN(T student, V instructor, String name) {
        this.instructor = instructor;
        this.student = student;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public int compareTo(KLTN<T, V> o) {
        return this.name.compareToIgnoreCase(o.name);
    }

    @Override
    public String toString() {
        return "KLTN(" + name + ", " + "Student: " + student + ", " + "Instructor: " + instructor + ")";
    }
}
