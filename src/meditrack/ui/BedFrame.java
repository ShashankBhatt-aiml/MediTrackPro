package meditrack.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import meditrack.dao.BedDAO;
import meditrack.model.Bed;

public class BedFrame extends JFrame {
    JTextField id, bedNumber, wardType, status, patientId;
    DefaultTableModel model;
    public BedFrame(){
        setTitle("Bed Management"); setSize(750,450); setLocationRelativeTo(null); setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); setLayout(new BorderLayout());
        JPanel form=new JPanel(new GridLayout(5,2,5,5)); id=new JTextField(); id.setEditable(false); bedNumber=new JTextField(); wardType=new JTextField(); status=new JTextField("Available"); patientId=new JTextField();
        form.add(new JLabel("ID")); form.add(id); form.add(new JLabel("Bed Number")); form.add(bedNumber); form.add(new JLabel("Ward Type")); form.add(wardType); form.add(new JLabel("Status")); form.add(status); form.add(new JLabel("Patient ID")); form.add(patientId); add(form,BorderLayout.NORTH);
        model=new DefaultTableModel(new String[]{"ID","Bed Number","Ward Type","Status","Patient ID"},0); JTable table=new JTable(model); add(new JScrollPane(table),BorderLayout.CENTER);
        JPanel buttons=new JPanel(); JButton add=new JButton("Add Bed"); JButton assign=new JButton("Assign Selected"); JButton discharge=new JButton("Discharge Selected"); JButton refresh=new JButton("Refresh"); JButton back=new JButton("Back"); buttons.add(add); buttons.add(assign); buttons.add(discharge); buttons.add(refresh); buttons.add(back); add(buttons,BorderLayout.SOUTH);
        add.addActionListener(e->addBed()); assign.addActionListener(e->{int r=table.getSelectedRow(); if(r>=0){String pid=JOptionPane.showInputDialog(this,"Enter Patient ID"); if(pid!=null) BedDAO.assign(model.getValueAt(r,0).toString(), pid); load();}}); discharge.addActionListener(e->{int r=table.getSelectedRow(); if(r>=0){BedDAO.discharge(model.getValueAt(r,0).toString()); load();}}); refresh.addActionListener(e->load()); back.addActionListener(e->{new DashboardFrame().setVisible(true); dispose();}); load();
    }
    void addBed(){ if(bedNumber.getText().isEmpty()){JOptionPane.showMessageDialog(this,"Bed number required"); return;} BedDAO.add(new Bed(BedDAO.nextId(), bedNumber.getText(), wardType.getText(), status.getText(), patientId.getText())); clear(); load(); JOptionPane.showMessageDialog(this,"Bed added"); }
    void load(){ model.setRowCount(0); for(String[] r:BedDAO.getAll()) if(r.length>=5) model.addRow(r); id.setText(String.valueOf(BedDAO.nextId())); }
    void clear(){ bedNumber.setText(""); wardType.setText(""); status.setText("Available"); patientId.setText(""); }
}
