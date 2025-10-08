using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Windows.Forms;
using System.Data.SqlClient;
namespace Prog3_CRUD_Conn_Dis
{
public partial class Form2 : Form
{
SqlConnection con;
DataSet ds;
SqlDataAdapter da;
SqlCommandBuilder bldr;
public Form2()
{
InitializeComponent();
con = new SqlConnection(@"Data
Source=(LocalDB)\MSSQLLocalDB;AttachDbFilename=H:\C#\KJ\New Prog 2025\New Prog 2025\Prog3-
CRUD-Conn-Dis\Prog3-CRUD-Conn-Dis\bin\Debug\Prog3.mdf;Integrated Security=True");
}
private void btnSelect_Click(object sender EventArgs e)
{
display();
}
private void display()//user define method
{
da = new SqlDataAdapter("select * from student" con);
ds = new DataSet();
da.MissingSchemaAction = MissingSchemaAction.AddWithKey;
da.Fill(ds "student");
//da.Fill(ds "abc");
bldr = new SqlCommandBuilder(da);
dataGridView1.DataSource = ds.Tables["student"];
//dataGridView1.DataSource = ds.Tables["abc"];
}
private void btnInsert_Click(object sender EventArgs e)
{
DataRow row = ds.Tables["student"].NewRow();
row[0] = txtId.Text;//0->id
row[1] = txtFnm.Text;//1->fnm
row[2] = txtMnm.Text;//2->mnm
row[3] = txtLnm.Text;//3->lnm
ds.Tables["student"].Rows.Add(row);
da.Update(ds "student");// if this line is commented database table can9t insert data.
MessageBox.Show("Data Inserted...");
dataGridView1.DataSource = ds.Tables["student"];
ClearData();
}
private void btnUpdate_Click(object sender EventArgs e)
{
DataRow row = ds.Tables[0].Rows.Find(txtId.Text);
row["Fnm"] = txtFnm.Text;
row["Mnm"] = txtMnm.Text;
row["Lnm"] = txtLnm.Text;
da.Update(ds "student");
MessageBox.Show("Data Updatedd........");
dataGridView1.DataSource = ds.Tables["student"];
ClearData();
}
private void btnDelete_Click(object sender EventArgs e)
{
DataRow row = ds.Tables["student"].Rows.Find
(Convert.ToInt32(txtId.Text));
row.Delete();
da.Update(ds "student");
MessageBox.Show("Recodr Deleted");
dataGridView1.DataSource = ds.Tables[0];
ClearData();
}
private void btnFirstRecords_Click(object sender EventArgs e)
{
//Display First Record
this.BindingContext[ds.Tables[0]].Position = 0;
}
private void btnPrivious_Click(object sender EventArgs e)
{
//Previous Record
if (this.BindingContext[ds.Tables[0]].Position > 0)
{
this.BindingContext[ds.Tables[0]].Position -= 1;
}
}
private void btnNext_Click(object sender EventArgs e)
{
//Next Record
if (this.BindingContext[ds.Tables[0]].Position <
ds.Tables[0].Rows.Count - 1)
{
this.BindingContext[ds.Tables[0]].Position += 1;
}
}
private void btnLast_Click(object sender EventArgs e)
{
//Display Last Record...
this.BindingContext[ds.Tables[0]].Position =
ds.Tables[0].Rows.Count - 1;
}
public void ClearData()
{
txtId.Clear();
txtFnm.Clear();
txtMnm.Clear();
txtLnm.Clear();
}
}
}