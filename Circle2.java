import java.util.*;
class Circle2
{
public static void main(String args[])
{
double length,angle,r;

Scanner IN=new Scanner(System.in);

System.out.println("Enter the radius");
r=IN.nextDouble();

System.out.println("Enter the thita");
angle=IN.nextDouble();

length=(2*r)+(angle*2*3.14*r)/360;

System.out.println("total length="+length);
}
}