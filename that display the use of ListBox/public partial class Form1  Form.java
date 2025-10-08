public partial class Form1 : Form
 {
 public Form1()
 {
 InitializeComponent();
 }
 private void timer1_tick(object sender, EventArgs e)
 {
 if (label1.Font.Size == 9.0F)
 label1.Font = new Font("Microsoft Sans Serif", 17);
 else
 label1.Font = new Font("Microsoft Sans Serif", 9);
 }
 private void btnAdd_Click(object sender, EventArgs e)
 {
 bool isExit = false;
 for (int i = 0; i <= lst1.Items.Count - 1; i++)//check using foreach loop
 {
 if (lst1.Items[i].ToString() == txtData.Text)
 {
 MessageBox.Show("Duplicate Entry..");
 txtData.Text = "";
 isExit = true;
 break;
 }
 }//if(txtData.Text!=""){}
 if (isExit == false)
 {
 lst1.Items.Add(txtData.Text);
 txtData.Text = "";
 txtData.Focus();
 }
 panel1.Enabled = true;
 }
 private void btnGraterThen_Click(object sender, EventArgs e)
 {
 if (lst1.SelectedIndex == -1)
 {
 MessageBox.Show("Please Select...");
 }
 else
 {
 lst2.Items.Add(lst1.SelectedItem.ToString());
 lst1.Items.RemoveAt(lst1.SelectedIndex);
 }
 }
 private void btnDoubleGraterThen_Click(object sender, EventArgs e)
 {
 lst2.Items.AddRange(lst1.Items);
lst1.Items.Clear();
 }
 private void btnLessThen_Click(object sender, EventArgs e)
 {
 if (lst2.SelectedIndex == -1)
 {
 MessageBox.Show("Please Select...");
 }
 else
 {
 lst1.Items.Add(lst2.SelectedItem.ToString());
 lst2.Items.RemoveAt(lst2.SelectedIndex);
 }
 }
 private void btnDoubleLess_Click(object sender, EventArgs e)
 {
 lst1.Items.AddRange(lst2.Items);
 lst2.Items.Clear();
 }
 }
}