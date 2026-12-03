package ambulinktest.cloudnative.controller;

import ambulinktest.cloudnative.dto.ClinicRequest;
import ambulinktest.cloudnative.dto.ClinicResponse;
import ambulinktest.cloudnative.validation.OnCreate;
import ambulinktest.cloudnative.validation.OnUpdate;
import lombok.RequiredArgsConstructor;
import ambulinktest.cloudnative.service.ClinicService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import java.net.URI;

@RestController
@RequestMapping("/api/v1/clinics")
@RequiredArgsConstructor
public class ClinicController {

    private final ClinicService clinicService;

    @PostMapping
    public ResponseEntity<ClinicResponse> create(
            @RequestBody
            @Validated(OnCreate.class)
            ClinicRequest request
    ) {

        ClinicResponse response = clinicService.create(request);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.getId())
                .toUri();

        return ResponseEntity.created(location)
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClinicResponse> findById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                clinicService.findById(id)
        );
    }

    @GetMapping
    public ResponseEntity<Page<ClinicResponse>> findAll(
            @PageableDefault(size = 10, sort = "id")
            Pageable pageable
    ) {

        return ResponseEntity.ok(
                clinicService.findAll(pageable)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClinicResponse> update(
            @PathVariable Long id,
            @RequestBody
            @Validated(OnUpdate.class)
            ClinicRequest request
    ) {

        return ResponseEntity.ok(
                clinicService.update(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id
    ) {

        clinicService.delete(id);

        return ResponseEntity.noContent().build();
    }
}