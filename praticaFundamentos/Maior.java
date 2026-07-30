import java.util.Scanner;

public class Maior {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        int maior = 0;

        int[] nums = new int[3];

        for(int i = 0; i < 3; i++){
            nums[i] = sc.nextInt();
            if(i == 0){
                maior = nums[i];
            }
            else{
                if( nums[i] > maior){
                    maior = nums[i];
                }
            }
        }
        System.out.println("O maior numero eh " + maior + ".");
        sc.close();
    }

}
