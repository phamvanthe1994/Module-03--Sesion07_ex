package re.com.model;

import lombok.*;

import javax.persistence.*;
import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
@Entity(name = "students")  // Đặt tên thực thể là "students"
@Table(name = "students") // Tên bảng trong CSDL
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // == Auto-increment
    private Integer id;
    private String name;
    private String email;
    private String phone;
    private String address;
    @Transient // Không ánh xạ 2 trường ở dưới trong CSDL
    private String avatar;
    private LocalDate birthday;
}

