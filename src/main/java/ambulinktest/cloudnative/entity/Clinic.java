package ambulinktest.cloudnative.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.time.LocalDateTime;
@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Clinic {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private  Long id  ;
    private String code ;
    private String name ;
    private String address ;
    private  String email;
    private String city ;
    private  String  phoneNumber ;
    private Boolean emergencyAvailable ;
    private Boolean active ;
}
