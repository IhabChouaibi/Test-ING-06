package ambulinktest.cloudnative.dto;



import ambulinktest.cloudnative.validation.OnCreate;
import ambulinktest.cloudnative.validation.OnUpdate;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClinicRequest {

    @NotBlank(
            message = "Clinic code is required",
            groups = {OnCreate.class, OnUpdate.class}
    )
    @Size(
            min = 3,
            max = 30,
            groups = {OnCreate.class, OnUpdate.class}
    )
    private String code;

    @NotBlank(
            message = "Clinic name is required",
            groups = {OnCreate.class, OnUpdate.class}
    )
    @Size(
            max = 150,
            groups = {OnCreate.class, OnUpdate.class}
    )
    private String name;

    @NotBlank(
            message = "Address is required",
            groups = {OnCreate.class, OnUpdate.class}
    )
    @Size(
            max = 255,
            groups = {OnCreate.class, OnUpdate.class}
    )
    private String address;

    @NotBlank(
            message = "City is required",
            groups = {OnCreate.class, OnUpdate.class}
    )
    private String city;

    @NotBlank(
            message = "Phone number is required",
            groups = {OnCreate.class, OnUpdate.class}
    )
    @Pattern(
            regexp = "^\\+?[0-9]{8,15}$",
            message = "Invalid phone number",
            groups = {OnCreate.class, OnUpdate.class}
    )
    private String phone;

    @NotBlank(
            message = "Email is required",
            groups = {OnCreate.class, OnUpdate.class}
    )
    @Email(
            message = "Invalid email address",
            groups = {OnCreate.class, OnUpdate.class}
    )
    private String email;

    @NotNull(
            message = "Emergency availability is required",
            groups = {OnCreate.class, OnUpdate.class}
    )
    private Boolean emergencyAvailable;

    @Null(
            message = "Active status is managed by the server on creation",
            groups = OnCreate.class
    )
    @NotNull(
            message = "Active status is required",
            groups = OnUpdate.class
    )
    private Boolean active;
}