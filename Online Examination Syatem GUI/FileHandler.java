import java.io.*;

public class FileHandler {

    
    public void saveUser(String username, String password) {
        try {
            FileWriter fw = new FileWriter("users.txt", true);
            fw.write(username + "," + password + "\n");
            fw.close();
        } catch (Exception e) {
            System.out.println("Error saving user");
        }
    }

    
    public boolean checkUser(String username, String password) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("users.txt"));
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data[0].equals(username) && data[1].equals(password)) {
                    br.close();
                    return true;
                }
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Error reading file");
        }
        return false;
    }
}
