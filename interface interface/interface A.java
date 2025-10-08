interface A
 {
 void add();
 }
interface B
 {
 void sub();
 }
 class C : A, B
 {
 public void add()
 {
 int a = 20, b = 10;
 Console.WriteLine(a + b);
 }
 public void sub()
 {
 int a = 10, b = 20;
 Console.WriteLine(a - b);
 }


 static void Main()
 {
 C r = new C();
 r.add();
 r.sub();
 Console.ReadKey();
 }
 }