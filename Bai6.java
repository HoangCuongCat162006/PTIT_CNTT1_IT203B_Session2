package Session2;

@FunctionalInterface
interface UserProcessor {
    String process(User u);
}
''
class U {
    private String username;

    public User(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}

class UserUtils {
    public static String convertToUpperCase(User u) {
        return u.getUsername().toUpperCase();
    }
}

public class Main {
    public static void main(String[] args) {
        UserProcessor xuLyUser = UserUtils::convertToUpperCase;

        User user = new User("nguyenvana");

        String ketQua = xuLyUser.process(user);

        System.out.println(ketQua);
    }
}