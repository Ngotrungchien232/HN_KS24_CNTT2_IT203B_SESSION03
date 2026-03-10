public class Ex01 {


    enum Status {
        ACTIVE,
        INACTIVE
    }

    // định nghĩa một record User gồm 3 trường thông tin như đề bài yêu cầu
    record User(String name, String email, Status status) {}
        // main
        public static void main(String[] args) {
            // tạo danh sách gồm 3 người dùng như đề bài yêu cầu
            // tạo danh sách rỗng
            java.util.ArrayList<User> users = new java.util.ArrayList<>();
            // thêm 3 người dùng vào danh sách
            users.add(new User("Alice", "alice@gmail.com", Status.ACTIVE));
            users.add(new User("Bob", "bob@gmail.com", Status.INACTIVE));
            users.add(new User("Charlie", "charlie@gmail.com", Status.ACTIVE));

            // in ra thông tin sử dụng for each
            users.forEach(user -> System.out.println(user));
        }

}


