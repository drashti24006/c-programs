protected void Button4_Click(object sender, EventArgs e)
{
 Stack stk = new Stack();
 stk.Push("cs.net");
 stk.Push("vb.net");
 stk.Push("asp.net");
 stk.Push("sqlserver");
 foreach (object o in stk)
 {
 Response.Write(o + "<br>");
 }
}