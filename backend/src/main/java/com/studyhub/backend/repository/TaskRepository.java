package com.studyhub.backend.repository;

import com.studyhub.backend.entity.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface TaskRepository extends JpaRepository<Task, UUID> {
    // JPQL
    @Query("SELECT t FROM Task t WHERE t.user.id = :userId AND t.subject.id = :subjectId")
    Page<Task> findByUserIdAndSubjectId(@Param("userId") UUID userId, @Param("subjectId") UUID subjectId, Pageable pageable);

    @Query("SELECT t FROM Task t WHERE t.user.id = :userId")
    Page<Task> findByUserId(@Param("userId") UUID userId, Pageable pageable);

    @Query("SELECT t FROM Task t WHERE t.user.id = :userId AND LOWER(t.title) LIKE LOWER(CONCAT('%', :search, '%'))")
    Page<Task> findByUserIdAndSearch(@Param("userId") UUID userId, @Param("search") String search, Pageable pageable);

    @Query("SELECT t FROM Task t WHERE t.id = :taskId AND t.user.id = :userId")
    Optional<Task> findByIdAndUserId(@Param("taskId") UUID taskId, @Param("userId") UUID userId);
}
