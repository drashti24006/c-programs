 public partial class Form1 : Form
 {
 public Form1()
 {
 InitializeComponent();
 }
 private void vsb1_Scroll(object sender, ScrollEventArgs e)
 {
 lblText.Font = new Font("Arial",Convert.ToSingle(vsb1.Value));
 //lblText.Font = new Font("Arial",15);
 }
 private void sbr_Scroll(object sender, ScrollEventArgs e)
 {
 change_color();
 }
 private void sbg_Scroll(object sender, ScrollEventArgs e)
 {
 change_color();
 }
 private void sbb_Scroll(object sender, ScrollEventArgs e)
 {
 change_color();
 }
 private void change_color()
 {
 lblText.ForeColor = Color.FromArgb
 (sbr.Value,sbg.Value,sbb.Value);
 }
 }
}