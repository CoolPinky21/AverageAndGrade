 /*
  Ashley Palmer
June 2025
Chapter 5
*/
import java.util.*;
public class AverageAndGrade{
   static Scanner scanner = new Scanner (System.in);
   public static double calcAverage(int score1, int score2, int score3, int score4, int score5){
   //calculate the average
      double average = ((double)score1 + score2 + score3 + score4 +score5)/5;
      return average;
   }
   public static String determineGrade(double grade){
   //get grade based on score
      if (grade > 89)
         return "A";
      else if (grade > 79)
         return "B";
      else if (grade > 69)
         return "C";
      else if (grade > 59)
         return "D";
      else
         return "F";
   }
   public static void main(String[] args){
   //declare the grade variable
      String grade;
      //ask for the grades and determine the letter grade
      System.out.print("Enter the first Score: ");
      int score1 = scanner.nextInt();
      grade = determineGrade(score1);
      System.out.println("Grade of first score: " + grade);
      System.out.print("Enter the second Score: ");
      int score2 = scanner.nextInt();
      grade = determineGrade(score2);
      System.out.println("Grade of second score: " + grade);
      System.out.print("Enter the third Score: ");
      int score3 = scanner.nextInt();
      grade = determineGrade(score3);
      System.out.println("Grade of third: " + grade);
      System.out.print("Enter the fourth Score: ");
      int score4 = scanner.nextInt();
      grade = determineGrade(score4);
      System.out.println("Grade of fourth Score: " + grade);
      System.out.print("Enter the fifth Score: ");
      int score5 = scanner.nextInt();
      grade = determineGrade(score5);
      System.out.println("Grade of fifth Score: " + grade);
      //determine average and print
      double average = calcAverage(score1, score2, score3, score4, score5);
      System.out.println("The grade average is: " + average);
      grade = determineGrade(average);
      System.out.println("Grade of average Score: " + grade);
      scanner.close();
      
   }

   
}