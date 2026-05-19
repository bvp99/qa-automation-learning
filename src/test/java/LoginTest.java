public class LoginTest {

    public static void main(String[] args) {

        String[][] users = {
                {"admin", "admin123"},
                {"user", "user123"}
        };

        for(String[] user : users) {

            System.out.println(
                    "Testing login with: "
                    + user[0]
                    + " / "
                    + user[1]
            );
        }
    }
}