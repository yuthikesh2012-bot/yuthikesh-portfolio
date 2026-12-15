package com.yuthikesh.portfolio.repository;

import com.yuthikesh.portfolio.model.ProjectItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProjectItemRepository extends JpaRepository<ProjectItem, Long> {
    List<ProjectItem> findAllByOrderByIndexCodeAsc();
}
