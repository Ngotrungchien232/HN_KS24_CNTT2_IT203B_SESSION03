public class Ex02 {
    record User(String name, String email) {}

    public static void main(String[] args) {
        // tạo một danh sách user 5 phần tử
        java.util.ArrayList<User> users = new java.util.ArrayList<>();
        users.add(new User("alice", "alice@gmail.com"));
        users.add(new User("bob", "bob@yahoo.com"));
        users.add(new User("charlie", "charlie@gmail.com"));
        users.add(new User("david", "david@outlook.com"));
        users.add(new User("eve", "eve@gmail.com"));

        // sử dụng stram để lọc
        System.out.println("danh sách dùng gmail:");
        users.stream()
            .filter(user -> user.email().endsWith("@gmail.com"))
                .map(user -> user.name())
                    .forEach(System.out::println);
    }
}
