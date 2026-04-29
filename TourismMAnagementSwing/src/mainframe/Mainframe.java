package ui;

import dao.PackageDAO;
import model.TourPackage;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame {

    private PackageDAO dao = new PackageDAO();
    private JTextArea displayArea;

    public MainFrame() {
        setTitle("Tourism Management System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Menu");

        JMenuItem add = new JMenuItem("Add Package");
        JMenuItem view = new JMenuItem("View Packages");
        JMenuItem delete = new JMenuItem("Delete Package");

        menu.add(add);
        menu.add(view);
        menu.add(delete);

        menuBar.add(menu);
        setJMenuBar(menuBar);

        displayArea = new JTextArea();
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        // Actions
        add.addActionListener(e -> addPackage());
        view.addActionListener(e -> viewPackages());
        delete.addActionListener(e -> deletePackage());
    }

    private void addPackage() {
        String name = JOptionPane.showInputDialog("Package Name:");
        String destination = JOptionPane.showInputDialog("Destination:");
        double price = Double.parseDouble(JOptionPane.showInputDialog("Price:"));
        int duration = Integer.parseInt(JOptionPane.showInputDialog("Duration (days):"));

        dao.addPackage(new TourPackage(name, destination, price, duration));
        JOptionPane.showMessageDialog(this, "Package Added!");
    }

    private void viewPackages() {
        List<TourPackage> list = dao.getAllPackages();

        System.out.println("Packages fetched: " + list.size()); // DEBUG

        displayArea.setText("");

        for (TourPackage p : list) {
            displayArea.append(
                p.getName() + " | " +
                p.getDestination() + " | ₹" +
                p.getPrice() + " | " +
                p.getDuration() + " days\n"
            );
        }
    }

    private void deletePackage() {
        int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Package ID:"));
        dao.deletePackage(id);
        JOptionPane.showMessageDialog(this, "Deleted!");
    }
}