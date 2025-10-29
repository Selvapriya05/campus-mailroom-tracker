package com.campusmailroom.repository;

import com.campusmailroom.model.Package;
import com.campusmailroom.model.PackageLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PackageLogRepository extends JpaRepository<PackageLog, Long> {
    List<PackageLog> findByPackageEntityOrderByTimestampDesc(Package packageEntity);
}