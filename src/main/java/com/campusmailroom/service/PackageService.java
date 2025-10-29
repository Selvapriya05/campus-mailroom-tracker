package com.campusmailroom.service;

import com.campusmailroom.model.Package;
import com.campusmailroom.model.PackageLog;
import com.campusmailroom.model.User;
import com.campusmailroom.repository.PackageRepository;
import com.campusmailroom.repository.PackageLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Map;
import java.util.HashMap;

@Service
public class PackageService {
    @Autowired
    private PackageRepository packageRepository;
    
    @Autowired
    private PackageLogRepository packageLogRepository;
    
    public List<Package> getAllPackages() {
        return packageRepository.findAll();
    }
    
    public Optional<Package> getPackageById(Long id) {
        return packageRepository.findById(id);
    }
    
    public List<Package> getPackagesByReceiver(User receiver) {
        return packageRepository.findByReceiver(receiver);
    }
    
    public Package savePackage(Package packageEntity) {
        return packageRepository.save(packageEntity);
    }
    
    public Package updatePackageStatus(Long packageId, String status, User updatedBy, String remarks) {
        Optional<Package> packageOpt = packageRepository.findById(packageId);
        if (packageOpt.isPresent()) {
            Package packageEntity = packageOpt.get();
            packageEntity.setStatus(status);
            
            // Create log entry
            PackageLog log = new PackageLog(packageEntity, updatedBy, status, remarks);
            packageLogRepository.save(log);
            
            return packageRepository.save(packageEntity);
        }
        return null;
    }
    
    public List<PackageLog> getPackageLogs(Long packageId) {
        Optional<Package> packageOpt = packageRepository.findById(packageId);
        if (packageOpt.isPresent()) {
            return packageLogRepository.findByPackageEntityOrderByTimestampDesc(packageOpt.get());
        }
        return List.of();
    }
    
    public Map<String, Long> getStatusSummary() {
        List<Object[]> results = packageRepository.getPackageCountByStatus();
        Map<String, Long> summary = new HashMap<>();
        for (Object[] result : results) {
            summary.put((String) result[0], (Long) result[1]);
        }
        return summary;
    }
}