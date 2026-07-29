import java.util.Scanner;

public class ArrayNotas {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double[] notas = new double[5];
        double soma = 0;

        for(int i = 0; i < 5; i++){
            notas[i] = sc.nextDouble();
            soma += notas[i];
        }

        int count = 0;
         double media = soma/5;

         for(int i = 0; i < 5; i++){
            if(notas[i] > media){
                count++;
            }
         }
        
         System.out.println(count + " notas acima da media.");
         sc.close();
    }
}
