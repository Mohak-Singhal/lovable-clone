package com.pojects.lovable_clone.repository;

import com.pojects.lovable_clone.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProjectRepository extends JpaRepository<Project,Long> {
    Optional<Project> findByIdAndOwnerId(Long id, Long ownerId);
    @Query("""
SELECT p FROM Project p
WHERE p.deletedAt IS NULL
AND (p.owner.id)= :userId
ORDER BY p.updatedAt DESC
""")
    List<Project> findAllAcessibleByUser(@Param("userId")Long userId);

    @Query("""
SELECT p from Project p
LEFT JOIN FETCH p.owner
WHERE p.id = :projectId
    AND p.deletedAt IS NULL
    AND p.owner.id =:userID
""")
    Optional<Project> findAllAccessibleProjectById(@Param("projectId") Long projectId,
                                                   @Param("userId") Long userId );
}
