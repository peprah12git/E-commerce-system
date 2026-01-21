package dao;
import java.sql.Timestamp;

    public class User {
        private int userId;
        private String name;
        private String email;
        private String password;
        private String phone;
        private String address;
        private Timestamp createdAt;

        public User() {}

        public User(String name, String email, String password, String phone, String address) {
            this.name = name;
            this.email = email;
            this.password = password;
            this.phone = phone;
            this.address = address;
        }


    }

