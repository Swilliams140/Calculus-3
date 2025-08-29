package Calculus_3;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Vector {

    //Encapsulation
    private final double X;
    private final double Y;
    private final double Z;

    public Vector(double x, double y, double z){
        this.X = x;
        this.Y = y;
        this.Z = z;
    }

    public double getMagnitude(){
        return Math.sqrt(X * X + Y * Y + Z * Z);
    }

    public double[] getDirection(){
        double m = getMagnitude();
        double[] directionAngle = new double[3];
        directionAngle[0] = X;
        directionAngle[1] = Y;
        directionAngle[2] = Z;

        if(m==0) throw new IllegalStateException("Zero vector has no direction");
        for (int i = 0; i < directionAngle.length; i++) {
            directionAngle[i] = Math.toDegrees(Math.acos(directionAngle[i] / m));
        }

        return directionAngle;
    }
    public static class CustomE extends Exception{
        public CustomE(String message){
            super(message);
        }
    }

    public static void main(String[] args) throws CustomE {
        System.out.println("Enter a 3D vector:");

        //Scanner
        Scanner input = new Scanner(System.in);
        double iHat = input.nextDouble();
        double jHat = input.nextDouble();
        double kHat = input.nextDouble();

        Vector userVector = new Vector(iHat,jHat,kHat);

        System.out.print("Your Vector is <"+userVector.X+","+userVector.Y+","+userVector.Z+">.\n");
        System.out.printf("The magnitude is: %.3f\n",userVector.getMagnitude());

        //display the direction angles
        double[] dir = userVector.getDirection();
        System.out.printf("The direction is: <%.3f, %.3f, %.3f>%n",dir[0], dir[1], dir[2]);

        //Ask the user if they would like to continuous
        System.out.println("\n Would you like to scale the vector in the oppisite direction");
        System.out.println("Y or N");

        String ans = input.next();

        if (ans.equals("Y")) {
            try {
                System.out.println("What would you like to scale the vector by: ");
                int scl = input.nextInt();

                Vector scaled = new Vector(-userVector.X * scl, -userVector.Y * scl, -userVector.Z * scl);

                System.out.printf("Scaled Vector: <%.3f, %.3f, %.3f>%n",scaled.X, scaled.Y, scaled.Z);

            }catch(InputMismatchException e) {
                System.out.println("⚠ Invalid input: expected a number.");
            }
        }if(ans.equals("N")){
                input.close();
        }if(!ans.equals("N") && !ans.equals("Y")){
            throw new CustomE("This is an invalid answer");
        }
        input.close();
    }

}
