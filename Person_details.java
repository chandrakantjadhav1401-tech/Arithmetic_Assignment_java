public class Person 
{
String name;
int age;
void display()
{
System.out.println("name="+name);
System.out.println("Age="+age);
}

public static void main(String args[])
{
Person p=new Person();
p.name="abc";
p.age=10;
p.display();

Person p1=new Person();
p1.name="abc";
p1.age=10;
p1.display();
Person p2=new Person();
p2.name="abc";
p2.age=10;
p2.display();
}
}