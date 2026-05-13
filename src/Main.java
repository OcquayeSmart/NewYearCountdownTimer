import java.awt.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args)throws InterruptedException{
        int number;
        Scanner s = new Scanner(System.in);
        System.out.println("****Welcome to Smart Junior simple code****");
        System.out.print("How much longer to New Year's Eve (in seconds): ");
        number = s.nextInt();
        for(int i = number; i >= 1; i--){
            System.out.print("\r" + i);
            if(i == number/2){System.out.println(" almost done");}
            if(i == 1){System.out.println(" almost...");}
            Thread.sleep(1000);
            System.out.flush();
        }
        Toolkit.getDefaultToolkit().beep();
        System.out.println("\nHappy New Year🥳");
    }
}
