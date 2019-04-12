/**
 * @author Sehajveer Bring
 * 
 * This class takes the "uploaded" file and downloads it to a file on the users desktop
 * in a new directory named 'FilesToReview'
 * 
 */

package Backend;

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
	
	public Download(String filePath, String fileName) {
		this.toCopyFile = filePath;
		this.copyFileName = fileName;
	}
	
	public void saveFile() {
		String OS = System.getProperty("os.name").toLowerCase();
		String linux = "/Desktop";
		//File bfile =new File(Paths.get(FileSystemView.getFileSystemView().getHomeDirectory().getAbsolutePath(),folderName).toUri());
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
		
        if (Files.isDirectory(Paths.get(FileSystemView.getFileSystemView().getHomeDirectory().getAbsolutePath(),folderName))) {
        	System.out.println(folderName);
            System.out.println(Paths.get(FileSystemView.getFileSystemView().getHomeDirectory().getAbsolutePath(),folderName).toString() + "/" +  copyFileName);
        	
        }
        downloadFile();
	}
	
	public void downloadFile(){
		try {
			File afile = new File(toCopyFile);
		    File bfile =new File(Paths.get(FileSystemView.getFileSystemView().getHomeDirectory().getAbsolutePath(),folderName).toString() + "/" + copyFileName);
		    inStream = new FileInputStream(afile);
		    outStream = new FileOutputStream(bfile);
		    
		    byte[] buffer = new byte[1024];
            //System.out.println("Working Directory = " +
    		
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
//	public static void main (String [] args) {
//		String x = ;
//		Download d = new Download(x);
//		d.saveFile();
//	}
	
}
