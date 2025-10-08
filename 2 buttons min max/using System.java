using System;
using System.Linq;
using System.Windows.Forms;

namespace MinMaxApp
{
    public class MainForm : Form
    {
        TextBox txt1, txt2, txt3;

        public MainForm()
        {
            this.Text = "Min Max Finder";
            this.Size = new System.Drawing.Size(300, 250);

            // TextBoxes
            txt1 = new TextBox() { Location = new System.Drawing.Point(30, 20), Width = 200 };
            txt2 = new TextBox() { Location = new System.Drawing.Point(30, 60), Width = 200 };
            txt3 = new TextBox() { Location = new System.Drawing.Point(30, 100), Width = 200 };
            this.Controls.Add(txt1);
            this.Controls.Add(txt2);
            this.Controls.Add(txt3);

            // Min Button
            Button minButton = new Button()
            {
                Text = "Min",
                Location = new System.Drawing.Point(30, 150),
                Width = 100
            };
            minButton.Click += MinButton_Click;
            this.Controls.Add(minButton);

            // Max Button
            Button maxButton = new Button()
            {
                Text = "Max",
                Location = new System.Drawing.Point(140, 150),
                Width = 100
            };
            maxButton.Click += MaxButton_Click;
            this.Controls.Add(maxButton);
        }

        private void MinButton_Click(object sender, EventArgs e)
        {
            if (TryGetNumbers(out double[] numbers))
            {
                double min = numbers.Min();
                MessageBox.Show($"Minimum value is: {min}", "Minimum", MessageBoxButtons.OK, MessageBoxIcon.Information);
            }
        }

        private void MaxButton_Click(object sender, EventArgs e)
        {
            if (TryGetNumbers(out double[] numbers))
            {
                double max = numbers.Max();
                MessageBox.Show($"Maximum value is: {max}", "Maximum", MessageBoxButtons.OK, MessageBoxIcon.Information);
            }
        }

        private bool TryGetNumbers(out double[] numbers)
        {
            numbers = new double[3];
            bool valid = double.TryParse(txt1.Text, out numbers[0]) &&
                         double.TryParse(txt2.Text, out numbers[1]) &&
                         double.TryParse(txt3.Text, out numbers[2]);

            if (!valid)
            {
                MessageBox.Show("Please enter valid numeric values in all fields.", "Input Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
                return false;
            }

            return true;
        }