import java.util.HashSet;

public class duplicate_hashset {
    public static void main(String[] args) {
        int[] ids={101, 205, 301, 205, 405, 101, 501};

        HashSet<Integer> set=new HashSet<>();
        HashSet<Integer> duplicate=new HashSet<>();

         for (int id : ids) {
            if (!set.add(id)) {
                duplicate.add(id);
            }
        }
        System.out.println("Duplicates :"+duplicate);
    }
    
}
