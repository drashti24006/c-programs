using System;
using System.Windows.Forms;

namespace FormMoverApp
{
    public class MainForm : Form
    {
        public MainForm()
        {
            this.Text = "Move Me with Arrow Keys";
            this.Size = new System.Drawing.Size(300, 200);
            this.KeyPreview = true; // Important: enables key press detection before controls

            // Buttons for visual reference
            Button btnUp = new Button() { Text = "Up", Location = new System.Drawing.Point(100, 30) };
            Button btnDown = new Button() { Text = "Down", Location = new System.Drawing.Point(100, 90) };
            Button btnLeft = new Button() { Text = "Left", Location = new System.Drawing.Point(30, 60) };
            Button btnRight = new Button() { Text = "Right", Location = new System.Drawing.Point(170, 60) };

            this.Controls.Add(btnUp);
            this.Controls.Add(btnDown);
            this.Controls.Add(btnLeft);
            this.Controls.Add(btnRight);

            this.KeyDown += Form_KeyDown;
        }

        private void Form_KeyDown(object sender, KeyEventArgs e)
        {
            int moveAmount = 20; // pixels to move

            switch (e.KeyCode)
            {
                case Keys.Up:
                    this.Top -= moveAmount;
                    break;
                case Keys.Down:
                    this.Top += moveAmount;
                    break;
                case Keys.Left:
                    this.Left -= moveAmount;
                    break;
                case Keys.Right:
                    this.Left += moveAmount;
                    break;
            }
        }