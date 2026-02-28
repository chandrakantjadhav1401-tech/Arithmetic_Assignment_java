import java.util.*;
class Circle1
{
public static void main(String args[])
{
double cs,angle,r;
Scanner IN=new Scanner(System.in);
System.out.println(" Enter the radius");
r=IN.nextDouble();
System.out.println("Enter the Angle");
angle=IN.nextDouble();

cs=(angle*3.14*r*r)/360;
System.out.println("total circlar shep="+cs);
}
}