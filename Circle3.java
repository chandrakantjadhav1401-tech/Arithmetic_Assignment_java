import java.util.*;
class Circle3
{
Double r,A,P;

Circle3(Double r)
{
this.r=r;
}


void Calculation()
{
A=3.14*r*r;
P=2*3.14*r;
}
void Display()
{
System.out.println("total cicle area of="+A);
System.out.println("totla circle of perimeter="+P);
}

public static void main(String args[])
{
Scanner sat=new Scanner(System.in);
Double x;
System.out.println("Enter the value");
x=sat.nextDouble();

Circle3 C1=new Circle3(x);
C1.Calculation();
C1.Display();
}
}
