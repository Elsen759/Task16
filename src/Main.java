import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        int[] arr = new int[]{22, 32, 11, 44, 73, 0, 98, 54, 2, 88};

        //Task1 10 ölçülu array yaratçelementleri ekrana çap et
        for (int j : arr) {
            System.out.print(j + " ");
        }
        System.out.println();

        //Task2 Arrayin butun elementlerinin cemini ve ededi ortasini tap
        int count = 0 ;
        for (int i=0;i<arr.length;i++){
            count+=arr[i];
        }
        System.out.print("Arrayin orta qiymeti - "+(double)count/arr.length);
        System.out.println();

        //Task3 Arrayin nece tek,nece cut elementi oldugunu tap
        int singleCount = 0;
        int pairCaunt = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0 ){
                continue;
            }
            else if (arr[i]%2 == 1){
                singleCount++;
            }
            else {
                pairCaunt++;
            }
        }
        System.out.print("Tek elementlerin sayi:"+singleCount+"\nCut elementlerin sayi:"+pairCaunt+"\n");

        //Task4 Arrayin en boyuk ve en kicik elementini tapin
        int maxNumber = 0;
        int minNumber = 0;

        for (int i = 0; i < arr.length; i++) {
            if (maxNumber < arr[i]){
                maxNumber=arr[i];
            }
        }

        for (int i = 0; i < arr.length; i++) {
            if (minNumber > arr[i]){
                minNumber=arr[i];
            }
        }
        System.out.println("En boyuk eded - "+maxNumber);
        System.out.print("En kicik eded - "+minNumber+"\n");

        //Task5 Arrayin elementlerini sondan evvele dogru cap et
        for (int i = arr.length-1; i >0 ; i--) {
            System.out.print(arr[i]+" ");
        }

        //Task6 Istifadeci eded daxil edir.Bu eded arraydedirse indeksini ,yoxdursa "Tapilmadi" yazin.
        Scanner scanner = new Scanner(System.in);
        boolean change = false;
        System.out.print("Ededi daxil edin:");

        if (scanner.hasNextInt()) {
            int number = scanner.nextInt();

            for (int i = 0; i < arr.length; i++) {
                if (arr[i] == number) {
                    System.out.println("Daxxil etdiyiniz " + number + " ededi arrayde " + i + " indeksi altinda saxlanilir");
                    change = true;
                }
            }
            if (change == false) {
                System.out.print("Daxil etdiyiniz eded arrayde yoxdur!");
            }
        } else {
            System.out.println("Daxil etdiyiniz simvol serte uygun deyil!!");
        }

    }
}