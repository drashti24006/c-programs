namespace constructor
{
 class Car
 {

 public string model; // Create a field
 // Create a class constructor for the Car class
 public Car()
 {
 model = "SWIFT"; // Set the initial value for model
 }
 static void Main(string[] args)
 {
 Car MARUTI = new Car(); // Create an object of the Car Class
(this will call the constructor)
 Console.WriteLine(MARUTI.model); // Print the value of model
 Console.ReadLine();
 }
 }
 }