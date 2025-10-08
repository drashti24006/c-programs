 public partial class Form1 : Form
 {
 bool flg = false;
 public Form1()
 {
 InitializeComponent();
 }
 private void btnAdd_Click(object sender, EventArgs e)
 {
 int i;
 flg = false;
 for (i = 0; i <= comboBox1.Items.Count - 1; i++)
 {
 if (comboBox1.Items[i].ToString() == textBox1.Text)
 {
 MessageBox.Show("Item Already Exist");
 flg = true;
 break;
 }
 }
 if (flg == false)
 {
 comboBox1.Items.Add(textBox1.Text);
 textBox1.Text = "";
 textBox1.Focus();
 }
 }
 }
}