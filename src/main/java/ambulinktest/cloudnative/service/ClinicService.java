package ambulinktest.cloudnative.service;

import ambulinktest.cloudnative.dto.ClinicRequest;
import ambulinktest.cloudnative.dto.ClinicResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ClinicService {

    ClinicResponse create(ClinicRequest request);

    ClinicResponse update(Long id, ClinicRequest request);

    ClinicResponse findById(Long id);

    Page<ClinicResponse> findAll(Pageable pageable);

    void delete(Long id);
}
