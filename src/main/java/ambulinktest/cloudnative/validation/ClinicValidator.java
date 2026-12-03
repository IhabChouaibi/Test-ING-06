package ambulinktest.cloudnative.validation;


import ambulinktest.cloudnative.dto.ClinicRequest;
import ambulinktest.cloudnative.entity.Clinic;
import ambulinktest.cloudnative.execption.ResourceAlreadyExistsException;
import ambulinktest.cloudnative.execption.ResourceNotFoundException;
import ambulinktest.cloudnative.repositories.ClinicRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ClinicValidator {

    private final ClinicRepository clinicRepository;

    public void validateCreate(ClinicRequest request) {

        if (clinicRepository.existsByCode(request.getCode())) {
            throw new ResourceAlreadyExistsException(
                    "Clinic code already exists"
            );
        }

        if (clinicRepository.existsByEmail(request.getEmail())) {
            throw new ResourceAlreadyExistsException(
                    "Clinic email already exists"
            );
        }
    }

    public void validateUpdate(Long id, ClinicRequest request) {

        if (clinicRepository.existsByCodeAndIdNot(
                request.getCode(), id)) {

            throw new ResourceAlreadyExistsException(
                    "Clinic code already exists"
            );
        }

        if (clinicRepository.existsByEmailAndIdNot(
                request.getEmail(), id)) {

            throw new ResourceAlreadyExistsException(
                    "Clinic email already exists"
            );
        }
    }

    public Clinic validateExists(Long id) {

        return clinicRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Clinic not found with id: " + id
                ));
    }

    public Clinic validateDelete(Long id) {

        return validateExists(id);
    }
}