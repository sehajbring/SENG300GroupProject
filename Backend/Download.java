/**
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
import java.nio.file.Path;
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
	 * Returns the folder on the user's desktop that files are downloaded into.
	 * On Windows, FileSystemView's home directory is already the Desktop;
	 * on macOS and Linux it is the home folder, so Desktop is added.
	 */
	private Path downloadDir() {
		String OS = System.getProperty("os.name").toLowerCase();
		if (OS.indexOf("win") >= 0) {
			return Paths.get(FileSystemView.getFileSystemView().getHomeDirectory().getAbsolutePath(), folderName);
		}
		return Paths.get(System.getProperty("user.home"), "Desktop", folderName);
	}

	/**
	 * This check weather the file was successfully downloaded for the reviewer to see.
	 */
	public void reviewerNotice() {
		if (downloadDir().resolve(copyFileName).toFile().exists()) {
			System.out.println("File saved at: " + downloadDir());
		}
		else {
			System.out.println("File not found. \nAsk author to resubmit.");
		}
	}
	/**
	 * Creates the download directory on the desktop if it does not exist,
	 * then downloads the file into it.
	 */
	public void saveFile() {
		if (!Files.isDirectory(downloadDir())) {
			downloadDir().toFile().mkdirs();
			System.out.println("Done");
		}
        downloadFile();
	}
	
	/*
	 * Moves the file from one directory to the directory created on the desktop
	 */
	public void downloadFile(){
		try {
			File afile = new File(toCopyFile);
		    File bfile = downloadDir().resolve(copyFileName).toFile();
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
