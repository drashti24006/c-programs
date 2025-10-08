/*create a window form that display 2 textbox with 5 buttons like add,multi,sub,div,mod perform the operation*/

using System;
using System.Windows.Forms;

namespace CalculatorApp
{
    public class MainForm : Form
    {
        TextBox textBox1, textBox2;
        Label resultLabel;

        public MainForm()
        {
            this.Text = "Simple Calculator";
            this.Size = new System.Drawing.Size(300, 300);

            // TextBox 1
            textBox1 = new TextBox();
            textBox1.Location = new System.Drawing.Point(30, 20);
            textBox1.Width = 100;
            this.Controls.Add(textBox1);

            // TextBox 2
            textBox2 = new TextBox();
            textBox2.Location = new System.Drawing.Point(150, 20);
            textBox2.Width = 100;
            this.Controls.Add(textBox2);

            // Result Label
            resultLabel = new Label();
            resultLabel.Location = new System.Drawing.Point(30, 60);
            resultLabel.Width = 220;
            resultLabel.Text = "Result will be shown here";
            this.Controls.Add(resultLabel);

            // Buttons
            string[] operations = { "Add", "Sub", "Multi", "Div", "Mod" };
            for (int i = 0; i < operations.Length; i++)
            {
                Button btn = new Button();
                btn.Text = operations[i];
                btn.Name = operations[i];
                btn.Location = new System.Drawing.Point(30 + (i % 3) * 80, 100 + (i / 3) * 40);
                btn.Size = new System.Drawing.Size(70, 30);
                btn.Click += ButtonClick;
                this.Controls.Add(btn);
            }
        }

        private void ButtonClick(object sender, EventArgs e)
        {
            double num1, num2;
            bool valid1 = double.TryParse(textBox1.Text, out num1);
            bool valid2 = double.TryParse(textBox2.Text, out num2);

            if (!valid1 || !valid2)
            {
                MessageBox.Show("Please enter valid numbers.", "Input Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
                return;
            }

            Button btn = sender as Button;
            double result = 0;
            string op = btn.Name;

            switch (op)
            {
                case "Add":
                    result = num1 + num2;
                    break;
                case "Sub":
                    result = num1 - num2;
                    break;
                case "Multi":
                    result = num1 * num2;
                    break;
                case "Div":
                    if (num2 == 0)
                    {
                        MessageBox.Show("Cannot divide by zero.", "Math Error", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                        return;
                    }
                    result = num1 / num2;
                    break;
                case "Mod":
                    if (num2 == 0)
                    {
                        MessageBox.Show("Cannot perform modulus by zero.", "Math Error", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                        return;
                    }
                    result = num1 % num2;
                    break;
            }

            resultLabel.Text = $"Result: {result}";
        }


