package views;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import models.*;
import controllers.*;

public class ViewWithdrawFrame extends JFrame implements ActionListener
{
	private JLabel titleLabel;
	private JButton viewWithdrawBtn, viewDepositBtn, viewTransferBtn, backBtn;
	private JTable withdrawTable;
	private JScrollPane withdrawTableSP;
	private JPanel panel;
	private User u;
	
	public ViewWithdrawFrame(User u)
	{
		super("View Withdraw Frame");
		this.setSize(800, 600);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		this.panel= new JPanel();
		this.panel.setLayout(null);
		
		this.titleLabel=new JLabel("Withdraws");
		this.titleLabel.setBounds(50, 50, 200, 30);
		this.titleLabel.setFont(new Font("Default", Font.BOLD, 20));
		this.panel.add(titleLabel);
		
		this.viewWithdrawBtn=new JButton("View Withdraws");
		this.viewWithdrawBtn.setBounds(50, 100, 150, 30);
		this.viewWithdrawBtn.addActionListener(this);
		this.panel.add(viewWithdrawBtn);
		
		this.viewDepositBtn=new JButton("View Deposits");
		this.viewDepositBtn.setBounds(220, 100, 150, 30);
		this.viewDepositBtn.addActionListener(this);
		this.panel.add(viewDepositBtn);
		
		this.viewTransferBtn=new JButton("View Transfers");
		this.viewTransferBtn.setBounds(390, 100, 150, 30);
		this.viewTransferBtn.addActionListener(this);
		this.panel.add(viewTransferBtn);
		
		this.backBtn=new JButton("Back");
		this.backBtn.setBounds(560, 100, 150, 30);
		this.backBtn.addActionListener(this);
		this.panel.add(backBtn);
		
		MoneyWithdrawController mwc=new MoneyWithdrawController();
		MoneyWithdraw[] moneyWithdrawList=mwc.getAllMoneyWithdraw();
		String moneyWithdrawData[][]=new String[moneyWithdrawList.length][6];
		
		for(int i=0; i<moneyWithdrawList.length; i++)
		{
			if(moneyWithdrawList[i]!=null)
			{
				moneyWithdrawData[i][0]=moneyWithdrawList[i].getMoneyWithdrawId();
				moneyWithdrawData[i][1]=moneyWithdrawList[i].getAtmId();
				moneyWithdrawData[i][2]=moneyWithdrawList[i].getAccountId();
				moneyWithdrawData[i][3]=moneyWithdrawList[i].getUserId();
				moneyWithdrawData[i][4]=String.valueOf(moneyWithdrawList[i].getMoneyWithdrawAmount());
				moneyWithdrawData[i][5]=moneyWithdrawList[i].getMoneyWithdrawDate();
			}
		}
		
		String head[]={"Withdraw Id","Atm Id","Account Id","User Id","Amount","Date"};
		
		this.withdrawTable=new JTable(moneyWithdrawData, head);
		this.withdrawTableSP=new JScrollPane(withdrawTable);
		this.withdrawTableSP.setBounds(50, 200, 700, 400);
		this.withdrawTable.setEnabled(false);
		this.panel.add(withdrawTableSP);
		
		this.panel.revalidate();
		this.panel.repaint();
		
		this.add(panel);
		
		this.u=u;
		
		this.add(panel);
		this.u=u;
		
	}
	
	public void actionPerformed(ActionEvent ae)
	{
		String command= ae.getActionCommand();
		
		if(viewWithdrawBtn.getText().equals(command))
		{
			ViewWithdrawFrame vwf=new ViewWithdrawFrame(this.u);
			this.setVisible(false);
			vwf.setVisible(true);
		}
		if(viewDepositBtn.getText().equals(command))
		{
			ViewDepositFrame vdf=new ViewDepositFrame(this.u);
			this.setVisible(false);
			vdf.setVisible(true);
		}
		if(viewTransferBtn.getText().equals(command))
		{
			ViewTransferFrame vtf=new ViewTransferFrame(this.u);
			this.setVisible(false);
			vtf.setVisible(true);
		}
		if(backBtn.getText().equals(command))
		{
			if(u.getRole()==1)
			{
				AdminPanelFrame apf=new AdminPanelFrame(this.u);
				this.setVisible(false);
				apf.setVisible(true);
			}
			else if(u.getRole()==2)
			{
				EmployeePanelFrame epf=new EmployeePanelFrame(this.u);
				this.setVisible(false);
				epf.setVisible(true);
			}
		}
	}
}