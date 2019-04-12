package GUI;

import java.awt.EventQueue;

import javax.swing.JFrame;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;

import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.ListModel;
import javax.swing.ListSelectionModel;
import javax.swing.JOptionPane;


import java.awt.ScrollPane;
import javax.swing.JList;
import javax.swing.JLabel;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;
import javax.swing.event.ListSelectionListener;

import Backend.Login;
import Backend.OpenFile;
import Backend.UserList;

import javax.swing.event.ListSelectionEvent;
import javax.swing.AbstractListModel;



/**
 * 
 * @author pavel.chan
 * Reviewer_Preference allows the user to choose the selected journals and match accordingly with the reviewer. 
 * Once confirmed, it'll save the preference list contents into a txt file to be read elsewhere if needed.
 */
public class GUI_Author_Preference {

	private JFrame frameReviewer_Preference;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					GUI_Author_Preference window = new GUI_Author_Preference();
					window.frameReviewer_Preference.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public GUI_Author_Preference() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	@SuppressWarnings("rawtypes")
	private void initialize() {
		
		frameReviewer_Preference = new JFrame();
		frameReviewer_Preference.setTitle("Reviewer Preferences");
		frameReviewer_Preference.getContentPane().setForeground(Color.DARK_GRAY);
		frameReviewer_Preference.getContentPane().setBackground(Color.decode("#cee5f2"));
		frameReviewer_Preference.setBounds(100, 100, 632, 688);
		frameReviewer_Preference.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frameReviewer_Preference.getContentPane().setLayout(null);
		
		DefaultListModel<String> model = new DefaultListModel<String>();
		
		//This is a possible way of getting the list to preview the txt files without using a button.
		/*
		List<String> journal_submissions = new ArrayList<String>();
		List<String> reviewers = new ArrayList<String>();
		
	    BufferedReader journal_reader = new BufferedReader(new FileReader("Journals.txt"));
	    BufferedReader reviewer_reader = new BufferedReader(new FileReader("Reviewers.txt"));
	    
	    String line;
	    
	    try{
	    	while ((line = journal_reader.readLine()) != null)
		    {
		    	journal_submissions.add(line);
		    }
		    journal_reader.close();
	    }catch(Exception e) {
	    	System.out.println("Error");
	    }
	    
	    
	    try{
	    	while ((line = journal_reader.readLine()) != null)
		    {
		    	journal_submissions.add(line);
		    }
		    journal_reader.close();
	    }catch(Exception e) {
	    	System.out.println("Error");
	    }
	    */
	    
		JLabel lblSteps = new JLabel("Steps:");
		lblSteps.setBounds(10, 11, 46, 14);
		frameReviewer_Preference.getContentPane().add(lblSteps);
		
		JLabel lblStep1 = new JLabel("Step 1: Please select the paper you wish to review and click the \">>\" button to add to the Preferences List.");
		lblStep1.setBounds(10, 28, 523, 14);
		frameReviewer_Preference.getContentPane().add(lblStep1);
		
		JLabel lblStep2 = new JLabel("Step 2: Please select the reviewer and click the \">>\" to add to the Preference List");
		lblStep2.setBounds(10, 49, 523, 14);
		frameReviewer_Preference.getContentPane().add(lblStep2);
		
		JLabel lblStep3 = new JLabel("Step 3: Click \"Save\" to save your file");
		lblStep3.setBounds(10, 69, 523, 14);
		frameReviewer_Preference.getContentPane().add(lblStep3);
		
		JLabel lblNote = new JLabel("Note: \"<<\" takes away the selected from the Preferences list.");
		lblNote.setBounds(10, 90, 523, 14);
		frameReviewer_Preference.getContentPane().add(lblNote);
		
		JLabel lblNote2 = new JLabel("Note: Hold \"Ctrl\" on keyboard to select multiple items");
		lblNote2.setBounds(10, 107, 523, 14);
		frameReviewer_Preference.getContentPane().add(lblNote2);
		
		
		JLabel lblJournals = new JLabel("Your Journals:");
		lblJournals.setBounds(10, 132, 251, 14);
		frameReviewer_Preference.getContentPane().add(lblJournals);
		
		JLabel lblPreferences = new JLabel("Preferences");
		lblPreferences.setBounds(354, 132, 251, 14);
		frameReviewer_Preference.getContentPane().add(lblPreferences);
		
		JLabel lblReviewers = new JLabel("Reviewers");
		lblReviewers.setBounds(10, 371, 251, 14);
		frameReviewer_Preference.getContentPane().add(lblReviewers);
		
		//Scroll pane for journals
		JScrollPane scrollPane_Journal = new JScrollPane();
		scrollPane_Journal.setBounds(10, 157, 251, 210);
		frameReviewer_Preference.getContentPane().add(scrollPane_Journal);
		;
		
		
		/******************************************************************
		 * NOTICE THIS*****************************************************
		 ******************************************************************
		 *******************************************************************
		 *******************************************************************
		 *******************************************************************
		 *******************************************************************
		 *******************************************************************
		 *******************************************************************
		 *******************************************************************
		 ******************************************************************/
		//List of journals
		
		//gets the papers form index
		DefaultListModel listModel = new DefaultListModel();
		try
		{
		   BufferedReader reader = new BufferedReader(new FileReader("index.txt"));
		   String line;
		   while ((line = reader.readLine()) != null)			   
		   {
			   String[] lineary = line.split(" ");
			   if(lineary[1].equalsIgnoreCase(Login.newUser.getUsername()))
				   listModel.addElement(lineary[0]);
		   }
		   reader.close();
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		
		//stores the paper into the window list
		JList listJournals = new JList<>(listModel);
		scrollPane_Journal.setViewportView(listJournals);

		
		
		
		
		//Scroll bar for Journals 
		JScrollBar scrollBarJournal = new JScrollBar();
		scrollBarJournal.setBackground(Color.decode("#97d7ff"));
		scrollPane_Journal.setRowHeaderView(scrollBarJournal);
		
		//Scroll pane for reviewers
		JScrollPane scrollPane_Reviewer = new JScrollPane();
		scrollPane_Reviewer.setBounds(10, 396, 251, 210);
		frameReviewer_Preference.getContentPane().add(scrollPane_Reviewer);
		
		
		/******************************************************************
		 * NOTICE THIS*****************************************************
		 ******************************************************************
		 *******************************************************************
		 *******************************************************************
		 *******************************************************************
		 *******************************************************************
		 *******************************************************************
		 *******************************************************************
		 *******************************************************************
		 ******************************************************************/
		//list of reviewers
		UserList ul = new UserList();
		String[] valuesR = ul.roList();;
		
		JList listReviewers = new JList<>(valuesR);
		/*
		 * listReviewers.setModel(new AbstractListModel() { ... } can be taken out, used as a test to show array within the list
		 */
		/*listReviewers.setModel(new AbstractListModel() {
			UserList ul = new UserList();
			String[] valuesR = ul.roList();;
			public int getSize() {
				return valuesR.length;
			}
			public Object getElementAt(int index) {
				return valuesR[index];
			}
		});*/
		
		listReviewers.setSelectedIndex(0);
		scrollPane_Reviewer.setViewportView(listReviewers);
		
		//scroll bar for reviewers
		JScrollBar scrollBarReviewer = new JScrollBar();
		scrollBarReviewer.setBackground(new Color(151, 215, 255));
		scrollPane_Reviewer.setRowHeaderView(scrollBarReviewer);
		
		//preference scroll pane
		JScrollPane scrollPane_Preferences = new JScrollPane();
		scrollPane_Preferences.setBounds(354, 157, 251, 448);
		frameReviewer_Preference.getContentPane().add(scrollPane_Preferences);
		
		//preference list
		JList listPreferences = new JList<>(model);
		
		//This button is to send the information within the Preferences List to a .txt file
		JButton btnSave = new JButton("Save");
		btnSave.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				//Open file to select the file you want to save it to, or create a file in a directory.
				/*OpenFile of = new OpenFile();
				try {
					of.PickMe();
				} catch (Exception f) {
					f.printStackTrace();
				}
				*/
				/**
				 * @val: This is a test to print out the number of values we are trying to fit into the file, can be taken out
				 */
				
				int val = listPreferences.getModel().getSize(); //size of list
				try(FileWriter fw = new FileWriter("Preferences.txt", true);
					    BufferedWriter bw = new BufferedWriter(fw);
					    PrintWriter out = new PrintWriter(bw))
					{
						out.println( listJournals.getSelectedValue() +" "+ listReviewers.getSelectedValue());
					    //more code
					} catch (IOException e) {
					    //exception handling left as an exercise for the reader
				}

				
				
			}
		});
		btnSave.setBounds(515, 615, 89, 23);
		frameReviewer_Preference.getContentPane().add(btnSave);

		
		listPreferences.setLayoutOrientation(JList.HORIZONTAL_WRAP);
		listPreferences.setSelectedIndex(0);
		listPreferences.setFixedCellWidth(100);
		listPreferences.setFixedCellHeight(15);
		listPreferences.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
		scrollPane_Preferences.setViewportView(listPreferences);
		
		//preference scroll list
		JScrollBar scrollBarPreferences = new JScrollBar();
		scrollBarPreferences.setBackground(new Color(151, 215, 255));
		scrollPane_Preferences.setRowHeaderView(scrollBarPreferences);
		
		/*
		 * The setListData is overwriting whatever is already in the list content. .addElement does not work for some reason due to DefaultListModel
		 * Links to help
		 * https://stackoverflow.com/questions/23357605/how-to-transfer-selected-objects-from-one-jlist-to-another-jlist-in-swing
		 * https://stackoverflow.com/questions/29357966/using-button-to-copy-1-list-element-into-another-list-but-keep-the-second-list  
		 */
		
		//Sends whatever is selected in the Journal into Preferences
		JButton btnRightJournal = new JButton(">>");
		btnRightJournal.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				listPreferences.setListData(listJournals.getSelectedValues());
			}
		});
		btnRightJournal.setBounds(279, 225, 57, 23);
		frameReviewer_Preference.getContentPane().add(btnRightJournal);
		
		
		//Sends whichever Journal was selected in Preferences back into Journal
		JButton btnLeftJournal = new JButton("<<");
		btnLeftJournal.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				listJournals.setListData(listPreferences.getSelectedValues());	
			}
		});
		btnLeftJournal.setBounds(279, 259, 57, 23);
		frameReviewer_Preference.getContentPane().add(btnLeftJournal);
		
		//Sends whatever is selected in the Reviewer into the Preferences
		JButton btnRightReviewer = new JButton(">>");
		btnRightReviewer.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				listPreferences.setListData(listReviewers.getSelectedValues());			
			}
		});
		btnRightReviewer.setBounds(279, 458, 57, 23);
		frameReviewer_Preference.getContentPane().add(btnRightReviewer);
		
		//Sends whichever Reviewer was selected in Preferences back into Reviewers
		JButton btnLeftReviewer = new JButton("<<");
		btnLeftReviewer.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				listReviewers.setListData(listPreferences.getSelectedValues());	
			}
		});
		btnLeftReviewer.setBounds(279, 492, 57, 23);
		frameReviewer_Preference.getContentPane().add(btnLeftReviewer);
		
		//closes the window
		JButton btnExit = new JButton("Exit");
		btnExit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				frameReviewer_Preference.dispose();
			}
		});
		btnExit.setBounds(10, 617, 89, 23);
		frameReviewer_Preference.getContentPane().add(btnExit);
		
		
		listPreferences.addListSelectionListener(new ListSelectionListener() {
			public void valueChanged(ListSelectionEvent e) {
				if (e.getValueIsAdjusting() == false) {

			        if (listPreferences.getSelectedIndex() == -1) {
			        //No selection, disable fire button.
			        	btnSave.setEnabled(false);
			        	btnLeftReviewer.setEnabled(false);
			        	btnLeftJournal.setEnabled(false);

			        } else {
			        //Selection, enable the fire button.
			        	btnSave.setEnabled(true);
			        	btnLeftReviewer.setEnabled(true);
			        	btnLeftJournal.setEnabled(true);
			        }
			    }
			}
		});
		
	}
}
