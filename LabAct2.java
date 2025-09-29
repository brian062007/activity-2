/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package brian;
import java.util.Scanner;
import static java.lang.Math.*;
/**
 *
 * @author Student
 */
public class LabAct2 {
    public static void main(String[] args) {
         //problem 1
        Scanner input = new Scanner(System.in);
        System.out.println("Input an Angle in Degrees");
        int degrees = input.nextInt();
        double radians = Math.toRadians(degrees);

        System.out.println("Choose a Function");
        System.out.println("1:Sine               5:Inverse Sine");
        System.out.println("2:Cosine             6:Inverse Cosine");
        System.out.println("3:Tangent            7:Inverse Tangent");
        System.out.println("4:All function       8:All inverse function");
        int A = input.nextInt();

        if (A == 1) {
            System.out.println(sin(radians));
        } else if (A == 2) {
            System.out.println(cos(radians));
        } else if (A == 3) {

            System.out.println(tan(radians));
            if (degrees >= 90 && degrees <= 270) {
                System.out.println("Waring: Tangent may be undefined near 90 or 270.");
            }

        } else if (A == 4) {
            System.out.println(sin(radians));
            System.out.println(cos(radians));
            System.out.println(tan(radians));
            if (degrees >= 90 && degrees <= 270) {
                System.out.println("Waring: Tangent may be undefined near 90 or 270.");
            //Why do we need to convert angles from degrees to radians?
            //We convert degrees to radians because Java’s trigonometric methods require radians as input.
            //What makes tangent undefined at certain angles?
            //Tangent is undefined at angles where cosine equals zero, since division by zero is not possible.
            //How could you modify this program to also calculate reciprocal functions (cosecant, secant, cotangent)?
            //The program can be modified to calculate reciprocal functions by adding options for cosecant, secant, and cotangent, which are defined as the reciprocals of sine, cosine, and tangent, with checks for division by zero.
            }
       
        }

       
        //problem 2 
        System.out.println("Input an Angle in Degrees");
        int angle = input.nextInt();
        System.out.println(angle);
        String y = "sine";
        String x = "cosine";
        String z = "tangent";

        angle %= 360;
        if (angle < 0) {
            angle += 360;
        }
        if (angle == 0 || angle == 360) {
            System.out.println("Positive axis");
        } else if (angle == 90) {
            System.out.println("On the positive y-axis (90°), +, 0, undefined");
        } else if (angle == 180) {
            System.out.println("On the negative x-axis (180°), 0, -, 0");
        } else if (angle == 270) {
            System.out.println("On the negative y-axis (270°), -, 0, undefined");
        } else if (angle > 0 && angle < 90) {
            System.out.println("location: Quadrant 1");
            System.out.println(x + ":+");
            System.out.println(y + ":+");
            System.out.println(z + ":+");
        } else if (angle > 90 && angle < 180) {
            System.out.println("Location: Quadrant 2");
            System.out.println(x + ":-");
            System.out.println(y + ":+");
            System.out.println(z + ":-");
        } else if (angle > 180 && angle < 270) {
            System.out.println("Location: Quadrant 3");
            System.out.println(x + ":-");
            System.out.println(y + ":-");
            System.out.println(z + ":-");
        } else if (angle > 270 && angle < 360) {
            System.out.println("Location: Quadrant 4");
            System.out.println(x + ":+");
            System.out.println(y + ":-");
            System.out.println(z + ":-");
            //Why is it to normalize angles before determining their quadrant?
            //It is important to normalize angles before determining their quadrant.
            //How does the sign of trigonometric functions change across different quadrants?
            //Sine, cosine, tangent change sign depending on the quadrant sine is positive in I and II, cosine in i and IV and tangent in I and III.
            //What would happen if a user entered values that dont form a valid right triangle?
            //On the axes, some function are zero while others are undefined due to division by zero.
        }
        

        //problem 3   
        System.out.println("Which element do you know?");
        System.out.println("1:two sides");
        System.out.println("2:one side and one angle");
        int choice = input.nextInt();

        if (choice == 1) {
            System.out.println("what are the sides?");
            System.out.println("side a:");
            double a = input.nextDouble();
            System.out.println("side b:");
            double b = input.nextDouble();
            if (a <= 0 || b <= 0) {
                System.out.println("Error: Side lengths must be positive!");
                return;
            }
            double c = sqrt(a * a + b * b);
            double angleA = Math.toDegrees(Math.atan(a / b));
            double angleB = Math.toDegrees(Math.atan(b / a));
            double area = 0.5 * a * b;
            
            //output of choice1
            System.out.println("triangle information");
            System.out.println("side a:" + a);
            System.out.println("side b:" + b);
            System.out.println("side c:" + c);
            System.out.println("Angle A:" + angleA);
            System.out.println("Angle B:" + angleB);
            System.out.println("area:" + area);

        }  else if (choice == 2) {
            System.out.println("Enter the known side:");
            double a = input.nextDouble();
            if (a <= 0) { //the true is 0 to negative infinity
                System.out.println("Error: Side must be positive!");
                return;
            }

            System.out.println("Enter known angle:");
            double angleA = input.nextDouble();
            if (angleA <= 0 || angleA >= 90) { //the true is 0 to negative infinity || 91 to positive infinity
                System.out.println("Error: Angle must be between 0 and 90 degrees.");
                return;
            }
            double B = 90 - angleA;
            double C = 90;
            double c = a / sin(toRadians(angleA));
            double b = c / sin(toRadians(B));
            double area = 0.5 * a * b;
            //output of choice2
            System.out.println("triangle information");
            System.out.println("side a:" + a);
            System.out.println("side b:" + b);
            System.out.println("side c:" + c);
            System.out.println("Angle A:" + angleA);
            System.out.println("Angle B:" + B);
            System.out.println("Angle C:" + C);
            System.out.println("area:" + area);

        } else {
            System.out.println("Invalid choice. Please restart.");
            return;
            //Why must we validate that angles in a right triangle are less than 90°?
            //We must validate that angles in a right triangle are less than 90° because, by definition, a right triangle has exactly one 90° angle and the other two must each be acute (less than 90°).
            //How does your program handle the different cases of known values?
            //The program handles different cases of known values by checking the user’s input (such as two sides or one side and one angle) and applying the appropriate trigonometric formulas to compute the missing sides and angles.
            //What would happen if a user entered values that don't form a valid right triangle?
            //If a user entered values that don’t form a valid right triangle, the program would either produce incorrect results or run into mathematical errors (like square roots of negative numbers or division by zero), so input validation is needed to catch such cases.
        }
        
        
        //Problem 4
        System.out.println("Enter an angle in degree");
        double angleDeg = input.nextDouble();
        double angleRad = Math.toRadians(angleDeg);

        double sin = sin(angleRad);
        double cos = cos(angleRad);
        double tan = tan(angleRad);
        double sec = 1 / cos;
        double sin2 = sin(2 * angleRad);
        double tolerance = 1e-6;
        //Identity 1
        double lhs = pow(sin, 2) + Math.pow(cos, 2);
        double rhs = 1.0;
        //Identity 2
        double lhs2 = 1 + pow(tan, 2);
        double rhs2 = pow(sec, 2);
        //Identity 3
        double lhs3 = sin2;
        double rhs3 = 2 * sin * cos;

        if (abs(lhs - rhs) < tolerance) {
            System.out.println("The identity sin²θ + cos²θ = 1 holds true.");
        } else {
            System.out.println("The identity sin²θ + cos²θ = 1 does not hold true");
            System.out.println("Difference:" + Math.abs(lhs - rhs));
        }
        System.out.println("lhs=" + lhs + "rhs=" + rhs);

        if (abs(lhs2 - rhs2) < tolerance) {
            System.out.println("The identity 1 + tan²θ = sec²θ holds true.");
        } else {
            System.out.println("The identity 1 + tan²θ = sec²θ does not hold true");
            System.out.println("Difference:" + Math.abs(lhs2 - rhs2));
        }
        System.out.println("lhs=" + lhs2 + "rhs=" + rhs2);

        if (abs(lhs3 - rhs3) < tolerance) {
            System.out.println("The identity sin(2θ) = 2sinθcosθ holds true.");
        } else {
            System.out.println("The identity sin(2θ) = 2sinθcosθ does not hold true");
            System.out.println("Difference:" + Math.abs(lhs3 - rhs3));
        }
        System.out.println("lhs=" + lhs3 + "rhs=" + rhs3);
        //Why do we need a tolerance when comparing floating-point values?
        //We need a tolerance when comparing floating-point values because small rounding errors can cause two numbers that should be equal to appear slightly different.
        //Which identity might be most susceptible to floating-point precision issues and why?
        //Identities involving subtraction, such as sin²θ + cos²θ = 1, are most susceptible to floating-point precision issues because small errors in sine and cosine can make the result deviate from 1.
        //How could you extend this program to verify more complex identities?
        //The program could be extended to verify more complex identities by adding more trigonometric formulas, like double-angle or sum-to-product identities, and checking them with a tolerance for equality.

        //Problem 5
        System.out.println("Enter amplitude:");
        double amp = input.nextDouble();
        System.out.println("Enter frequency(Hz):");
        double Hz = input.nextDouble();
        System.out.println("Enter phase shift(degree):");
        double psD = input.nextDouble();
        System.out.println("Enter time(seconds):");
        double time = input.nextDouble();

        double psR = Math.toRadians(psD);
        double omega = 2 * Math.PI * Hz;
        double Y = amp * Math.sin(omega * time + psR);

        System.out.printf("%nInstantaneous value at t=%.4fs: %.4f%n", time, Y);
        double Angle = (omega * time + psR) % (2 * Math.PI);
        if (Angle < 0) {
            Angle += 2 * Math.PI;
        }

        if (abs(Math.sin(Angle) - 1.0) < tolerance) {
            System.out.println("The wave is at a PEAK.");
        } else if (Math.abs(sin(Angle) + 1.0) < tolerance) {
            System.out.println("The wave is at a TROUGH.");
        } else if (abs(Math.sin(Angle)) < tolerance) {
            System.out.println("The wave is at a ZERO-CROSSING.");
        } else {
            System.out.println("The wave is at a general position (not exactly peak/trough/zero).");
        }
        double currentPhase = Angle;
        double nextPeakPhase = Math.PI / 2;
        if (currentPhase >= nextPeakPhase) {
            nextPeakPhase += 2 * Math.PI;
        }
        double deltaPhase = nextPeakPhase - currentPhase;
        double deltaTime = deltaPhase / omega;
        double nextPeakTime = time + deltaTime;

        System.out.printf("Next peak occurs at t=%.4fs%n", nextPeakTime);
        //How did you determine if the wave is at a peak or trough?
        //A peak or trough is found where the slope is zero and checked as a maximum or minimum.
        //What mathematical approach did you use to find the next peak?
        //The next peak is found by adding one full period to the current peak.
        //How would you modify this program to handle non-sinusoidal waves?
        //Non-sinusoildal waves need their own formulas or numerical methods to find peak.
    }
}

