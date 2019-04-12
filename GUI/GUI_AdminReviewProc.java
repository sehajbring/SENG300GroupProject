package GUI;
import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JRadioButton;
import javax.swing.ListSelectionModel;

import java.awt.event.ActionListener;
import java.io.*;
import java.util.ArrayList;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;

import Backend.FileIndexer;
import Backend.UserList;


/**
 * 
 * @author taylor.skaalrud1
 * @author pavel.chan
 * Creates the frame containing a list of submissions, their contents, a selection of potential reviewers, and the ability to assign reviewers to 
 * a paper and to finalize judgment on said paper
 */
public class GUI_AdminReviewProc {

	private JFrame frmAdministratorReviewProcesses;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					GUI_AdminReviewProc window = new GUI_AdminReviewProc();
					window.frmAdministratorReviewProcesses.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public GUI_AdminReviewProc() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmAdministratorReviewProcesses = new JFrame();
		frmAdministratorReviewProcesses.setTitle("Administrator Review Processes");
		frmAdministratorReviewProcesses.getContentPane().setBackground(Color.decode("#cee5f2"));
		frmAdministratorReviewProcesses.setBounds(100, 100, 578, 357);
		frmAdministratorReviewProcesses.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmAdministratorReviewProcesses.getContentPane().setLayout(null);
		frmAdministratorReviewProcesses.setLocationRelativeTo(null);
		
		JLabel lblSubmissions = new JLabel("Submissions");
		lblSubmissions.setBounds(10, 12, 79, 14);
		frmAdministratorReviewProcesses.getContentPane().add(lblSubmissions);
		
		JLabel lblReviewers = new JLabel("Reviewers");
		lblReviewers.setHorizontalAlignment(SwingConstants.RIGHT);
		lblReviewers.setBounds(435, 12, 117, 14);
		frmAdministratorReviewProcesses.getContentPane().add(lblReviewers);
		
		JRadioButton rdbtnPublish = new JRadioButton("Publish");
		rdbtnPublish.setBounds(10, 211, 89, 23);
		frmAdministratorReviewProcesses.getContentPane().add(rdbtnPublish);

		
		
		
		/* @dev: Hardeep
		 * @code: displays the list of submissions
		 * filled by the index 
		 * 
		 */
		DefaultListModel listModel = new DefaultListModel();
		try
		{
		   BufferedReader reader = new BufferedReader(new FileReader("index.txt"));
		   String line;
		   while ((line = reader.readLine()) != null)
		   {
			   listModel.addElement(line);
		   }
		   reader.close();
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		
		// submission list displays the available submissions to be assigned to a reviewer
		JList listSubmissionList = new JList(listModel);
		listSubmissionList.setSelectionMode(ListSelectionModel.SINGLE_INTERVAL_SELECTION);
		listSubmissionList.setLayoutOrientation(JList.VERTICAL);
		listSubmissionList.setBounds(10, 29, 190, 141);
		frmAdministratorReviewProcesses.getContentPane().add(listSubmissionList);
		
		/*
		 * @Need: A action listener to send a selected submission to the selected reviewer 
		 */

		/*Use to assign a selected reviewer (need 3 minimum) to a selected submission
		*Select a submission and a reviewer then press assign to pair them on backend
		*/
		
		//displays info about the selected submission
		JList listSubmissionInfo = new JList();
		listSubmissionInfo.setBounds(210, 29, 142, 278);
		frmAdministratorReviewProcesses.getContentPane().add(listSubmissionInfo);
		
		//Dropdown box of all the available Reviewers
		
		/*txtToArray tta = new txtToArray();
		
		tta.txtToEntry("user.txt");*/
		
		//String[] txt = {"Hardeep", "Pavel", "God Emperor Taylor"};
		UserList ul = new UserList();
		String[] txt = ul.roList();
		JComboBox comboBox = new JComboBox(txt);
		comboBox.setBounds(362, 29, 190, 36);
		frmAdministratorReviewProcesses.getContentPane().add(comboBox);
		
		
		//Switch to Admin 
		JButton btnBack = new JButton("Back");
		btnBack.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				frmAdministratorReviewProcesses.dispose();
				GUI_Admin.main(null);
			}
		});
		
		//If the "Publish" radio button is toggled, Judge publishes the file; if not, it is rejected.
		JButton btnJudge = new JButton("Judge");
		btnJudge.setBackground(Color.decode("#fb4b4e"));
		btnJudge.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				GUI_Confirmation_Window.main(null);
				
			}
		});
		JButton btnAssign = new JButton("Assign");
		btnAssign.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println(listSubmissionList.getSelectedValue());
				System.out.println(comboBox.getSelectedItem());		
				FileIndexer fi = new FileIndexer();
				fi.assignedEntry(listSubmissionList.getSelectedValue().toString(), comboBox.getSelectedItem().toString());
				GUI_Confirmation_Window.main(null);

			}
		});
		btnAssign.setBounds(420, 76, 89, 23);
		frmAdministratorReviewProcesses.getContentPane().add(btnAssign);
		btnJudge.setBounds(10, 181, 89, 23);
		frmAdministratorReviewProcesses.getContentPane().add(btnJudge);
		btnBack.setBounds(10, 284, 89, 23);
		frmAdministratorReviewProcesses.getContentPane().add(btnBack);
	}
}
