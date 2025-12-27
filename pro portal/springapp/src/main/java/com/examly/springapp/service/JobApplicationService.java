// package com.examly.springapp.service;

// import java.util.List;
// import com.examly.springapp.model.JobApplication;

// public interface JobApplicationService {

//     JobApplication save(JobApplication jobApplication);

//     List<JobApplication> getAll();

//     JobApplication update(Long id, JobApplication jobApplication);

//     void delete(Long id);
// }
package com.examly.springapp.service;

import java.util.List;

public interface JobApplicationService {
    Object addJobApplication(Object obj);
    List<Object> getAllJobApplications();
    Object getJobApplicationById(int id);
    Object updateJobApplication(int id, Object obj);
    boolean deleteJobApplication(int id);
}
