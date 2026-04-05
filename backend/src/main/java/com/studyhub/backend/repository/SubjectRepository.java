package com.studyhub.backend.repository;

import com.studyhub.backend.entity.Subject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, UUID> {
    // JPQL, explicit query. Pageable = page format
    @Query("SELECT s FROM Subject s JOIN s.users u WHERE u.id = :userId")
    Page<Subject> findByUserId(@Param("userId") UUID userId, Pageable pageable);

    @Query("SELECT s FROM Subject s JOIN s.users u WHERE u.id = :userId AND LOWER(s.name) LIKE LOWER(CONCAT('%', :search, '%'))")
    Page<Subject> findByUserIdAndSearch(@Param("userId") UUID userId, @Param("search") String search, Pageable pageable);

    @Query("SELECT s FROM Subject s JOIN s.users u WHERE u.id = :userId AND s.id = :subjectId")
    java.util.Optional<Subject> findByIdAndUserId(@Param("subjectId") UUID subjectId, @Param("userId") UUID userId);
}
