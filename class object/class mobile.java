class mobile
 {
 int price;
 string storage;
 string color;
 public void calling()
 {
 Console.WriteLine("voice message");
 }
 static void Main(string[] args)
 {
 mobile m = new mobile();
 m.price = 25000;
 m.storage = "128 GB";
 m.color = "blue";
 Console.WriteLine(m.price);
 Console.WriteLine(m.storage);
 Console.WriteLine(m.color);
 m.calling();
 Console.ReadKey();
 }
 }