import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;

public class Ex05 {

    record User(String username, String email) {}

    public static void main(String[] args) {
        List<User> users = new ArrayList<>();
        users.add(new User("alice", "alice@gmail.com"));
        users.add(new User("bob", "bob@yahoo.com"));
        users.add(new User("alexander", "alex@gmail.com"));
        users.add(new User("charlotte", "charlotte@gmail.com"));
        users.add(new User("benjamin", "ben@gmail.com"));
        users.add(new User("eve", "eve@gmail.com"));
        users.add(new User("david", "david@gmail.com"));

        // Sắp xếp theo độ dài username giảm dần, lấy 3 người đầu
        System.out.println(" Top 3 username dài nhất ");
        users.stream()
                .sorted(Comparator.comparingInt((User u) -> u.username().length()).reversed())
                .limit(3)
                .forEach(u -> System.out.println(u.username()));
    }
}
