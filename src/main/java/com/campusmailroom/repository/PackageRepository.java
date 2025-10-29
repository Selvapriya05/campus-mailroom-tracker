package com.campusmailroom.repository;

import com.campusmailroom.model.Package;
import com.campusmailroom.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Map;

@Repository
public interface PackageRepository extends JpaRepository<Package, Long> {
    List<Package> findByReceiver(User receiver);
    List<Package> findByStatus(String status);
    
    @Query("SELECT p.status, COUNT(p) FROM Package p GROUP BY p.status")
    List<Object[]> getPackageCountByStatus();
}