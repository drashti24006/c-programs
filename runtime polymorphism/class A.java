class A
 {
 int a = 20, b = 30;
 public void add()
 {
 int sum = a + b;
 Console.WriteLine(sum);
 }
 public void add(int a, int b)
 {
 int sum = a + b;
 Console.WriteLine(sum);
 }
 class B
 {
 static void Main(string[] args)
 {
 A r = new A();
 r.add();
 r.add(40, 60);
 Console.ReadKey();
 }
 }
 }