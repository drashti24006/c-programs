using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Windows.Forms;
using System.Data.SqlClient;
namespace Pro1_ADODatabase
{
public partial class Form1 : Form
{
SqlConnection con;
public Form1()
{
InitializeComponent();
}
private void btnCon_Click(object sender EventArgs e)
{
//string connString = @"Data
Source=(LocalDB)\v11.0;AttachDbFilename=C:\Users\RPBC\Desktop\Pro1-ADODatabase\Pro1-
ADODatabase\Database1.mdf;Integrated Security=True;"
/*Abs path*/
//con = new SqlConnection(@"Data
Source=(LocalDB)\v11.0;AttachDbFilename=C:\Users\RPBC\Desktop\Pro1-ADODatabase\Pro1-
ADODatabase\Database1.mdf;Integrated Security=True");
//Reletive Path
con = new SqlConnection(@"Data
Source=(LocalDB)\MSSQLLocalDB;AttachDbFilename=H:\C#\KJ\New Prog 2025\New Prog 2025\Pro1-
ADODatabase\Pro1-ADODatabase\bin\Debug\Database1.mdf;Integrated Security=True");
//con = SqlConnection(connString);
con.Open();
//con.Close();
if (con.State == ConnectionState.Open)
{
MessageBox.Show("Database Connection is open:"+con.State);
}
else
{
MessageBox.Show("Database connection is not open:"+con.State);
}
}
}
}