package com.campusmailroom.controller;

import com.campusmailroom.model.Package;
import com.campusmailroom.model.PackageLog;
import com.campusmailroom.model.User;
import com.campusmailroom.service.PackageService;
import com.campusmailroom.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/packages")
public class PackageController {
    @Autowired
    private PackageService packageService;
    
    @Autowired
    private UserService userService;
    
    @GetMapping
    public List<Package> getAllPackages() {
        return packageService.getAllPackages();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Package> getPackageById(@PathVariable Long id) {
        Optional<Package> packageOpt = packageService.getPackageById(id);
        return packageOpt.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Package>> getPackagesForUser(@PathVariable Long userId) {
        Optional<User> user = userService.getUserById(userId);
        if (user.isPresent()) {
            List<Package> packages = packageService.getPackagesByReceiver(user.get());
            return ResponseEntity.ok(packages);
        }
        return ResponseEntity.notFound().build();
    }
    
    @PostMapping
    public ResponseEntity<Package> logNewPackage(@RequestBody Package packageEntity) {
        Package savedPackage = packageService.savePackage(packageEntity);
        return ResponseEntity.ok(savedPackage);
    }
    
    @PostMapping("/{id}/status")
    public ResponseEntity<Package> updatePackageStatus(
            @PathVariable Long id,
            @RequestParam String status,
            @RequestParam Long updatedBy,
            @RequestParam(required = false) String remarks) {
        
        Optional<User> user = userService.getUserById(updatedBy);
        if (user.isPresent()) {
            Package updatedPackage = packageService.updatePackageStatus(id, status, user.get(), remarks);
            if (updatedPackage != null) {
                return ResponseEntity.ok(updatedPackage);
            }
        }
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping("/{id}/logs")
    public ResponseEntity<List<PackageLog>> getPackageLogs(@PathVariable Long id) {
        List<PackageLog> logs = packageService.getPackageLogs(id);
        return ResponseEntity.ok(logs);
    }
}