using System;
using System.Drawing;
using System.IO;
using System.Windows.Forms;

public class DialogDemoForm : Form
{
    private Button colorButton;
    private Button fontButton;
    private Button openButton;
    private Button saveButton;
    private Label displayLabel;

    public DialogDemoForm()
    {
        // Initialize Components
        this.Text = "Dialog Control Demo";
        this.Size = new Size(400, 300);

        displayLabel = new Label()
        {
            Text = "Sample Text",
            Location = new Point(20, 20),
            AutoSize = true
        };

        colorButton = new Button() { Text = "Choose Color", Location = new Point(20, 60) };
        fontButton = new Button() { Text = "Choose Font", Location = new Point(20, 100) };
        openButton = new Button() { Text = "Open File", Location = new Point(20, 140) };
        saveButton = new Button() { Text = "Save File", Location = new Point(20, 180) };

        colorButton.Click += ColorButton_Click;
        fontButton.Click += FontButton_Click;
        openButton.Click += OpenButton_Click;
        saveButton.Click += SaveButton_Click;

        this.Controls.Add(displayLabel);
        this.Controls.Add(colorButton);
        this.Controls.Add(fontButton);
        this.Controls.Add(openButton);
        this.Controls.Add(saveButton);
    }

    private void ColorButton_Click(object sender, EventArgs e)
    {
        using (ColorDialog colorDialog = new ColorDialog())
        {
            if (colorDialog.ShowDialog() == DialogResult.OK)
            {
                displayLabel.ForeColor = colorDialog.Color;
            }
        }
    }

    private void FontButton_Click(object sender, EventArgs e)
    {
        using (FontDialog fontDialog = new FontDialog())
        {
            if (fontDialog.ShowDialog() == DialogResult.OK)
            {
                displayLabel.Font = fontDialog.Font;
            }
        }
    }

    private void OpenButton_Click(object sender, EventArgs e)
    {
        using (OpenFileDialog openDialog = new OpenFileDialog())
        {
            openDialog.Title = "Open Text File";
            openDialog.Filter = "Text Files|*.txt|All Files|*.*";

            if (openDialog.ShowDialog() == DialogResult.OK)
            {
                string content = File.ReadAllText(openDialog.FileName);
                MessageBox.Show(content, "File Content");
            }
        }
    }

    private void SaveButton_Click(object sender, EventArgs e)
    {
        using (SaveFileDialog saveDialog = new SaveFileDialog())
        {
            saveDialog.Title = "Save Text File";
            saveDialog.Filter = "Text Files|*.txt|All Files|*.*";

            if (saveDialog.ShowDialog() == DialogResult.OK)
            {
                File.WriteAllText(saveDialog.FileName, displayLabel.Text);
                MessageBox.Show("File saved successfully.");
            }
        }
    }