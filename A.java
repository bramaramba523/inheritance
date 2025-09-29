
 class A {
public void method() {
	System .out.println("method A");
}
 class B extends A{
	 public void method() {
		 System .out.println("method b");
	 }
class C extends A{
	public void method()
	{
		System .out.println("method c");
	}
	class D extends A
	{
		public void method()
		{
			System .out.println("method D");
		}
	}
}
 }
 public class heiraricaMethodExamplel{
 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
   A a=new A();
   B b=new B();
   
   b.method ();
   
   
   
	}

}
 }
