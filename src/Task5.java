import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class Task5 {
    public static void task5(){
        Queue<Integer> students = new LinkedList<>();
        Stack<Integer> samsas = new Stack<>();
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++){
            int q = sc.nextInt();
            students.add(q);
        }
        for (int i = 0; i < n; i++){
            int c = sc.nextInt();
            samsas.push(c);
        }
        int neto = 0;
        while(!students.isEmpty() && neto < students.size()){
            if (students.peek() == samsas.peek()){
                students.poll();
                samsas.pop();
                neto = 0;
            }
            else{
                int temp = students.poll();
                students.add(temp);
                neto++;
            }
        }
        System.out.println(students.size());
    }
}
