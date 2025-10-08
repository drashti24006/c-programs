using System;
using System.Windows.Forms;

namespace MessageBoxExample
{
    public class MainForm : Form
    {
        public MainForm()
        {
            // Set up the form
            this.Text = "MessageBox Demo";
            this.Size = new System.Drawing.Size(400, 300);

            // Create and add buttons
            for (int i = 1; i <= 5; i++)
            {
                Button btn = new Button();
                btn.Text = $"Button {i}";
                btn.Name = $"button{i}";
                btn.Size = new System.Drawing.Size(100, 30);
                btn.Location = new System.Drawing.Point(30, 30 + (i - 1) * 40);
                btn.Click += ButtonClick;
                this.Controls.Add(btn);
            }
        }

        private void ButtonClick(object sender, EventArgs e)
        {
            Button btn = sender as Button;
            switch (btn.Name)
            {
                case "button1":
                    MessageBox.Show("This is Info message.", "Info", MessageBoxButtons.OK, MessageBoxIcon.Information);
                    break;
                case "button2":
                    MessageBox.Show("This is Warning message.", "Warning", MessageBoxButtons.OKCancel, MessageBoxIcon.Warning);
                    break;
                case "button3":
                    MessageBox.Show("This is Error message.", "Error", MessageBoxButtons.AbortRetryIgnore, MessageBoxIcon.Error);
                    break;
                case "button4":
                    MessageBox.Show("This is Question message.", "Question", MessageBoxButtons.YesNo, MessageBoxIcon.Question);
                    break;
                case "button5":
                    MessageBox.Show("This is Exclamation!", "Alert", MessageBoxButtons.RetryCancel, MessageBoxIcon.Exclamation);
                    break;
            }
        }
