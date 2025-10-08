using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Windows.Forms;
using System.Data.SqlClient;
using System.Data.Sql;
namespace Prog4_SearchRecords
{
 public partial class Form1 : Form
 {
 SqlConnection con;
 SqlCommand cmd;
 SqlDataReader dr;
 public Form1()
 {
 InitializeComponent();
 lblID.Text = "Enter ID:";
 con = new SqlConnection(@"Data
Source=(LocalDB)\MSSQLLocalDB;AttachDbFilename=H:\C#\KJ\New
Prog 2025\Prog5-
SearchRecords\Prog4_SearchRecords\bin\Debug\Prog5.mdf;Integrat
ed Security=True");
 textBox1.Focus();
 }
 private void btnSearch_Click(object sender, EventArgs e)
 {
 if (textBox1.Text != "")
 {
 con.Open();
 cmd = con.CreateCommand();
 cmd.CommandText = "select * from student where Id=@id";
 cmd.Parameters.AddWithValue("@id", textBox1.Text);
 dr = cmd.ExecuteReader();
 if (dr.HasRows)
 {
 while (dr.Read())
 {
 lblDisplay.Text = dr["Fnm"].ToString();
 label1.Text = dr["Lnm"].ToString();
 }
 }
 else
 {
 MessageBox.Show("Records Does Not Exits");
 }
 textBox1.Clear();
 dr.Close();
 con.Close();
 }
 else
 {
 MessageBox.Show("Please Enter Value in Text Box...");
 }
 }
 private void button1_Click(object sender, EventArgs e)
 {
 Form2 fm = new Form2();
 fm.Show();
 }
 }
}