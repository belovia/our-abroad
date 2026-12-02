package ru.belov.ourabroad.web.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.belov.ourabroad.api.usecases.change.verification.CompleteVerificationUseCase;
import ru.belov.ourabroad.api.usecases.change.verification.RejectVerificationUseCase;
import ru.belov.ourabroad.api.usecases.create.verification.CreateVerificationUseCase;
import ru.belov.ourabroad.api.usecases.get.verification.GetVerificationByIdUseCase;
import ru.belov.ourabroad.api.usecases.get.verification.GetVerificationsByUserIdUseCase;

/**
 * REST-контроллер верификаций: {@code /api/verifications}; делегирует use case.
 * См. openspec/docs/ssot/verification.md и openspec/docs/ssot/http-and-errors.md.
 */
@RestController
@RequestMapping("/api/verifications")
@RequiredArgsConstructor
@Slf4j
public class VerificationController {

    private final CreateVerificationUseCase createVerificationUseCase;
    private final GetVerificationByIdUseCase getVerificationByIdUseCase;
    private final GetVerificationsByUserIdUseCase getVerificationsByUserIdUseCase;
    private final CompleteVerificationUseCase completeVerificationUseCase;
    private final RejectVerificationUseCase rejectVerificationUseCase;

    /** Создаёт верификацию для текущего пользователя. */
    @PostMapping
    public ResponseEntity<CreateVerificationUseCase.Response> create(
            @RequestBody CreateVerificationUseCase.Request request
    ) {
        log.info("Request to create verification");
        return ResponseEntity.ok(createVerificationUseCase.execute(request));
    }

    /** Возвращает верификацию по идентификатору. */
    @GetMapping("/by-id")
    public ResponseEntity<GetVerificationByIdUseCase.Response> getById(
            @RequestParam("id") String verificationId
    ) {
        log.info("[verificationId: {}] Request to get verification", verificationId);
        var request = new GetVerificationByIdUseCase.Request(verificationId);
        return ResponseEntity.ok(getVerificationByIdUseCase.execute(request));
    }

    /** Возвращает верификации текущего пользователя. */
    @GetMapping("/mine")
    public ResponseEntity<GetVerificationsByUserIdUseCase.Response> listMine() {
        log.info("Request to list verifications for current user");
        return ResponseEntity.ok(getVerificationsByUserIdUseCase.execute(new GetVerificationsByUserIdUseCase.Request()));
    }

    /** Завершает верификацию (use case {@code CompleteVerificationUseCase}). */
    @PatchMapping("/{id}/complete")
    public ResponseEntity<CompleteVerificationUseCase.Response> complete(
            @PathVariable("id") String verificationId
    ) {
        log.info("[verificationId: {}] Request to complete verification", verificationId);
        var request = new CompleteVerificationUseCase.Request(verificationId);
        return ResponseEntity.ok(completeVerificationUseCase.execute(request));
    }

    /** Отклоняет верификацию (use case {@code RejectVerificationUseCase}). */
    @PatchMapping("/{id}/reject")
    public ResponseEntity<RejectVerificationUseCase.Response> reject(
            @PathVariable("id") String verificationId
    ) {
        log.info("[verificationId: {}] Request to reject verification", verificationId);
        var request = new RejectVerificationUseCase.Request(verificationId);
        return ResponseEntity.ok(rejectVerificationUseCase.execute(request));
    }
}
