import java.util.*;
class TarnaryOperator 
{

public static void main(String args[])
{

Scanner INPUT=new Scanner(System.in);
int a,b;
System.out.println("Enter the value a");
a=INPUT.nextInt();
System.out.println("Enter the value of b");
b=INPUT.nextInt();

System.out.println((a>b)? "a is greater":"b is greater");
}
}