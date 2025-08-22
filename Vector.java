package Calculus_3;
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

    public static void main(String[] args){
        System.out.println("Enter a 3D vector:");
        //Scanner
        Scanner input = new Scanner(System.in);
        int iHat = input.nextInt();
        int jHat = input.nextInt();
        int kHat = input.nextInt();

        Vector userVector = new Vector(iHat,jHat,kHat);

        System.out.print("Your Vector is <"+userVector.X+","+userVector.Y+","+userVector.Z+">.\n");
        System.out.printf("The magnitude is: %.3f\n",userVector.getMagnitude());

        double[] dir = userVector.getDirection();
        System.out.printf("The direction is: <%.3f, %.3f, %.3f>%n",dir[0], dir[1], dir[2]);

        input.close();
    }

}
