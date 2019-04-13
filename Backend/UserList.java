/**
 * 
 * This class creates a files for the user, their password and their roles.
 * @author Ajit Pawa, Jose Orellana
 */
package Backend;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class UserList {
	
	private ArrayList<User> arr;
	private String [] rolist;
	private String [] strary;
	private int x;
	
	public UserList(){
		arr = new ArrayList<User>();
		try (BufferedReader br = new BufferedReader(new FileReader("users.txt")))
        {
			x = 0;
            String str;
            while ((str = br.readLine()) != null) {
                strary = str.split(" ");
                User e = new User(strary[0],strary[1],strary[2]);
				arr.add(e);
				x++;
        }

        } catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public String[] roList(){
		int j = 0;
		rolist = new String[arr.size()];
		for(int i = 0; i < x; i++){
			if ("Reviewer".equalsIgnoreCase(arr.get(i).getRole())){
				rolist[j] = arr.get(i).getUsername();
				j++;
			}
		}
		
		
		return rolist;	
	}
}
