package com.skillforge.service;

import com.skillforge.dto.*;
import com.skillforge.model.*;
import com.skillforge.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service
public class SkillGapService {

    private final ProjectRepository projectRepo;

    public SkillGapService(ProjectRepository projectRepo) {
        this.projectRepo = projectRepo;
    }

    @Transactional(readOnly = true)
    public List<SkillGapDTO> analyzeGaps(Long projectId) {
        Project project = projectRepo.findById(projectId).orElseThrow(() -> new RuntimeException("Project not found"));
        List<Employee> team = project.getEmployees();
        List<SkillGapDTO> gaps = new ArrayList<>();

        for (RequiredSkill req : project.getRequiredSkills()) {
            SkillGapDTO gap = new SkillGapDTO();
            gap.setSkill(req.getName());
            gap.setRequired(req.getMinProficiency());

            List<Map<String, Object>> teamSkills = new ArrayList<>();
            int maxProf = 0, totalProf = 0, count = 0;

            for (Employee emp : team) {
                Optional<Skill> skill = emp.getSkills().stream().filter(s -> s.getName().equals(req.getName())).findFirst();
                if (skill.isPresent()) {
                    int prof = skill.get().getProficiency();
                    maxProf = Math.max(maxProf, prof);
                    totalProf += prof;
                    count++;
                    Map<String, Object> ts = new HashMap<>();
                    ts.put("name", emp.getName());
                    ts.put("proficiency", prof);
                    teamSkills.add(ts);
                }
            }

            gap.setMaxInTeam(maxProf);
            gap.setAvgInTeam(count > 0 ? totalProf / count : 0);
            gap.setGap(Math.max(0, req.getMinProficiency() - maxProf));
            gap.setCoverage(count);
            gap.setTeamSkills(teamSkills);

            if (gap.getGap() == 0) {
                gap.setStatus(gap.getAvgInTeam() >= req.getMinProficiency() ? "covered" : "partial");
            } else {
                gap.setStatus("gap");
            }
            gaps.add(gap);
        }
        return gaps;
    }
}
