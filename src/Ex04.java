import java.util.*;
import java.util.stream.Collectors;

public class Ex04 {

    record User(String username, String email) {}

    public static void main(String[] args) {
        List<User> users = List.of(
                new User("alice", "alice@gmail.com"),
                new User("bob", "bob@yahoo.com"),
                new User("alice", "alice2@gmail.com"), // trùng username
                new User("charlie", "charlie@gmail.com"),
                new User("bob", "bob2@yahoo.com")      // trùng username
        );

        // Loại trùng theo username, giữ user xuất hiện đầu tiên
        List<User> uniqueUsers = users.stream()
                .collect(Collectors.toMap(
                        User::username,
                        user -> user,
                        (existing, duplicate) -> existing
                ))
                .values()
                .stream()
                .collect(Collectors.toList());

        System.out.println(" Danh sách sau khi loại trùng ");
        uniqueUsers.forEach(System.out::println);
    }
}
