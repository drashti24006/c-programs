using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Windows.Forms;
using System.Data.SqlClient;
namespace Prog_5_DataGridView
{
 public partial class Form1 : Form
 {
 SqlConnection con;
 SqlDataAdapter da;
 DataTable dt;
 public Form1()
 {
 InitializeComponent();
 con = new SqlConnection(@"Data
Source=(LocalDB)\MSSQLLocalDB;AttachDbFilename=H:\C#\KJ\New
Prog 2025\Prog6-
DataGridView\Prog_5_DataGridView\bin\Debug\Prog6.mdf;Integrat
ed Security=True");
 }
 private void Form1_Load(object sender, EventArgs e)
 {
 // TODO: This line of code loads data into the
'aDONET_DatabaseDataSet.student' table. You can move, or remove
it, as needed.

 dataBind();
 }
 private void dataBind()
 {
 string qry = "select * from student";
 da = new SqlDataAdapter(qry,con);
 dt = new DataTable();
 da.Fill(dt);
 dataGridView1.DataSource = dt;
 }
 }
}