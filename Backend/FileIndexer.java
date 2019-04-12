package Backend;
import static java.nio.file.StandardOpenOption.*;
import java.nio.file.*;
import java.io.*;

/* @Class: File Indexer
 * 
 * @Function: Indexes submit files into .txt document 
 * for later use by other users
 * 
 * @Dev: Hardeep Kaler
 * 
 * */ 

public class FileIndexer {
	public FileIndexer(){
	    
	    }
	public void entry(String fileName, String user){
		
		try(FileWriter fw = new FileWriter("index.txt", true);
			    BufferedWriter bw = new BufferedWriter(fw);
			    PrintWriter out = new PrintWriter(bw))
			{
			    out.println(fileName +" " + user);
			    //more code
			} catch (IOException e) {
			    //exception handling left as an exercise for the reader
		}

	}
	public void assignedEntry(String fileName, String user){
		
		try(FileWriter fw = new FileWriter("assigned.txt", true);
			    BufferedWriter bw = new BufferedWriter(fw);
			    PrintWriter out = new PrintWriter(bw))
			{
			    out.println(fileName +" " + user);
			    //more code
			} catch (IOException e) {
			    //exception handling left as an exercise for the reader
		}

	}
}
