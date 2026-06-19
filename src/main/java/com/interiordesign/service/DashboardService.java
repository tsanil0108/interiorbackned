package com.interiordesign.service;


import com.interiordesign.dto.DashboardStatsDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final ContactService contactService;
    private final ProjectService projectService;

    public DashboardStatsDTO getStats() {
        return DashboardStatsDTO.builder()
                .totalLeads(contactService.countTotalLeads())
                .totalProjects(projectService.countTotalProjects())
                .build();
    }
}