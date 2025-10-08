 public partial class Form1 : Form
 {
 int amt;
 public Form1()
 {
 InitializeComponent();
 }
 private void txtName_Change(object sender, EventArgs e)
 {
 if (txtName.Text == "" || txtContect.Text == "")
 {
 grpIceCream.Enabled = false;
 }
 else
 {
 grpIceCream.Enabled = true;
 }
 }
 private void txtKey_Press(object sender, KeyPressEventArgs e
 )
 {
 int ch = e.KeyChar;//Here we get ASCII value of key press
 if((ch >= 65 && ch <= 90) || ch==8 ||(ch>=97 && ch<=122))
 {

 }
 else
 {
 e.KeyChar = (char)0;
 MessageBox.Show("Enter only Name");
 }
 }
 private void txtContect_Press(object sender, KeyPressEventArgs e)
 {
 int ch = e.KeyChar;
 if ((ch >= 48 && ch <= 57)||ch==8)
 { }
 else
 {
 e.KeyChar = (char)0;
 MessageBox.Show("Enter Only Digit");
 }
 }
 private void chkVenila_Checked(object sender, EventArgs e)
 {
 if (chkVenila.Checked)
 {
 txtVenila.Enabled = true;
 txtVenila.Focus();
 }
 else
 {
 int i = 0;
 txtVenila.Enabled = false;
 txtVenila.Text = i.ToString();
 }
 }
 private void chkKasata_Checked(object sender, EventArgs e)
 {
 if (chkKasata.Checked)
 {
 txtKasata.Enabled = true;
 txtKasata.Focus();
 }
 else
 {
 txtKasata.Enabled = false;
 }
 }
 private void chkDryFruit_Checked(object sender, EventArgs e)
 {
 if (chkDryFruit.Checked)
 {
 txtDryFruit.Enabled = true;
 txtDryFruit.Focus();
 }
 else
 {
 txtDryFruit.Enabled = false;
 }
 }
 private void btnGenerateBill_Clicked(object sender, EventArgs e)
 {
 if (txtVenila.Text != "" && chkVenila.Checked)
 {
 amt += (int.Parse(txtVenila.Text) *
 int.Parse(lblVenilaPrice.Text));
 txtTotal.Text = amt.ToString();

 }
 if(txtKasata.Text != "" && chkKasata.Checked)
 {
 amt += (int.Parse(txtKasata.Text) *
 int.Parse(lblKasataPrice.Text));
 txtTotal.Text = amt.ToString();
 }
 if (txtDryFruit.Text != "" && chkDryFruit.Checked)
 {
 amt += (int.Parse(txtDryFruit.Text) *
 int.Parse(lblDryFruitPrice.Text));
 txtTotal.Text = amt.ToString();
 }
 if (amt >= 1500)
 {
 //txtDiscount.Text = ((amt * 20) / 100).ToString();
 txtDiscount.Text = (amt * 0.20).ToString();
 txtPayment.Text = (int.Parse(txtTotal.Text) -
 int.Parse(txtDiscount.Text)).ToString();
 }
 }
 private void btnClear_Clicked(object sender, EventArgs e)
 {
 txtName.Text = "";
txtContect.Text = "";
 txtVenila.Text = "0";
 txtKasata.Text="0";
 txtDryFruit.Text = "0";
 txtTotal.Clear();
 txtDiscount.Clear();
 txtPayment.Clear();
 chkVenila.Checked = false;
 chkKasata.Checked = false;
 chkDryFruit.Checked = false;
 amt = 0;
 }
 private void btnExit_Clicked(object sender, EventArgs e)
 {
 this.Dispose();
 }
 private void timer1_Tick(object sender, EventArgs e)
 {

 if (lblDiscount.Visible == true)
 {
 lblDiscount.Visible = false;
 }
 else
 {
 lblDiscount.Visible = true;
 }

 }
 }
}