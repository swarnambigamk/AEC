package classes_objects;

public class Derived1 extends Base1 {
	int b,tot;
	Derived1(int a,int b)	{
		super(a);
System.out.println("Inside derived constructor");
		this.b=b;	}
	public void sum()	{
		tot=a+b;
		System.out.println("Total="+tot);	}
	@Override
	public void display()
	{
		System.out.println("Derived class display method");
	}
	public static void main(String[] args)
	{
		Derived1 obj1=new Derived1(3,4);
		obj1.sum();	
		obj1.display();
		
	}   }
