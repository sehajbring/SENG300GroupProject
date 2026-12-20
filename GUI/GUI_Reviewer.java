package GUI;
import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JList;
import javax.swing.ListSelectionModel;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.awt.event.ActionEvent;
import javax.swing.JScrollBar;
import javax.swing.SwingConstants;

import Backend.Download;
import Backend.Login;

import javax.swing.JScrollPane;
import javax.swing.JTextArea;

/** 
 * 
 * @author taylor.skaalrud1
 * @author pavel.chan
 * Reviewer allows the user to switch to author; to admin if they possess admin level access, select papers to review, & 
 * submit support tickets to the admin
 */
public class GUI_Reviewer {

	private JFrame frmReviewerMainPage;
	private String[] Ticket = new String[1];

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					GUI_Reviewer window = new GUI_Reviewer();
					window.frmReviewerMainPage.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public GUI_Reviewer() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmReviewerMainPage = new JFrame();
		frmReviewerMainPage.setTitle("Reviewer Main Page");
		frmReviewerMainPage.getContentPane().setBackground(Color.decode("#cee5f2"));
		frmReviewerMainPage.setBounds(100, 100, 644, 398);
		frmReviewerMainPage.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmReviewerMainPage.getContentPane().setLayout(null);
		frmReviewerMainPage.setLocationRelativeTo(null);
		
		//Switches to the author page
		JButton btnAuthorPage = new JButton("Author Page");
		btnAuthorPage.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				frmReviewerMainPage.dispose();
				GUI_Author_Main.main(Ticket);
			}
		});
		
		JLabel lblSubmittedPapersFor = new JLabel("Submitted Papers for Review");
		lblSubmittedPapersFor.setBounds(10, 48, 228, 14);
		frmReviewerMainPage.getContentPane().add(lblSubmittedPapersFor);
		
		JLabel lblReviewerTicket = new JLabel("Reviewer Tickets");
		lblReviewerTicket.setHorizontalAlignment(SwingConstants.RIGHT);
		lblReviewerTicket.setBounds(514, 48, 104, 14);
		frmReviewerMainPage.getContentPane().add(lblReviewerTicket);
		
		//Displays the list of all the papers the reviewer is assigned to
		DefaultListModel listModel = new DefaultListModel();
		try
		{
		   BufferedReader reader = new BufferedReader(new FileReader("assigned.txt"));
		   String line;
		   while ((line = reader.readLine()) != null)			   
		   {
			   String[] lineary = line.split(" ");
			   if(lineary[2].equalsIgnoreCase(Login.newUser.getUsername()))
				   listModel.addElement(lineary[0]);
		   }
		   reader.close();
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		JList listSubmittedPapers = new JList(listModel);
		listSubmittedPapers.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		listSubmittedPapers.setBounds(10, 73, 297, 207);
		frmReviewerMainPage.getContentPane().add(listSubmittedPapers);	
		
		//Text field used to enter a support ticket
		JScrollPane scrollPaneReviewerTicket = new JScrollPane();
		scrollPaneReviewerTicket.setBounds(321, 73, 297, 207);
		frmReviewerMainPage.getContentPane().add(scrollPaneReviewerTicket);
		JTextArea textAreaReviewerTicket = new JTextArea();
		scrollPaneReviewerTicket.setViewportView(textAreaReviewerTicket);
		btnAuthorPage.setBounds(10, 11, 104, 23);
		frmReviewerMainPage.getContentPane().add(btnAuthorPage);
		
		//Signs out to the login screen
		JButton btnBack = new JButton("Sign Out");
		btnBack.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				frmReviewerMainPage.dispose();
				GUI_Login.main(Ticket);
			}
		});
		btnBack.setBounds(10, 325, 89, 23);
		frmReviewerMainPage.getContentPane().add(btnBack);
		
		//switch to Admin if the user has at admin privileges
		JButton btnAdmin = new JButton("Admin");
		btnAdmin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (Login.newUser.getRole().equals("Administrator")) {
					frmReviewerMainPage.dispose();
					GUI_Admin.main(null);
				}
			}
		});
		btnAdmin.setBounds(529, 11, 89, 23);
		frmReviewerMainPage.getContentPane().add(btnAdmin);
		
		//switches to the revision status page for a selected paper, passing it the String value of the selected paper
		JButton btnReview = new JButton("Review");
		btnReview.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				frmReviewerMainPage.dispose();
				GUI_Revision_Status.main(String.valueOf(listSubmittedPapers.getSelectedValue()));
			}
		});
		btnReview.setBounds(45, 291, 89, 23);
		frmReviewerMainPage.getContentPane().add(btnReview);
		
		//Used to submit a ticket to the admin
		JButton btnSubmit = new JButton("Submit");
		btnSubmit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				GUI_Confirmation_Window.main(null);
				Ticket[0] = textAreaReviewerTicket.getText();
			}
		});
		
		btnSubmit.setBounds(425, 291, 89, 23);
		frmReviewerMainPage.getContentPane().add(btnSubmit);
		
		//Open a preference window for designating preferences of papers and authors
		JButton btnPreference = new JButton("Preference");
		btnPreference.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				GUI_Reviewer_Preference.main(null);
			}
		});
		btnPreference.setBounds(529, 325, 89, 23);
		frmReviewerMainPage.getContentPane().add(btnPreference);
		/*
		 * @dev:Hardeep
		 * SEHAJVEER NOTICE THIS 
		 * Download button, when pressed downloads the file to the users desktop
		 */
		JButton btnDownload = new JButton("Download");
		btnDownload.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Download d = new Download(listSubmittedPapers.getSelectedValue().toString());//gets the selected string from the submitted papers table table
				d.reviewerNotice();
			}
		});
		btnDownload.setBounds(174, 291, 89, 23);
		frmReviewerMainPage.getContentPane().add(btnDownload);
	}
}
