using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Windows.Forms;
using System.Data.SqlClient;
namespace Prog2_Connected_Disconnected_Select
{
public partial class Form1 : Form
{
SqlConnection con;
SqlCommand cmd;
SqlDataReader dr;
SqlDataAdapter dap;
DataSet ds;
int i = 0;
public Form1()
{
InitializeComponent();
con = new SqlConnection(@"Data
Source=(LocalDB)\MSSQLLocalDB;AttachDbFilename=H:\C#\KJ\New Prog 2025\New Prog 2025\Prog2-
Connected-Disconnected-Select\Prog2-Connected-DisconnectedSelect\bin\Debug\Prog2.mdf;Integrated Security=True");
}
private void btnConnected_Click(object sender EventArgs e)
{
getData();
}
void getData()
{
/*cmd = con.CreateCommand();
cmd.CommandText = "Select * From Table1";*/
cmd = new SqlCommand
("Select * from PersonalInfo" con);
con.Open();
dr = cmd.ExecuteReader();
dataGridView1.Columns.Add("Id" "ID");
dataGridView1.Columns.Add("FirstName" "FirstName");
dataGridView1.Columns.Add("LastName" "LastName");//(databaseColumnNamedatagrideview
column header)
while (dr.Read())
{
//For Adding rows in Datagridview control..
dataGridView1.Rows.Add();
dataGridView1.Rows[i].Cells["Id"].Value =dr[0].ToString();//[id -> database column name]
dataGridView1.Rows[i].Cells["FirstName"].Value = dr[1].ToString();//[dr[1]->Tables FirstName
Column]
dataGridView1.Rows[i].Cells["LastName"].Value =dr[2].ToString();//[dr[2] -> Tables LastName
Column]
i++;
}
dr.Close();
cmd.Dispose();
con.Close();
}
private void btnDisconnected_Click(object sender EventArgs e)
{
dap = new SqlDataAdapter("Select * from PersonalInfo" con);
ds = new DataSet();
dap.Fill(ds);
dataGridView2.DataSource = ds.Tables[0];
dap.Dispose();
}
private void Form1_Load(object sender EventArgs e)
{
// TODO: This line of code loads data into the 9database1DataSet.Stud_Info9 table. You can move
or remove it as needed.
this.stud_InfoTableAdapter.Fill(this.database1DataSet.Stud_Info);
}
}
}