package ambulinktest.cloudnative.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClinicResponse {

    private Long id;

    private String code;

    private String name;

    private String address;

    private String city;

    private String phone;

    private String email;

    private Boolean emergencyAvailable;

    private Boolean active;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}