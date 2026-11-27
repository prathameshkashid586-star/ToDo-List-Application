package todoapp;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

/**
 * Main Swing GUI window for the To-Do List Application.
 * Features a left navigation panel, a 4-card dashboard summary,
 * a neat JTable for displaying tasks, and working action buttons.
 */
public class TodoAppFrame extends JFrame {
    private static final Color SIDEBAR_BG = new Color(30, 41, 59);
    private static final Color SIDEBAR_ACTIVE = new Color(51, 65, 85);
    private static final Color MAIN_BG = new Color(248, 250, 252);
    private static final Color BORDER_COLOR = new Color(226, 232, 240);

    private static final String VIEW_DASHBOARD = "Dashboard";
    private static final String VIEW_ALL = "All Tasks";
    private static final String VIEW_PENDING = "Pending Tasks";
    private static final String VIEW_COMPLETED = "Completed Tasks";
    private static final String VIEW_UPCOMING = "Upcoming Tasks";
    private static final String VIEW_OVERDUE = "Overdue Tasks";

    private final TaskManager taskManager;
    private final Map<String, JButton> navButtons = new HashMap<>();

    private String currentView = VIEW_DASHBOARD;

    private JLabel headerTitleLabel;
    private JLabel totalCountLabel;
    private JLabel completedCountLabel;
    private JLabel pendingCountLabel;
    private JLabel overdueCountLabel;

    private DefaultTableModel tableModel;
    private JTable taskTable;

    public TodoAppFrame(TaskManager taskManager) {
        this.taskManager = taskManager;
        initializeFrame();
        buildLayout();
        switchView(VIEW_DASHBOARD);
    }

    private void initializeFrame() {
        setTitle("To-Do List Application - S.Y. B.Tech OOP Mini Project");
        setSize(1060, 660);
        setMinimumSize(new Dimension(900, 560));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
    }

    private void buildLayout() {
        add(createSidebar(), BorderLayout.WEST);
        add(createMainContent(), BorderLayout.CENTER);
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(SIDEBAR_BG);
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20, 14, 20, 14));

        JLabel appTitle = new JLabel("To-Do Manager");
        appTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        appTitle.setForeground(Color.WHITE);
        appTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel appSubtitle = new JLabel("OOP Mini Project");
        appSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        appSubtitle.setForeground(new Color(148, 163, 184));
        appSubtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(appTitle);
        sidebar.add(Box.createRigidArea(new Dimension(0, 4)));
        sidebar.add(appSubtitle);
        sidebar.add(Box.createRigidArea(new Dimension(0, 26)));

        String[] views = {
            VIEW_DASHBOARD,
            VIEW_ALL,
            VIEW_PENDING,
            VIEW_COMPLETED,
            VIEW_UPCOMING,
            VIEW_OVERDUE
        };

        for (String view : views) {
            JButton btn = createNavButton(view);
            navButtons.put(view, btn);
            sidebar.add(btn);
            sidebar.add(Box.createRigidArea(new Dimension(0, 8)));
        }

        sidebar.add(Box.createVerticalGlue());

        JLabel footerLabel = new JLabel("Local Storage: tasks.txt");
        footerLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        footerLabel.setForeground(new Color(148, 163, 184));
        footerLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(footerLabel);

        return sidebar;
    }

    private JButton createNavButton(String viewName) {
        JButton button = new JButton(viewName);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(SIDEBAR_BG);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        button.setPreferredSize(new Dimension(190, 40));
        button.setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);

        button.addActionListener(e -> switchView(viewName));
        return button;
    }

    private JPanel createMainContent() {
        JPanel mainPanel = new JPanel(new BorderLayout(0, 14));
        mainPanel.setBackground(MAIN_BG);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));

        // Top section: Header + Dashboard Cards
        JPanel topPanel = new JPanel(new BorderLayout(0, 14));
        topPanel.setBackground(MAIN_BG);
        topPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        topPanel.add(createDashboardCardsPanel(), BorderLayout.CENTER);

        // Center section: Task Table
        JScrollPane tableScrollPane = createTaskTablePanel();

        // Bottom section: Action Buttons
        JPanel actionBar = createActionBar();

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(tableScrollPane, BorderLayout.CENTER);
        mainPanel.add(actionBar, BorderLayout.SOUTH);

        return mainPanel;
    }

    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(MAIN_BG);

        headerTitleLabel = new JLabel(VIEW_DASHBOARD);
        headerTitleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        headerTitleLabel.setForeground(new Color(15, 23, 42));

        JLabel dateLabel = new JLabel("Today: " + LocalDate.now());
        dateLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        dateLabel.setForeground(new Color(100, 116, 139));

        header.add(headerTitleLabel, BorderLayout.WEST);
        header.add(dateLabel, BorderLayout.EAST);
        return header;
    }

    private JPanel createDashboardCardsPanel() {
        JPanel cardsPanel = new JPanel(new GridLayout(1, 4, 14, 0));
        cardsPanel.setBackground(MAIN_BG);

        totalCountLabel = new JLabel("0");
        completedCountLabel = new JLabel("0");
        pendingCountLabel = new JLabel("0");
        overdueCountLabel = new JLabel("0");

        cardsPanel.add(createSummaryCard("Total Tasks", totalCountLabel, new Color(59, 130, 246), VIEW_ALL));
        cardsPanel.add(createSummaryCard("Completed", completedCountLabel, new Color(16, 185, 129), VIEW_COMPLETED));
        cardsPanel.add(createSummaryCard("Pending", pendingCountLabel, new Color(245, 158, 11), VIEW_PENDING));
        cardsPanel.add(createSummaryCard("Overdue", overdueCountLabel, new Color(239, 68, 68), VIEW_OVERDUE));

        return cardsPanel;
    }

    private JPanel createSummaryCard(String title, JLabel valueLabel, Color accentColor, String targetView) {
        JPanel card = new JPanel(new BorderLayout(0, 6));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 4, 0, 0, accentColor),
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER_COLOR, 1),
                        BorderFactory.createEmptyBorder(12, 14, 12, 14)
                )
        ));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                switchView(targetView);
            }
        });

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        titleLabel.setForeground(new Color(100, 116, 139));

        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        valueLabel.setForeground(new Color(15, 23, 42));

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        return card;
    }

    private JScrollPane createTaskTablePanel() {
        String[] columns = {"ID", "Title", "Description", "Priority", "Due Date", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        taskTable = new JTable(tableModel);
        taskTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        taskTable.setRowHeight(32);
        taskTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        taskTable.setShowGrid(true);
        taskTable.setGridColor(BORDER_COLOR);
        taskTable.setFillsViewportHeight(true);

        JTableHeader header = taskTable.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(new Color(241, 245, 249));
        header.setForeground(new Color(30, 41, 59));
        header.setPreferredSize(new Dimension(0, 36));
        header.setReorderingAllowed(false);

        // Column widths
        taskTable.getColumnModel().getColumn(0).setPreferredWidth(45);
        taskTable.getColumnModel().getColumn(0).setMaxWidth(60);
        taskTable.getColumnModel().getColumn(1).setPreferredWidth(180);
        taskTable.getColumnModel().getColumn(2).setPreferredWidth(280);
        taskTable.getColumnModel().getColumn(3).setPreferredWidth(90);
        taskTable.getColumnModel().getColumn(4).setPreferredWidth(110);
        taskTable.getColumnModel().getColumn(5).setPreferredWidth(120);

        taskTable.setDefaultRenderer(Object.class, new TaskTableCellRenderer());

        // Double-click row to edit task
        taskTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && taskTable.getSelectedRow() != -1) {
                    onEditTask();
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(taskTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER_COLOR, 1));
        return scrollPane;
    }

    private JPanel createActionBar() {
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        actionPanel.setBackground(MAIN_BG);

        JButton addButton = createActionButton("Add Task", new Color(37, 99, 235));
        addButton.addActionListener(e -> onAddTask());

        JButton editButton = createActionButton("Edit Task", new Color(79, 70, 229));
        editButton.addActionListener(e -> onEditTask());

        JButton deleteButton = createActionButton("Delete Task", new Color(220, 38, 38));
        deleteButton.addActionListener(e -> onDeleteTask());

        JButton completeButton = createActionButton("Mark Completed", new Color(16, 185, 129));
        completeButton.addActionListener(e -> onUpdateStatus(Task.STATUS_COMPLETED));

        JButton pendingButton = createActionButton("Mark Pending", new Color(217, 119, 6));
        pendingButton.addActionListener(e -> onUpdateStatus(Task.STATUS_PENDING));

        actionPanel.add(addButton);
        actionPanel.add(editButton);
        actionPanel.add(deleteButton);
        actionPanel.add(completeButton);
        actionPanel.add(pendingButton);

        return actionPanel;
    }

    private JButton createActionButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(138, 36));
        return button;
    }

    private void switchView(String viewName) {
        currentView = viewName;
        headerTitleLabel.setText(viewName);

        for (Map.Entry<String, JButton> entry : navButtons.entrySet()) {
            if (entry.getKey().equals(viewName)) {
                entry.getValue().setBackground(SIDEBAR_ACTIVE);
            } else {
                entry.getValue().setBackground(SIDEBAR_BG);
            }
        }
        refreshUI();
    }

    private void refreshUI() {
        // Update dashboard summary cards
        totalCountLabel.setText(String.valueOf(taskManager.getTotalCount()));
        completedCountLabel.setText(String.valueOf(taskManager.getCompletedCount()));
        pendingCountLabel.setText(String.valueOf(taskManager.getPendingCount()));
        overdueCountLabel.setText(String.valueOf(taskManager.getOverdueCount()));

        // Load tasks for the active view
        List<Task> tasksToShow;
        switch (currentView) {
            case VIEW_PENDING:
                tasksToShow = taskManager.getPendingTasks();
                break;
            case VIEW_COMPLETED:
                tasksToShow = taskManager.getCompletedTasks();
                break;
            case VIEW_UPCOMING:
                tasksToShow = taskManager.getUpcomingTasks();
                break;
            case VIEW_OVERDUE:
                tasksToShow = taskManager.getOverdueTasks();
                break;
            case VIEW_DASHBOARD:
            case VIEW_ALL:
            default:
                tasksToShow = taskManager.getAllTasks();
                break;
        }

        tableModel.setRowCount(0);
        for (Task task : tasksToShow) {
            String displayStatus = task.isOverdue() ? "Overdue" : task.getStatus();
            tableModel.addRow(new Object[] {
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getPriority(),
                task.getDueDate().toString(),
                displayStatus
            });
        }
    }

    private Task getSelectedTask() {
        int selectedRow = taskTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a task from the table first.",
                    "No Task Selected",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return null;
        }
        int taskId = (int) tableModel.getValueAt(selectedRow, 0);
        return taskManager.findTaskById(taskId);
    }

    private void onAddTask() {
        TaskDialog dialog = new TaskDialog(this, "Add New Task", null);
        dialog.setVisible(true);

        if (dialog.isSaved()) {
            taskManager.addTask(
                    dialog.getTaskTitle(),
                    dialog.getTaskDescription(),
                    dialog.getTaskPriority(),
                    dialog.getTaskDueDate()
            );
            refreshUI();
        }
    }

    private void onEditTask() {
        Task selected = getSelectedTask();
        if (selected == null) {
            return;
        }

        TaskDialog dialog = new TaskDialog(this, "Edit Task #" + selected.getId(), selected);
        dialog.setVisible(true);

        if (dialog.isSaved()) {
            taskManager.updateTask(
                    selected.getId(),
                    dialog.getTaskTitle(),
                    dialog.getTaskDescription(),
                    dialog.getTaskPriority(),
                    dialog.getTaskStatus(),
                    dialog.getTaskDueDate()
            );
            refreshUI();
        }
    }

    private void onDeleteTask() {
        Task selected = getSelectedTask();
        if (selected == null) {
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete \"" + selected.getTitle() + "\"?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            taskManager.deleteTask(selected.getId());
            refreshUI();
        }
    }

    private void onUpdateStatus(String newStatus) {
        Task selected = getSelectedTask();
        if (selected == null) {
            return;
        }

        taskManager.updateTaskStatus(selected.getId(), newStatus);
        refreshUI();
    }

    /**
     * Custom cell renderer for highlighting Priority and Status columns.
     */
    private static class TaskTableCellRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(
                JTable table, Object value, boolean isSelected,
                boolean hasFocus, int row, int column) {

            Component comp = super.getTableCellRendererComponent(
                    table, value, isSelected, hasFocus, row, column);

            setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));

            if (column == 0 || column == 3 || column == 4 || column == 5) {
                setHorizontalAlignment(SwingConstants.CENTER);
            } else {
                setHorizontalAlignment(SwingConstants.LEFT);
            }

            if (!isSelected) {
                comp.setBackground(row % 2 == 0 ? Color.WHITE : new Color(248, 250, 252));
                comp.setForeground(new Color(30, 41, 59));

                String text = value == null ? "" : value.toString();
                if (column == 3) {
                    if (Task.PRIORITY_HIGH.equalsIgnoreCase(text)) {
                        comp.setForeground(new Color(220, 38, 38));
                        setFont(getFont().deriveFont(Font.BOLD));
                    } else if (Task.PRIORITY_MEDIUM.equalsIgnoreCase(text)) {
                        comp.setForeground(new Color(217, 119, 6));
                        setFont(getFont().deriveFont(Font.BOLD));
                    } else if (Task.PRIORITY_LOW.equalsIgnoreCase(text)) {
                        comp.setForeground(new Color(16, 185, 129));
                        setFont(getFont().deriveFont(Font.BOLD));
                    }
                } else if (column == 5) {
                    if (Task.STATUS_COMPLETED.equalsIgnoreCase(text)) {
                        comp.setForeground(new Color(16, 185, 129));
                        setFont(getFont().deriveFont(Font.BOLD));
                    } else if ("Overdue".equalsIgnoreCase(text)) {
                        comp.setForeground(new Color(220, 38, 38));
                        setFont(getFont().deriveFont(Font.BOLD));
                    } else {
                        comp.setForeground(new Color(37, 99, 235));
                        setFont(getFont().deriveFont(Font.BOLD));
                    }
                }
            }
            return comp;
        }
    }
}

