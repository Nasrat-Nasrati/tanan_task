package com.tanan.task.repository;

import com.tanan.task.domain.Usage;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Usage entity.
 */
@SuppressWarnings("unused")
@Repository
public interface UsageRepository extends JpaRepository<Usage, Long> {}
