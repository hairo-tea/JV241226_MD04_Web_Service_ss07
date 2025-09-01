package ra.session07.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ra.session07.model.constant.Role;

@Entity
@Table
@NoArgsConstructor
@AllArgsConstructor
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String password;
    private Role role;
    //Tạo class User với các thuộc tính:
    //+ id (Long): mã người dùng .
    //+ username (String) : tên người dùng .
    //+ password (String) : mật khẩu người dùng đã được mã hóa bằng PasswordEncoder .
    //+ role (enum (USER,ADMIN)) : quyền người dùng .
}
