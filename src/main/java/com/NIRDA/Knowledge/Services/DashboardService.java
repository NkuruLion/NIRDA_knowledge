package com.NIRDA.Knowledge.Services;


import com.NIRDA.Knowledge.Models.enums.ApplicationStatus;
import com.NIRDA.Knowledge.Models.enums.ProjectStatus;
import com.NIRDA.Knowledge.Respository.ApplicationRepository;
import com.NIRDA.Knowledge.Respository.ProjectRepository;
import com.NIRDA.Knowledge.Respository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class DashboardService {

    private final ApplicationRepository applicationRepository;
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public DashboardService(ApplicationRepository applicationRepository,
                            ProjectRepository projectRepository,
                            UserRepository userRepository) {
        this.applicationRepository = applicationRepository;
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }


    public Map<String, Object> getPrimaryUserDashboard(String userEmail) {
        Map<String, Object> data = new HashMap<>();
        data.put("applications_submitted", applicationRepository.countByUser_Email(userEmail));
        data.put("projects_in_progress", projectRepository.countByAssignedStaff_EmailAndCurrentStatus(userEmail, ProjectStatus.IN_PROGRESS));
        data.put("completed_projects", projectRepository.countByAssignedStaff_EmailAndCurrentStatus(userEmail, ProjectStatus.COMPLETED));
        return data;
    }


    public Map<String, Object> getSecondaryUserDashboard() {
        Map<String, Object> data = new HashMap<>();
        data.put("total_users", userRepository.count());
        data.put("total_applications", applicationRepository.count());
        data.put("applications_pending", applicationRepository.countByStatus(ApplicationStatus.PENDING));
        data.put("applications_approved", applicationRepository.countByStatus(ApplicationStatus.APPROVED));
        data.put("active_projects", projectRepository.countByCurrentStatus(ProjectStatus.IN_PROGRESS));
        data.put("completed_projects", projectRepository.countByCurrentStatus(ProjectStatus.COMPLETED));
        return data;
    }
}
