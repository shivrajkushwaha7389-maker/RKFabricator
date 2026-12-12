
package com.rkfabricator.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rkfabricator.entity.Project;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {

}
