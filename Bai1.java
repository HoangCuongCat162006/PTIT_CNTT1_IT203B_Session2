package Session2;

import java.sql.SQLOutput;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

class User {
    String username;
    String role;
    int age;
    User (String username,String role,int age){
        this.username=username;
        this.role=role;
        this.age=age;
    }
}

public class Bai1 {
    public static void main(String[] args){
        User user = new User("HoangCuongCat","Admin",20);

        Predicate<User> laAdmin = u ->u.role.equalsIgnoreCase("Admin");

        Function<User,String> layUsername = u-> u.username;

        Consumer<User> inThongTin=u->{
            System.out.println("Username : ");
            System.out.println("Role : ");
            System.out.println("Age : ");
        };
        Supplier<User> taoUserMacDinh=()->new User("guest","user",19);

        System.out.println("User có phải admin không: "+laAdmin.test(user));
        System.out.println("Username: "+layUsername.apply(user));
        inThongTin.accept(user);

        User userMoi=taoUserMacDinh.get();
        System.out.println("User mới :"+userMoi.username+" - "+userMoi.role+ " - "+userMoi.age);
    }
}
