package meditrack.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import meditrack.dao.AppointmentDAO;
import meditrack.model.Appointment;

public class AppointmentFrame extends JFrame {
    JTextField id, patientId, doctorId, date, time, status;
    DefaultTableModel model;
    public AppointmentFrame(){
        setTitle("Appointment Booking"); setSize(750,450); setLocationRelativeTo(null); setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); setLayout(new BorderLayout());
        JPanel form=new JPanel(new GridLayout(6,2,5,5)); id=new JTextField(); id.setEditable(false); patientId=new JTextField(); doctorId=new JTextField(); date=new JTextField(); time=new JTextField(); status=new JTextField("Booked");
        form.add(new JLabel("ID")); form.add(id); form.add(new JLabel("Patient ID")); form.add(patientId); form.add(new JLabel("Doctor ID")); form.add(doctorId); form.add(new JLabel("Date")); form.add(date); form.add(new JLabel("Time")); form.add(time); form.add(new JLabel("Status")); form.add(status); add(form,BorderLayout.NORTH);
        model=new DefaultTableModel(new String[]{"ID","Patient ID","Doctor ID","Date","Time","Status"},0); JTable table=new JTable(model); add(new JScrollPane(table),BorderLayout.CENTER);
        JPanel buttons=new JPanel(); JButton book=new JButton("Book"); JButton cancel=new JButton("Cancel Selected"); JButton refresh=new JButton("Refresh"); JButton back=new JButton("Back"); buttons.add(book); buttons.add(cancel); buttons.add(refresh); buttons.add(back); add(buttons,BorderLayout.SOUTH);
        book.addActionListener(e->book()); cancel.addActionListener(e->{int r=table.getSelectedRow(); if(r>=0){AppointmentDAO.cancel(model.getValueAt(r,0).toString()); load();}}); refresh.addActionListener(e->load()); back.addActionListener(e->{new DashboardFrame().setVisible(true); dispose();}); load();
    }
    void book(){ if(patientId.getText().isEmpty()||doctorId.getText().isEmpty()){JOptionPane.showMessageDialog(this,"Patient ID and Doctor ID required"); return;} AppointmentDAO.add(new Appointment(AppointmentDAO.nextId(), patientId.getText(), doctorId.getText(), date.getText(), time.getText(), status.getText())); clear(); load(); JOptionPane.showMessageDialog(this,"Appointment booked"); }
    void load(){ model.setRowCount(0); for(String[] r:AppointmentDAO.getAll()) if(r.length>=6) model.addRow(r); id.setText(String.valueOf(AppointmentDAO.nextId())); }
    void clear(){ patientId.setText(""); doctorId.setText(""); date.setText(""); time.setText(""); status.setText("Booked"); }
}
