package ambulinktest.cloudnative.service.impl;

import ambulinktest.cloudnative.dto.ClinicRequest;
import ambulinktest.cloudnative.dto.ClinicResponse;
import ambulinktest.cloudnative.entity.Clinic;
import ambulinktest.cloudnative.mapper.ClinicMapper;
import ambulinktest.cloudnative.repositories.ClinicRepository;
import ambulinktest.cloudnative.service.ClinicService;
import ambulinktest.cloudnative.validation.ClinicValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ClinicServiceImpl implements ClinicService {

    private final ClinicRepository clinicRepository;
    private final ClinicMapper clinicMapper;
    private final ClinicValidator clinicValidator;

    @Override
    @Transactional
    public ClinicResponse create(ClinicRequest request) {

        clinicValidator.validateCreate(request);

        Clinic clinic = clinicMapper.toEntity(request);

        Clinic savedClinic = clinicRepository.save(clinic);

        return clinicMapper.toResponse(savedClinic);
    }

    @Override
    @Transactional
    public ClinicResponse update(Long id, ClinicRequest request) {

        Clinic clinic = clinicValidator.validateExists(id);

        clinicValidator.validateUpdate(id, request);

        clinicMapper.updateEntity(request, clinic);

        Clinic updatedClinic = clinicRepository.save(clinic);

        return clinicMapper.toResponse(updatedClinic);
    }

    @Override
    public ClinicResponse findById(Long id) {

        Clinic clinic = clinicValidator.validateExists(id);

        return clinicMapper.toResponse(clinic);
    }

    @Override
    public Page<ClinicResponse> findAll(Pageable pageable) {

        return clinicRepository.findAll(pageable)
                .map(clinicMapper::toResponse);
    }

    @Override
    @Transactional
    public void delete(Long id) {

        Clinic clinic = clinicValidator.validateDelete(id);

        clinicRepository.delete(clinic);
    }
}