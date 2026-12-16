// creating an arrays

import java.util.*;

 public class CreatingAnArrays {
 
    public static void main(String[] args) {
        
        int marks[] = new int[100];

       Scanner sc = new Scanner(System.in);
      // int phy;
      // phy = sc.nextInt();

       marks[0] = sc.nextInt();
       marks[1] = sc.nextInt();
       marks[2] = sc.nextInt();

       System.out.println("phy : " + marks[0]);
       System.out.println("chem : " + marks[1]);
       System.out.println("math : " + marks[2]);

       marks[2] = 100;
       System.out.println("math : " + marks[2]);

       int percentages = (marks[0] + marks[1] + marks[2]) / 3;
       System.out.println("percentages : " + percentages + "%");
    }
 }
