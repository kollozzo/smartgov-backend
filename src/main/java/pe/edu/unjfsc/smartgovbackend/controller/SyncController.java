package pe.edu.unjfsc.smartgovbackend.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.unjfsc.smartgovbackend.dto.SyncPushRequest;
import pe.edu.unjfsc.smartgovbackend.dto.SyncPushResponse;
import pe.edu.unjfsc.smartgovbackend.dto.SyncPullResponse;
import pe.edu.unjfsc.smartgovbackend.service.SyncService;

@RestController
@RequestMapping("/api/sync")
@CrossOrigin(origins = "*")
public class SyncController {

    private final SyncService syncService;

    @Autowired
    public SyncController(SyncService syncService) {
        this.syncService = syncService;
    }


    @GetMapping("/pull")
    public ResponseEntity<SyncPullResponse> pullData() {
        return ResponseEntity.ok(syncService.pullAllData());
    }


    @PostMapping("/push")
    public ResponseEntity<SyncPushResponse> pushData(@Valid @RequestBody SyncPushRequest request) {
        return ResponseEntity.ok(syncService.pushClientData(request));
    }
}

