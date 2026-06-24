package views;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import models.*;
import controllers.*;

public class CustomerViewWithdrawFrame extends JFrame implements ActionListener
{
	private JLabel titleLabel, accountLabel;
	private JButton viewWithdrawBtn, viewDepositBtn, viewTransferBtn, backBtn;
	private JComboBox accountCMB;
	private JTable withdrawTable;
	private JScrollPane withdrawTableSP;
	private JPanel panel;
	private User u;
	private Account a;
	
	public CustomerViewWithdrawFrame(User u, Account a)
	{
		super("Customer View Withdraw Frame");
		this.setSize(800, 600);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		this.panel= new JPanel();
		this.panel.setLayout(null);
		
		this.titleLabel=new JLabel("Withdraws");
		this.titleLabel.setBounds(50, 50, 200, 30);
		this.titleLabel.setFont(new Font("Default", Font.BOLD, 20));
		this.panel.add(titleLabel);
		
		this.accountLabel=new JLabel("Account: ");
		this.accountLabel.setBounds(300, 50, 100, 30);
		this.panel.add(accountLabel);
		
		AccountController acc=new AccountController();
		Account account[]=acc.searchAccountByUserId(u.getUserId());
		String accountNum[]=new String[account.length];
		
		for(int i=0; i<account.length; i++)
		{
			if(account[i]!=null)
			{
				accountNum[i]=account[i].getAccountNumber();
			}
		}
		
		this.accountCMB=new JComboBox(accountNum);
		this.accountCMB.setBounds(400, 50, 200, 30);
		this.panel.add(accountCMB);
		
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
		
		String accountId=a.getAccountId();
		
		MoneyWithdrawController mwc=new MoneyWithdrawController();
		MoneyWithdraw[] moneyWithdrawList=mwc.searchMoneyWithdrawByAccountId(accountId);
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
		this.a=a;
		
	}
	
	public void actionPerformed(ActionEvent ae)
	{
		String command= ae.getActionCommand();
		
		if(viewWithdrawBtn.getText().equals(command))
		{
			String accountNumber=accountCMB.getSelectedItem().toString();
			AccountController acc=new AccountController();
			a=acc.searchAccountByAccountNumber(accountNumber);
		
			String accountId=a.getAccountId();
		
			MoneyWithdrawController mwc=new MoneyWithdrawController();
			MoneyWithdraw[] moneyWithdrawList=mwc.searchMoneyWithdrawByAccountId(accountId);
			if(moneyWithdrawList==null)
			{
				JOptionPane.showMessageDialog(this,"No Withdraw Performed!");
				
				CustomerViewTransactionFrame cvwf=new CustomerViewTransactionFrame(this.u);
				this.setVisible(false);
				cvwf.setVisible(true);
			}
			else
			{
				CustomerViewWithdrawFrame vwf=new CustomerViewWithdrawFrame(this.u, this.a);
				this.setVisible(false);
				vwf.setVisible(true);
			}
		}
		if(viewDepositBtn.getText().equals(command))
		{
			String accountNumber=accountCMB.getSelectedItem().toString();
			AccountController acc=new AccountController();
			a=acc.searchAccountByAccountNumber(accountNumber);
		
			String accountId=a.getAccountId();
		
			MoneyDepositController mwc=new MoneyDepositController();
			MoneyDeposit[] moneyDepositList=mwc.searchMoneyDepositByAccountId(accountId);
			if(moneyDepositList==null)
			{
				JOptionPane.showMessageDialog(this,"No Deposit Performed!");
				
				CustomerViewTransactionFrame cvwf=new CustomerViewTransactionFrame(this.u);
				this.setVisible(false);
				cvwf.setVisible(true);
			}
			else
			{
				CustomerViewDepositFrame vwf=new CustomerViewDepositFrame(this.u, this.a);
				this.setVisible(false);
				vwf.setVisible(true);
			}
		}
		if(viewTransferBtn.getText().equals(command))
		{
			String accountNumber=accountCMB.getSelectedItem().toString();
			AccountController acc=new AccountController();
			a=acc.searchAccountByAccountNumber(accountNumber);
		
			String accountId=a.getAccountId();
		
			MoneyTransferController mwc=new MoneyTransferController();
			MoneyTransfer[] moneyTransferList=mwc.searchMoneyTransferByFromAccountId(accountId);
			if(moneyTransferList==null)
			{
				JOptionPane.showMessageDialog(this,"No Transfer Performed!");
				
				CustomerViewTransactionFrame cvwf=new CustomerViewTransactionFrame(this.u);
				this.setVisible(false);
				cvwf.setVisible(true);
			}
			else
			{
				CustomerViewTransferFrame vwf=new CustomerViewTransferFrame(this.u, this.a);
				this.setVisible(false);
				vwf.setVisible(true);
			}
		}
		if(backBtn.getText().equals(command))
		{
			CustomerPanelFrame cpf=new CustomerPanelFrame(this.u);
			this.setVisible(false);
			cpf.setVisible(true);
		}
	}
}