package ru.belov.ourabroad.web.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.belov.ourabroad.api.usecases.change.specialistservice.ChangeSpecialistServiceUseCase;
import ru.belov.ourabroad.api.usecases.create.specialistservice.CreateSpecialistServiceUseCase;
import ru.belov.ourabroad.api.usecases.delete.specialistservice.DeleteSpecialistServiceUseCase;
import ru.belov.ourabroad.api.usecases.get.specialistservice.GetServicesByProfileIdUseCase;

/**
 * HTTP-адаптер {@code /api/specialist-services}: создание, изменение, удаление и список услуг специалиста.
 * Только вызывает use case; нормы — в openspec/docs/ssot/specialists.md и openspec/docs/ssot/http-and-errors.md.
 */
@RestController
@RequestMapping("/api/specialist-services")
@RequiredArgsConstructor
@Slf4j
public class SpecialistServiceController {

    private final CreateSpecialistServiceUseCase createSpecialistServiceUseCase;
    private final ChangeSpecialistServiceUseCase changeSpecialistServiceUseCase;
    private final DeleteSpecialistServiceUseCase deleteSpecialistServiceUseCase;
    private final GetServicesByProfileIdUseCase getServicesByProfileIdUseCase;

    /** Создаёт услугу через {@link CreateSpecialistServiceUseCase}. */
    @PostMapping
    public ResponseEntity<CreateSpecialistServiceUseCase.Response> create(
            @RequestBody CreateSpecialistServiceUseCase.Request request
    ) {
        log.info("[profileId: {}] Request to create specialist service", request.specialistProfileId());
        var response = createSpecialistServiceUseCase.execute(request);
        return ResponseEntity.ok(response);
    }

    /** Меняет услугу через {@link ChangeSpecialistServiceUseCase}. */
    @PatchMapping
    public ResponseEntity<ChangeSpecialistServiceUseCase.Response> update(
            @RequestBody ChangeSpecialistServiceUseCase.Request request
    ) {
        log.info("[serviceId: {}] Request to change specialist service", request.serviceId());
        var response = changeSpecialistServiceUseCase.execute(request);
        return ResponseEntity.ok(response);
    }

    /** Удаляет услугу через {@link DeleteSpecialistServiceUseCase}; статус ответа по исходу сценария. */
    @DeleteMapping("/{serviceId}")
    public ResponseEntity<DeleteSpecialistServiceUseCase.Response> delete(
            @PathVariable("serviceId") String serviceId
    ) {
        log.info("[serviceId: {}] Request to delete specialist service", serviceId);
        DeleteSpecialistServiceUseCase.Response response = deleteSpecialistServiceUseCase.delete(serviceId);
        if (!response.success()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
        return ResponseEntity.ok(response);
    }

    /** Возвращает услуги профиля через {@link GetServicesByProfileIdUseCase}. */
    @GetMapping
    public ResponseEntity<GetServicesByProfileIdUseCase.Response> listByProfile(
            @RequestParam("profileId") String profileId
    ) {
        log.info("[profileId: {}] Request to list specialist services by profile id", profileId);
        var request = new GetServicesByProfileIdUseCase.Request(profileId);
        var response = getServicesByProfileIdUseCase.execute(request);
        return ResponseEntity.ok(response);
    }
}

