package todoapp;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 * Modal dialog used for both adding a new task and editing an existing task.
 * Validates empty title input and YYYY-MM-DD due date format.
 */
public class TaskDialog extends JDialog {
    private static final Font LABEL_FONT = new Font("Segoe UI", Font.BOLD, 13);
    private static final Font INPUT_FONT = new Font("Segoe UI", Font.PLAIN, 13);

    private final JTextField titleField;
    private final JTextArea descriptionArea;
    private final JComboBox<String> priorityCombo;
    private final JComboBox<String> statusCombo;
    private final JTextField dueDateField;

    private boolean saved = false;

    public TaskDialog(Frame owner, String dialogTitle, Task existingTask) {
        super(owner, dialogTitle, true);
        setSize(460, 420);
        setResizable(false);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createEmptyBorder(18, 20, 12, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.NORTHWEST;

        // Title
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.28;
        formPanel.add(createLabel("Title *"), gbc);

        titleField = new JTextField();
        titleField.setFont(INPUT_FONT);
        gbc.gridx = 1;
        gbc.weightx = 0.72;
        formPanel.add(titleField, gbc);

        // Description
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.28;
        formPanel.add(createLabel("Description"), gbc);

        descriptionArea = new JTextArea(4, 20);
        descriptionArea.setFont(INPUT_FONT);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        JScrollPane descScroll = new JScrollPane(descriptionArea);
        gbc.gridx = 1;
        gbc.weightx = 0.72;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1.0;
        formPanel.add(descScroll, gbc);

        // Priority
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weighty = 0;
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.28;
        formPanel.add(createLabel("Priority"), gbc);

        priorityCombo = new JComboBox<>(new String[] {
            Task.PRIORITY_HIGH, Task.PRIORITY_MEDIUM, Task.PRIORITY_LOW
        });
        priorityCombo.setFont(INPUT_FONT);
        priorityCombo.setSelectedItem(Task.PRIORITY_MEDIUM);
        gbc.gridx = 1;
        gbc.weightx = 0.72;
        formPanel.add(priorityCombo, gbc);

        // Status
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0.28;
        formPanel.add(createLabel("Status"), gbc);

        statusCombo = new JComboBox<>(new String[] {
            Task.STATUS_PENDING, Task.STATUS_COMPLETED
        });
        statusCombo.setFont(INPUT_FONT);
        gbc.gridx = 1;
        gbc.weightx = 0.72;
        formPanel.add(statusCombo, gbc);

        // Due Date
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.weightx = 0.28;
        formPanel.add(createLabel("Due Date *"), gbc);

        dueDateField = new JTextField(LocalDate.now().toString());
        dueDateField.setFont(INPUT_FONT);
        dueDateField.setToolTipText("Format: YYYY-MM-DD (e.g. 2026-12-01)");
        gbc.gridx = 1;
        gbc.weightx = 0.72;
        formPanel.add(dueDateField, gbc);

        // Hint label
        JLabel dateHint = new JLabel("Format: YYYY-MM-DD (e.g., " + LocalDate.now() + ")");
        dateHint.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        dateHint.setForeground(new Color(100, 116, 139));
        gbc.gridx = 1;
        gbc.gridy = 5;
        formPanel.add(dateHint, gbc);

        if (existingTask != null) {
            titleField.setText(existingTask.getTitle());
            descriptionArea.setText(existingTask.getDescription());
            priorityCombo.setSelectedItem(existingTask.getPriority());
            statusCombo.setSelectedItem(existingTask.getStatus());
            dueDateField.setText(existingTask.getDueDate().toString());
        } else {
            statusCombo.setSelectedItem(Task.STATUS_PENDING);
            statusCombo.setEnabled(false);
        }

        // Bottom buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 12));
        buttonPanel.setBackground(new Color(241, 245, 249));
        buttonPanel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(226, 232, 240)));

        JButton cancelButton = createButton("Cancel", new Color(100, 116, 139));
        cancelButton.addActionListener(e -> dispose());

        JButton saveButton = createButton("Save Task", new Color(37, 99, 235));
        saveButton.addActionListener(e -> onSave());

        buttonPanel.add(cancelButton);
        buttonPanel.add(saveButton);

        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(LABEL_FONT);
        label.setForeground(new Color(30, 41, 59));
        return label;
    }

    private JButton createButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(110, 34));
        return button;
    }

    private void onSave() {
        String title = titleField.getText().trim();
        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Task title cannot be empty.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );
            titleField.requestFocusInWindow();
            return;
        }

        String dateText = dueDateField.getText().trim();
        if (dateText.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Due date cannot be empty. Use YYYY-MM-DD format.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );
            dueDateField.requestFocusInWindow();
            return;
        }

        try {
            LocalDate.parse(dateText);
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Invalid due date. Please use YYYY-MM-DD format (e.g., 2026-12-01).",
                    "Invalid Date",
                    JOptionPane.WARNING_MESSAGE
            );
            dueDateField.requestFocusInWindow();
            return;
        }

        saved = true;
        dispose();
    }

    public boolean isSaved() {
        return saved;
    }

    public String getTaskTitle() {
        return titleField.getText().trim();
    }

    public String getTaskDescription() {
        return descriptionArea.getText().trim();
    }

    public String getTaskPriority() {
        return (String) priorityCombo.getSelectedItem();
    }

    public String getTaskStatus() {
        return (String) statusCombo.getSelectedItem();
    }

    public LocalDate getTaskDueDate() {
        return LocalDate.parse(dueDateField.getText().trim());
    }
}

