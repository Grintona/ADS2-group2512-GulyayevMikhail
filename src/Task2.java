import java.util.ArrayList;
import java.util.Scanner;
public class Task2 {
    public static void task2(){
        Scanner sc = new Scanner(System.in);
        System.out.println("write size");
        int n = sc.nextInt();
        ArrayList<Integer> ar = new ArrayList<>();
        for(int i = 0 ; i < n; i ++){
            int q = sc.nextInt();
            ar.add(q);
        }
        int s = sc.nextInt();
        for(int i = 0; i < s; i++){
            String in = sc.next();
            if(in.equals("Insert")){
                System.out.println("insert");
                int x = sc.nextInt();
                int y = sc.nextInt();
                ar.add(x,y);
            } else if (in.equals("Delete")){
                System.out.println("delete");
                int x = sc.nextInt();
                ar.remove(x);
            }
        }
        System.out.println(ar);

    }
}
