
package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.examly.springapp.model.JobPosition;

public interface JobPositionService {

    JobPosition addJobPosition(JobPosition obj);

    List<JobPosition> getAllJobPositions();

    JobPosition getJobPositionById(Long id);

    JobPosition updateJobPosition(Long id, JobPosition obj);

    Page<JobPosition> getJobPositionsWithPagination(int page, int size);
}
