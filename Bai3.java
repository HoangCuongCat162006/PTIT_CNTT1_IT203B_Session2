package Session2;

@FunctionalInterface
interface Authenticatable {
    String getPassword();

    default boolean isAuthenticated() {
        return getPassword() != null && !getPassword().isEmpty();
    }

    static String encrypt(String rawPassword) {
        return "pass_" + rawPassword;
    }
}

class Us implements Authenticatable {
    private String password;

    public Us(String password) {
        this.password = password;
    }

    @Override
    public String getPassword() {
        return password;
    }
}

public class Bai3 {
    public static void main(String[] args) {
        Us u1 = new Us("123456");
        Us u2 = new Us("");

        System.out.println("Mat khau u1: " + u1.getPassword());
        System.out.println("u1 da xac thuc: " + u1.isAuthenticated());

        System.out.println("Mat khau u2: " + u2.getPassword());
        System.out.println("u2 da xac thuc: " + u2.isAuthenticated());

        String matKhauMaHoa = Authenticatable.encrypt("abc123");
        System.out.println("Mat khau sau khi ma hoa: " + matKhauMaHoa);
    }
}