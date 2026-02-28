 class Person1
{

string name;
int age;
static int count;

void accept(string n,int a)
{
name=n;
age=a;
}

void show()
{
count++;
System.out.println("count ="+count);
}

void display()
{
System.out.println("name ="+name);
System.out.println("age ="+age);

}

public static void main(String args[])
{
Person1 s1=new Person1();
Person1 s2=new Person1();
s1.accept("abc",10);
s1.display();

s1.show();

s2.accept("xyz",20);

s2.display();
s2.show();

}
}