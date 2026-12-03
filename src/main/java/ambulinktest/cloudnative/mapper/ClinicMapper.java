package ambulinktest.cloudnative.mapper;


import ambulinktest.cloudnative.dto.ClinicRequest;
import ambulinktest.cloudnative.dto.ClinicResponse;
import ambulinktest.cloudnative.entity.Clinic;
import org.mapstruct.*;

import java.util.List;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.ERROR
)
public interface ClinicMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "active", constant = "true")
    Clinic toEntity(ClinicRequest request);


    ClinicResponse toResponse(Clinic clinic);


    List<ClinicResponse> toResponseList(List<Clinic> clinics);


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntity(
            ClinicRequest request,
            @MappingTarget Clinic clinic
    );
}