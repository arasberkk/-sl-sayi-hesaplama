import java.util.Scanner;
public class üslü_sayi_hesaplama {
    public static void main(String[] args) {
        int a,b;
        Scanner input = new Scanner(System.in);
        System.out.print("Üssü alınacak sayı :");
        a = input.nextInt();
        System.out.println("Üs olacak sayı :");
        b = input.nextInt();
        int total = 1 ;


        //3^4 = 3 * 3 * 3 * 3

        for(int i = 1; i <= b; i++){
            total *= a;
        }

        System.out.print("cevap :"+ total);

    }
}
