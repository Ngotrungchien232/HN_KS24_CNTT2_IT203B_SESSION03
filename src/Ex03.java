import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Ex03 {

    record User(String username, String email) {}

    static class UserRepository {
        private List<User> users = new ArrayList<>();

        public UserRepository() {
            users.add(new User("alice", "alice@gmail.com"));
            users.add(new User("bob", "bob@yahoo.com"));
            users.add(new User("charlie", "charlie@gmail.com"));
        }

        // Tìm user theo username, trả về Optional
        public Optional<User> findUserByUsername(String username) {
            return users.stream()
                    .filter(user -> user.username().equals(username))
                    .findFirst();
        }
    }

    public static void main(String[] args) {
        UserRepository repo = new UserRepository();

        // Tìm "alice" - có tồn tại
        String msg1 = repo.findUserByUsername("alice")
                .map(u -> "xin chao " + u.username())
                .orElse("login đi");
        System.out.println(msg1);

        // Tìm "david" - không tồn tại
        String msg2 = repo.findUserByUsername("david")
                .map(u -> "xin chao " + u.username())
                .orElse("login di");
        System.out.println(msg2);
    }
}
