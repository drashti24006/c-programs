class A
 {
 protected int a = 20, b = 50, c;
 public void add()
 {
 c = a + b;
 Console.WriteLine("addition" + c);
 }
 public void sub()
 {
 c = a - b;
 Console.WriteLine("substraction" + c);
 }
 class B:A
 {
 public void mul()
 {
 c = a * b;
 Console.WriteLine("multiplication is " + c);
 }
 static void Main(string[] args)
 {

 //A r = new A();
 //r.add();
 //r.sub();

 B m = new B();
 m.mul();
 m.add();
 m.sub()
 Console.ReadKey();

 }
 }
 }
