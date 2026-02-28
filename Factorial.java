import java.util.*;

class F
{

int  FF(int n)
{

if(n==1)
{
return 1;
}
return n * FF(n-1);
}

public static void main(String args[])
{
Scanner IN=new Scanner(System.in);
F s1=new F();
System.out.println("Enter the any number ");
int num=IN.nextInt();
int store=s1.FF(num);
System.out.println(store);
 
}
}
