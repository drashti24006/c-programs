protected void Button3_Click(object sender, EventArgs e)
{
 SortedList sl = new SortedList();
 sl.Add("ora", "oracle");
 sl.Add("vb", "vb.net");
 sl.Add("cs", "csharp.net");
 sl.Add("asp", "asp.net");
 foreach (DictionaryEntry d in sl)
 {
 Response.Write(d.Key + " " + d.Value);
 Response.Write("<br>");
 }
}