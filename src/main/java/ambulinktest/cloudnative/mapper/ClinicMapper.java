package ambulinktest.cloudnative.mapper;

import ambulinktest.cloudnative.dto.ClinicRequest;
import ambulinktest.cloudnative.dto.ClinicResponse;
import ambulinktest.cloudnative.entity.Clinic;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.ERROR
)
public interface ClinicMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "phoneNumber", source = "phone")
    @Mapping(target = "active", constant = "true")
    Clinic toEntity(ClinicRequest request);

    @Mapping(target = "phone", source = "phoneNumber")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    ClinicResponse toResponse(Clinic clinic);

    List<ClinicResponse> toResponseList(List<Clinic> clinics);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "phoneNumber", source = "phone")
    void updateEntity(ClinicRequest request, @MappingTarget Clinic clinic);
}