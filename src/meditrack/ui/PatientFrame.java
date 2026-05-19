package meditrack.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import meditrack.dao.PatientDAO;
import meditrack.model.Patient;

public class PatientFrame extends JFrame {
    JTextField id, name, age, gender, phone, disease, address;
    DefaultTableModel model;

    public PatientFrame() {
        setTitle("Patient Management"); setSize(800, 500); setLocationRelativeTo(null); setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        JPanel form = new JPanel(new GridLayout(7, 2, 5, 5));
        id = new JTextField(); id.setEditable(false); id.setText(String.valueOf(PatientDAO.nextId()));
        name = new JTextField(); age = new JTextField(); gender = new JTextField(); phone = new JTextField(); disease = new JTextField(); address = new JTextField();
        form.add(new JLabel("ID")); form.add(id); form.add(new JLabel("Name")); form.add(name); form.add(new JLabel("Age")); form.add(age);
        form.add(new JLabel("Gender")); form.add(gender); form.add(new JLabel("Phone")); form.add(phone); form.add(new JLabel("Disease")); form.add(disease); form.add(new JLabel("Address")); form.add(address);
        add(form, BorderLayout.NORTH);
        model = new DefaultTableModel(new String[]{"ID","Name","Age","Gender","Phone","Disease","Address"}, 0);
        JTable table = new JTable(model); add(new JScrollPane(table), BorderLayout.CENTER);
        JPanel buttons = new JPanel(); JButton add = new JButton("Add"); JButton delete = new JButton("Delete Selected"); JButton refresh = new JButton("Refresh"); JButton back = new JButton("Back");
        buttons.add(add); buttons.add(delete); buttons.add(refresh); buttons.add(back); add(buttons, BorderLayout.SOUTH);
        add.addActionListener(e -> addPatient());
        delete.addActionListener(e -> { int r = table.getSelectedRow(); if(r>=0){ PatientDAO.delete(model.getValueAt(r,0).toString()); load(); }});
        refresh.addActionListener(e -> load());
        back.addActionListener(e -> { new DashboardFrame().setVisible(true); dispose(); });
        load();
    }
    void addPatient(){
        if(name.getText().trim().isEmpty()){ JOptionPane.showMessageDialog(this,"Name is required"); return; }
        PatientDAO.add(new Patient(PatientDAO.nextId(), name.getText(), age.getText(), gender.getText(), phone.getText(), disease.getText(), address.getText()));
        clear(); load(); JOptionPane.showMessageDialog(this,"Patient added");
    }
    void load(){ model.setRowCount(0); for(String[] r: PatientDAO.getAll()) if(r.length>=7) model.addRow(r); id.setText(String.valueOf(PatientDAO.nextId())); }
    void clear(){ name.setText(""); age.setText(""); gender.setText(""); phone.setText(""); disease.setText(""); address.setText(""); }
}
