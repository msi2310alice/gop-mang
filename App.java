import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập kích thước mảng 1: ");
        int size1 = scanner.nextInt();
        System.out.print("Nhập kích thước mảng 2: ");
        int size2 = scanner.nextInt();
        

        int[] array1 = new int[size1];
        int[] array2 = new int[size2];
        int[] array3 = new int[size1 + size2];

        System.out.println("Mang 1: ");
        for (int i = 0; i < array1.length; i++){
            System.out.print("Nhap phan tu thu " + (i+1) + ": ");
            array1[i] = scanner.nextInt();
        }
        System.out.println("Mang 2: ");
        for (int i = 0; i < array2.length; i++){
            System.out.print("Nhap phan tu thu " + (i+1) + ": ");
            array2[i] = scanner.nextInt();
        }
        for (int i = 0; i < array1.length; i++){
            array3[i] = array1[i];
        }
        for (int i = array1.length; i < array3.length; i++){
            array3[i] = array2[i-array1.length];
        }
        for (int i = 0; i < array3.length; i++){
            System.out.printf("%-5d",array3[i]);
        }
        scanner.close();
    }
    
}
