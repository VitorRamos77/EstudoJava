import java.util.Scanner;

public class Par{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num;
        num = sc.nextInt();

        if(num % 2 == 0){
            System.out.println("O numero " + num + " eh par.");
        }
        else{
            System.out.println("O numero " + num + " eh impar.");
        }
        sc.close();
    }
}