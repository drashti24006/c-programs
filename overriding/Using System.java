Using System;
Class A
{
Public virtual void Y()
{
Console.writeline(“A.Y”);
}
}
Class B:A
{
Public override void Y()
{
Console.writeline(“B.Y”);
}
}
Class C:A
{
Public void Y()
{
Console.writeline(“C.Y”);
}
Class program
{
Static void main()
{
A ab=new B();
Ab.Y();
A ac=new C();
Ac.Y();
}
}