package view;

import model.Employee;
import model.Task;
import utils.EmployeeFileHandler;
import utils.TaskFileHandler;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame {

    private boolean darkMode = false;

    private JPanel mainPanel;
    private JLabel titleLabel;
    private JButton addEmployeeButton, showEmployeesButton, searchEmployeeButton;
    private JButton deleteEmployeeButton, addTaskButton, showTasksButton;
    private JButton reportsButton, exitButton, darkModeButton;

    public MainFrame() {

        setTitle("Task Management System");
        setSize(650, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        mainPanel = new JPanel();
        mainPanel.setLayout(null);
        setContentPane(mainPanel);

        // Title
        titleLabel = new JLabel("Task Management System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setBounds(100, 20, 400, 40);
        mainPanel.add(titleLabel);

        // Buttons
        addEmployeeButton    = new JButton("Add Employee");
        showEmployeesButton  = new JButton("Show Employees");
        searchEmployeeButton = new JButton("Search Employee");
        deleteEmployeeButton = new JButton("Delete Employee");
        addTaskButton        = new JButton("Add Task");
        showTasksButton      = new JButton("Show Tasks");
        reportsButton        = new JButton("Reports");
        exitButton           = new JButton("Exit");
        darkModeButton       = new JButton("🌙 Dark Mode");

        int x = 200, w = 200, h = 40;
        addEmployeeButton.setBounds(x, 80, w, h);
        showEmployeesButton.setBounds(x, 130, w, h);
        searchEmployeeButton.setBounds(x, 180, w, h);
        deleteEmployeeButton.setBounds(x, 230, w, h);
        addTaskButton.setBounds(x, 280, w, h);
        showTasksButton.setBounds(x, 330, w, h);
        reportsButton.setBounds(x, 380, w, h);
        exitButton.setBounds(x, 430, w, h);
        darkModeButton.setBounds(x, 490, w, h);

        mainPanel.add(addEmployeeButton);
        mainPanel.add(showEmployeesButton);
        mainPanel.add(searchEmployeeButton);
        mainPanel.add(deleteEmployeeButton);
        mainPanel.add(addTaskButton);
        mainPanel.add(showTasksButton);
        mainPanel.add(reportsButton);
        mainPanel.add(exitButton);
        mainPanel.add(darkModeButton);

        applyTheme();

        // ── Dark Mode Toggle ──
        darkModeButton.addActionListener(e -> {
            darkMode = !darkMode;
            applyTheme();
        });

        // ── Add Employee ──
        addEmployeeButton.addActionListener(e -> {
            try {
                int id         = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Employee ID:"));
                String name    = JOptionPane.showInputDialog(this, "Enter Employee Name:");
                int age        = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Employee Age:"));
                String dept    = JOptionPane.showInputDialog(this, "Enter Department:");
                String role    = JOptionPane.showInputDialog(this, "Enter Role:");
                double salary  = Double.parseDouble(JOptionPane.showInputDialog(this, "Enter Salary:"));
                Employee emp   = new Employee(id, name, age, dept, role, salary);
                EmployeeFileHandler.saveEmployee(emp);
                JOptionPane.showMessageDialog(this, "Employee added successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input. Please try again.");
            }
        });

        // ── Show Employees ──
        showEmployeesButton.addActionListener(e -> {
            List<Employee> employees = EmployeeFileHandler.loadAllEmployees();
            if (employees.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No employees found.");
                return;
            }
            String[] columns = {"ID", "Name", "Age", "Department", "Role", "Salary"};
            DefaultTableModel model = new DefaultTableModel(columns, 0);
            for (Employee emp : employees) {
                model.addRow(new Object[]{
                    emp.getId(), emp.getName(), emp.getAge(),
                    emp.getDepartment(), emp.getRole(), emp.getSalary()
                });
            }
            JTable table = new JTable(model);
            styleTable(table);
            JOptionPane.showMessageDialog(this, new JScrollPane(table), "All Employees", JOptionPane.PLAIN_MESSAGE);
        });

        // ── Search Employee ──
        searchEmployeeButton.addActionListener(e -> {
            try {
                int id = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Employee ID to search:"));
                Employee emp = EmployeeFileHandler.searchEmployeeById(id);
                if (emp != null) {
                    JOptionPane.showMessageDialog(this, emp.displayInfo(), "Employee Found", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Employee not found.", "Search Result", JOptionPane.WARNING_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input.");
            }
        });

        // ── Delete Employee ──
        deleteEmployeeButton.addActionListener(e -> {
            try {
                int id = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Employee ID to delete:"));
                int confirm = JOptionPane.showConfirmDialog(this,
                        "Are you sure you want to delete employee ID " + id + "?",
                        "Confirm Delete", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    boolean deleted = EmployeeFileHandler.deleteEmployeeById(id);
                    if (deleted) JOptionPane.showMessageDialog(this, "Employee deleted successfully.");
                    else JOptionPane.showMessageDialog(this, "Employee not found.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input.");
            }
        });

        // ── Add Task ──
        addTaskButton.addActionListener(e -> {
            try {
                int taskId        = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Task ID:"));
                String taskTitle  = JOptionPane.showInputDialog(this, "Enter Task Title:");
                String desc       = JOptionPane.showInputDialog(this, "Enter Description:");
                String[] statuses = {"Pending", "In Progress", "Completed"};
                String status     = (String) JOptionPane.showInputDialog(this, "Select Status:",
                        "Status", JOptionPane.QUESTION_MESSAGE, null, statuses, statuses[0]);
                String[] priorities = {"Low", "Medium", "High"};
                String priority   = (String) JOptionPane.showInputDialog(this, "Select Priority:",
                        "Priority", JOptionPane.QUESTION_MESSAGE, null, priorities, priorities[1]);
                String empName    = JOptionPane.showInputDialog(this, "Enter Assigned Employee Name:");
                Task task = new Task(taskId, taskTitle, desc, status, priority, empName);
                TaskFileHandler.saveTask(task);
                JOptionPane.showMessageDialog(this, "Task added successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input. Please try again.");
            }
        });

        // ── Show Tasks ──
        showTasksButton.addActionListener(e -> {
            List<Task> tasks = TaskFileHandler.loadAllTasks();
            if (tasks.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No tasks found.");
                return;
            }
            String[] columns = {"ID", "Title", "Description", "Status", "Priority", "Employee"};
            DefaultTableModel model = new DefaultTableModel(columns, 0);
            for (Task t : tasks) {
                model.addRow(new Object[]{
                    t.getTaskId(), t.getTitle(), t.getDescription(),
                    t.getStatus(), t.getPriority(), t.getAssignedEmployee()
                });
            }
            JTable table = new JTable(model);
            table.setPreferredScrollableViewportSize(new Dimension(550, 200));
            styleTable(table);
            JOptionPane.showMessageDialog(this, new JScrollPane(table), "All Tasks", JOptionPane.PLAIN_MESSAGE);
        });

        // ── Reports ──
        reportsButton.addActionListener(e -> {
            int totalEmployees = EmployeeFileHandler.countEmployees();
            int totalTasks     = TaskFileHandler.countTasks();
            int pending        = TaskFileHandler.countByStatus("Pending");
            int inProgress     = TaskFileHandler.countByStatus("In Progress");
            int completed      = TaskFileHandler.countByStatus("Completed");
            List<Employee> employees = EmployeeFileHandler.loadAllEmployees();
            double avgSalary = 0;
            if (!employees.isEmpty()) {
                double total = 0;
                for (Employee emp : employees) total += emp.getSalary();
                avgSalary = total / employees.size();
            }
            String report =
                "========== SYSTEM REPORT ==========\n" +
                "Total Employees   : " + totalEmployees + "\n" +
                "Average Salary    : " + String.format("%.2f", avgSalary) + "\n" +
                "------------------------------------\n" +
                "Total Tasks       : " + totalTasks + "\n" +
                "  - Pending       : " + pending + "\n" +
                "  - In Progress   : " + inProgress + "\n" +
                "  - Completed     : " + completed + "\n" +
                "====================================";
            JOptionPane.showMessageDialog(this, report, "System Report", JOptionPane.INFORMATION_MESSAGE);
        });

        // ── Exit ──
        exitButton.addActionListener(e -> System.exit(0));
    }

    private void applyTheme() {
        if (darkMode) {
            mainPanel.setBackground(new Color(30, 30, 30));
            titleLabel.setForeground(Color.WHITE);
            darkModeButton.setText("☀️ Light Mode");
            darkModeButton.setBackground(new Color(200, 200, 200));
            darkModeButton.setForeground(Color.BLACK);
            JButton[] buttons = {addEmployeeButton, showEmployeesButton,
                searchEmployeeButton, deleteEmployeeButton, addTaskButton,
                showTasksButton, reportsButton, exitButton};
            for (JButton btn : buttons) {
                btn.setBackground(new Color(55, 55, 55));
                btn.setForeground(Color.WHITE);
            }
        } else {
            mainPanel.setBackground(new Color(240, 240, 240));
            titleLabel.setForeground(Color.BLACK);
            darkModeButton.setText("🌙 Dark Mode");
            darkModeButton.setBackground(new Color(50, 50, 50));
            darkModeButton.setForeground(Color.WHITE);
            JButton[] buttons = {addEmployeeButton, showEmployeesButton,
                searchEmployeeButton, deleteEmployeeButton, addTaskButton,
                showTasksButton, reportsButton, exitButton};
            for (JButton btn : buttons) {
                btn.setBackground(new Color(100, 149, 237));
                btn.setForeground(Color.WHITE);
            }
        }
        mainPanel.repaint();
    }

    private void styleTable(JTable table) {
        if (darkMode) {
            table.setBackground(new Color(50, 50, 50));
            table.setForeground(Color.WHITE);
            table.setGridColor(new Color(80, 80, 80));
            table.getTableHeader().setBackground(new Color(30, 30, 30));
            table.getTableHeader().setForeground(Color.WHITE);
        } else {
            table.setBackground(Color.WHITE);
            table.setForeground(Color.BLACK);
            table.setGridColor(new Color(200, 200, 200));
            table.getTableHeader().setBackground(new Color(100, 149, 237));
            table.getTableHeader().setForeground(Color.WHITE);
        }
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.setFont(new Font("Arial", Font.PLAIN, 13));
    }
}