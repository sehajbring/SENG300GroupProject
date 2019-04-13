/**
 * @author Sehajveer Bring
 * 
 * This class takes the "uploaded" file and downloads it to a file on the users desktop
 * in a new directory named 'FilesToReview'
 * 
 * sources: https://examples.javacodegeeks.com/java-basics/exceptions/java-io-filenotfoundexception-how-to-solve-file-not-found-exception/
 * https://www.mkyong.com/java/how-to-detect-os-in-java-systemgetpropertyosname/
 * https://docs.oracle.com/javase/tutorial/essential/io/pathOps.html
 * https://docs.oracle.com/javase/7/docs/api/java/nio/file/Paths.html
 * https://www.mkyong.com/java/how-to-create-directory-in-java/
 * https://stackoverflow.com/questions/3634853/how-to-create-a-directory-in-java
 * 
 */

package Backend;

//Imports
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

import javax.swing.filechooser.FileSystemView;

public class Download {
	private String toCopyFile;
	InputStream inStream = null;
	OutputStream outStream = null;
	String folderName = "FilesToReview";
	String copyFileName;
	
	
	/**
	 * Initializes with just file name.
	 * @param filen
	 */
	public Download(String filen) {
		this.copyFileName = filen;
	}
	
	/**
	 * Constructor, passes in the file path and the file name to download 
	 * @param filePath
	 * @param fileName
	 */
	public Download(String filePath, String fileName) {
		this.toCopyFile = filePath;
		this.copyFileName = fileName;
	}
	
	/**
	 * This check weather the file was successfully downloaded for the reviewer to see.
	 */
	public void reviewerNotice() {
		String OS = System.getProperty("os.name").toLowerCase();
		String linux = "/Desktop";		
		if (OS.indexOf("win") >= 0) {
			File temp = new File (Paths.get(FileSystemView.getFileSystemView().getHomeDirectory().getAbsolutePath(),folderName).toString()+ "\\" +copyFileName);
			if (temp.exists() == true ) {
				System.out.println("File saved at: "  + Paths.get(FileSystemView.getFileSystemView().getHomeDirectory().getAbsolutePath(),folderName).toString());
			}
		}
		else if(OS.indexOf("nix") >= 0 || OS.indexOf("nux") >= 0 || OS.indexOf("aix") > 0 ) {
		 	folderName = linux + "/" + folderName;
		 	File temp = new File (Paths.get(FileSystemView.getFileSystemView().getHomeDirectory().getAbsolutePath(),folderName).toString()+ "\\" + copyFileName);
			if (temp.exists()) {
				System.out.println("File saved at: "  + Paths.get(FileSystemView.getFileSystemView().getHomeDirectory().getAbsolutePath(),folderName).toString());
			}
		}
		
		else {
			System.out.println("File not found. \nAsk author to resubmit.");
		}
	}
	/**
	 * Check to see which operating system the user is using.
	 * According to the os, check weather directory exists, if not, create
	 * a new directoy
	 */
	public void saveFile() {
		String OS = System.getProperty("os.name").toLowerCase();
		String linux = "/Desktop";
		if (OS.indexOf("win") >= 0) {
			if (!Files.isDirectory(Paths.get(FileSystemView.getFileSystemView().getHomeDirectory().getAbsolutePath(),folderName))) {
				Paths.get(FileSystemView.getFileSystemView()
						.getHomeDirectory()
						.getAbsolutePath(),
						folderName).toFile().mkdir();
				System.out.println("Done");
			}
		}
		
		else if(OS.indexOf("nix") >= 0 || OS.indexOf("nux") >= 0 || OS.indexOf("aix") > 0 ) {
		 	folderName = linux + "/" + folderName;
			if (!Files.isDirectory(Paths.get(FileSystemView.getFileSystemView().getHomeDirectory().getAbsolutePath(),folderName))) {
				Paths.get(FileSystemView.getFileSystemView()
						.getHomeDirectory()
						.getAbsolutePath(),
						folderName).toFile().mkdir();
				System.out.println("Done");
			}
			
		}
		
        downloadFile();
	}
	
	/*
	 * Moves the file from one directory to the directory created on the desktop
	 */
	public void downloadFile(){
		try {
			File afile = new File(toCopyFile);
		    File bfile =new File(Paths.get(FileSystemView.getFileSystemView().getHomeDirectory().getAbsolutePath(),folderName).toString() + "/" + copyFileName);
		    inStream = new FileInputStream(afile);
		    outStream = new FileOutputStream(bfile);
		    byte[] buffer = new byte[1024];
    	    int length;
    	    //copy the file content in bytes 
    	    while ((length = inStream.read(buffer)) > 0){
    	    	outStream.write(buffer, 0, length);
    	    }
    	    inStream.close();
    	    outStream.close();
		    
		}
		catch(IOException e) {
			e.printStackTrace();
		}
	}	
}
