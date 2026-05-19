package meditrack.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import meditrack.dao.BillDAO;
import meditrack.model.Bill;

public class BillingFrame extends JFrame {
    JTextField id, patientId, appointmentFee, bedCharges, medicineCharges, total, date;
    DefaultTableModel model;
    public BillingFrame(){
        setTitle("Billing System"); setSize(800,500); setLocationRelativeTo(null); setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); setLayout(new BorderLayout());
        JPanel form=new JPanel(new GridLayout(7,2,5,5)); id=new JTextField(); id.setEditable(false); patientId=new JTextField(); appointmentFee=new JTextField(); bedCharges=new JTextField(); medicineCharges=new JTextField(); total=new JTextField(); total.setEditable(false); date=new JTextField();
        form.add(new JLabel("ID")); form.add(id); form.add(new JLabel("Patient ID")); form.add(patientId); form.add(new JLabel("Appointment Fee")); form.add(appointmentFee); form.add(new JLabel("Bed Charges")); form.add(bedCharges); form.add(new JLabel("Medicine Charges")); form.add(medicineCharges); form.add(new JLabel("Total")); form.add(total); form.add(new JLabel("Date")); form.add(date); add(form,BorderLayout.NORTH);
        model=new DefaultTableModel(new String[]{"ID","Patient ID","Appointment Fee","Bed Charges","Medicine Charges","Total","Date"},0); JTable table=new JTable(model); add(new JScrollPane(table),BorderLayout.CENTER);
        JPanel buttons=new JPanel(); JButton calc=new JButton("Calculate Total"); JButton save=new JButton("Save Bill"); JButton refresh=new JButton("Refresh"); JButton back=new JButton("Back"); buttons.add(calc); buttons.add(save); buttons.add(refresh); buttons.add(back); add(buttons,BorderLayout.SOUTH);
        calc.addActionListener(e->calculate()); save.addActionListener(e->save()); refresh.addActionListener(e->load()); back.addActionListener(e->{new DashboardFrame().setVisible(true); dispose();}); load();
    }
    void calculate(){ try{ double a=Double.parseDouble(appointmentFee.getText()); double b=Double.parseDouble(bedCharges.getText()); double c=Double.parseDouble(medicineCharges.getText()); total.setText(String.valueOf(a+b+c)); }catch(Exception e){ JOptionPane.showMessageDialog(this,"Enter valid charges"); } }
    void save(){ if(patientId.getText().isEmpty()){JOptionPane.showMessageDialog(this,"Patient ID required"); return;} calculate(); if(total.getText().isEmpty()) return; BillDAO.add(new Bill(BillDAO.nextId(), patientId.getText(), appointmentFee.getText(), bedCharges.getText(), medicineCharges.getText(), total.getText(), date.getText())); clear(); load(); JOptionPane.showMessageDialog(this,"Bill saved"); }
    void load(){ model.setRowCount(0); for(String[] r:BillDAO.getAll()) if(r.length>=7) model.addRow(r); id.setText(String.valueOf(BillDAO.nextId())); }
    void clear(){ patientId.setText(""); appointmentFee.setText(""); bedCharges.setText(""); medicineCharges.setText(""); total.setText(""); date.setText(""); }
}
