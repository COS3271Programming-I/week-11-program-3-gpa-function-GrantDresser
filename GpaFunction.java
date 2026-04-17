// GPA Function
// Grant Dresser
// 4/17/2026

import java.util.Scanner;

public class GpaFunction
{
    public static void main(String[] args)
    {
        try (Scanner input = new Scanner(System.in)) {
            int numCourses;

            while (true)
            {
                System.out.print("Enter the number of courses: ");
                if (input.hasNextInt())
                {
                    numCourses = input.nextInt();

                    if (numCourses > 0)
                    {
                        break;
                    }
                    else
                    {
                        System.out.println("Number of courses must be greater than 0.");
                    }
                }
                else
                {
                    System.out.println("Invalid input. Please enter a whole number.");
                    input.next();
                }
            }

            double[] grades = new double[numCourses];
            double[] credits = new double[numCourses];

            for (int i = 0; i < numCourses; i++)
            {
                while (true)
                {
                    System.out.print("Enter grade points for course " + (i + 1) + ": ");
                    if (input.hasNextDouble())
                    {
                        grades[i] = input.nextDouble();

                        if (grades[i] >= 0.0 && grades[i] <= 4.0)
                        {
                            break;
                        }
                        else
                        {
                            System.out.println("Grade points must be between 0.0 and 4.0.");
                        }
                    }
                    else
                    {
                        System.out.println("Invalid input. Please enter a number.");
                        input.next();
                    }
                }

                while (true)
                {
                    System.out.print("Enter credits for course " + (i + 1) + ": ");
                    if (input.hasNextDouble())
                    {
                        credits[i] = input.nextDouble();

                        if (credits[i] > 0)
                        {
                            break;
                        }
                        else
                        {
                            System.out.println("Credits must be greater than 0.");
                        }
                    }
                    else
                    {
                        System.out.println("Invalid input. Please enter a number.");
                        input.next();
                    }
                }
            }

            double gpa = computeGPA(grades, credits);
            System.out.printf("GPA: %.2f%n", gpa);
        }
    }

    public static double computeGPA(double[] grades, double[] credits)
    {
        double totalQualityPoints = 0;
        double totalCredits = 0;

        for (int i = 0; i < grades.length; i++)
        {
            totalQualityPoints += grades[i] * credits[i];
            totalCredits += credits[i];
        }

        return totalQualityPoints / totalCredits;
    }
}