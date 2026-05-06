import java.rmi.*;

public class server{
    public static void main(String[] args){
        try{
            addserverImpl simp = new addserverImpl(); //Stub
            Naming.rebind("Server", simp);
        }
        catch(Exception e){
            System.out.println("Exception at Server: " + e.getMessage());
        }
    }
}