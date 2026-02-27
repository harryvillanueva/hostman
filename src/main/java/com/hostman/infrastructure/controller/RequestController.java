package com.hostman.infrastructure.controller;

import com.hostman.application.usecase.SendRequestUseCase;
import com.hostman.core.entity.HttpRequest;
import com.hostman.core.service.IRequestHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/requests")
public class RequestController {

    @Autowired
    private SendRequestUseCase sendRequestUseCase;

    @Autowired
    private IRequestHistoryService historyService;

    @PostMapping("/send")
    public ResponseEntity<Object> sendRequest(@RequestBody HttpRequest request) {
        Object result = sendRequestUseCase.execute(request);

        if (result instanceof Map && ((Map<?, ?>) result).containsKey("error")) {
            return ResponseEntity.status(500).body(result);
        }

        return ResponseEntity.ok(result);
    }

    @GetMapping("/history")
    public List<HttpRequest> getHistory(){
        return historyService.getAllHistory();
    }

    @DeleteMapping("/history/{id}")
    public ResponseEntity<Void> deleteHistory(@PathVariable Long id) {
        historyService.deleteById(id);
        return ResponseEntity.noContent().build(); // Respuesta 204: Éxito pero sin contenido
    }
}
