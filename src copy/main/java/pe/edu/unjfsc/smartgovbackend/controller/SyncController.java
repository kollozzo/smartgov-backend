package pe.edu.unjfsc.smartgovbackend.controller;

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

    // Endpoint PULL: El cliente Android descarga toda la base de datos para guardarla localmente en SQLite
    @GetMapping("/pull")
    public ResponseEntity<SyncPullResponse> pullData() {
        return ResponseEntity.ok(syncService.pullAllData());
    }

    // Endpoint PUSH: El cliente Android sube los lotes de registros creados en modo Offline
    @PostMapping("/push")
    public ResponseEntity<SyncPushResponse> pushData(@RequestBody SyncPushRequest request) {
        return ResponseEntity.ok(syncService.pushClientData(request));
    }
}
