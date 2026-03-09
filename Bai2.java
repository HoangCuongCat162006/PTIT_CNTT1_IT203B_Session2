package Session2;


interface PasswordValidator{
    boolean isValiod(String password);
}
public class Bai2 {
    public static void main(String[] argsg){
        PasswordValidator vld = password -> password.length() >= 8;

        String pass1="12345678";
        String pass2="1234";

        System.out.println(pass1 +"->"+ vld.isValiod(pass1));
        System.out.println(pass2 +"->"+ vld.isValiod(pass2));

    }
}
