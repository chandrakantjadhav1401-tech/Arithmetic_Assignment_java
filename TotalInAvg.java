import java.util.*;

class TotalInAvg

{
public static void main(String args[])
{
Scanner TA=new Scanner(System.in);

int a,b,c,d,e,avg,t;
System.out.println("Enter the 5 inputs");
a=TA.nextInt();
b=TA.nextInt();
c=TA.nextInt();
d=TA.nextInt();
e=TA.nextInt();
t=(a+b+c+d+e);
avg=t/5;

System.out.println("total number of addition="+t);
System.out.println("total number and avgrage="+avg);
}
}


