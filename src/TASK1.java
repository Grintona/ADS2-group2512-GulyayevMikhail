import java.util.ArrayList;
import java.util.Scanner;

public class TASK1 {
    public static void  task1(){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    ArrayList<ArrayList<Integer>> ar = new ArrayList<>();

        for(int i = 0 ; i < n ; i++ ){
        int d = sc.nextInt();
        ArrayList<Integer> line = new ArrayList<>();
        for (int j = 0; j < d; j++) {
            line.add(sc.nextInt());
        }
        ar.add(line);
    }
    int q = sc.nextInt();
        for(int i = 0; i < q; i ++){
        int x = sc.nextInt();
        int y = sc.nextInt();
        try {
            System.out.println(ar.get(x - 1).get(y - 1));
        } catch (Exception e) {
            System.out.println("ERROR!");
            }
        }
    }
}
