package com.skillforge.config;

import com.skillforge.model.*;
import com.skillforge.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.*;

@Component
public class DataInitializer implements CommandLineRunner {

    private final EmployeeRepository employeeRepo;
    private final ProjectRepository projectRepo;

    public DataInitializer(EmployeeRepository employeeRepo, ProjectRepository projectRepo) {
        this.employeeRepo = employeeRepo;
        this.projectRepo = projectRepo;
    }

    @Override
    public void run(String... args) {
        if (employeeRepo.count() > 0) return;

        Employee e1 = new Employee();
        e1.setName("Arjun Mehta"); e1.setEmail("arjun@co.com");
        e1.setDepartment("Engineering"); e1.setTitle("Senior Full Stack Developer");
        e1.setLocation("Bengaluru"); e1.setAvailability(75);
        e1.setJoinDate("2021-03-15"); e1.setBio("Passionate full-stack developer with 6+ years building scalable web apps.");
        {Skill s=new Skill();s.setName("React");s.setProficiency(92);s.setCategory("Frontend");s.setEmployee(e1);e1.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Node.js");s.setProficiency(88);s.setCategory("Backend");s.setEmployee(e1);e1.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Python");s.setProficiency(75);s.setCategory("Backend");s.setEmployee(e1);e1.getSkills().add(s);}
        {Skill s=new Skill();s.setName("AWS");s.setProficiency(80);s.setCategory("Cloud");s.setEmployee(e1);e1.getSkills().add(s);}
        {Skill s=new Skill();s.setName("TypeScript");s.setProficiency(85);s.setCategory("Frontend");s.setEmployee(e1);e1.getSkills().add(s);}
        {Skill s=new Skill();s.setName("MongoDB");s.setProficiency(78);s.setCategory("Database");s.setEmployee(e1);e1.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Docker");s.setProficiency(70);s.setCategory("DevOps");s.setEmployee(e1);e1.getSkills().add(s);}
        {Certification c=new Certification();c.setName("AWS Solutions Architect");c.setIssuer("Amazon");c.setDateObtained("2023-01-15");c.setExpiryDate("2026-01-15");c.setStatus("active");c.setEmployee(e1);e1.getCertifications().add(c);}
        {Certification c=new Certification();c.setName("React Developer Certified");c.setIssuer("Meta");c.setDateObtained("2022-06-20");c.setExpiryDate("2025-06-20");c.setStatus("expiring");c.setEmployee(e1);e1.getCertifications().add(c);}
        employeeRepo.save(e1);

        Employee e2 = new Employee();
        e2.setName("Priya Sharma"); e2.setEmail("priya@co.com");
        e2.setDepartment("Design"); e2.setTitle("Lead UX Designer");
        e2.setLocation("Mumbai"); e2.setAvailability(60);
        e2.setJoinDate("2020-07-01"); e2.setBio("Creative UX designer focused on user-centered design.");
        {Skill s=new Skill();s.setName("Figma");s.setProficiency(95);s.setCategory("Design");s.setEmployee(e2);e2.getSkills().add(s);}
        {Skill s=new Skill();s.setName("UI/UX Design");s.setProficiency(92);s.setCategory("Design");s.setEmployee(e2);e2.getSkills().add(s);}
        {Skill s=new Skill();s.setName("CSS");s.setProficiency(80);s.setCategory("Frontend");s.setEmployee(e2);e2.getSkills().add(s);}
        {Skill s=new Skill();s.setName("User Research");s.setProficiency(88);s.setCategory("Design");s.setEmployee(e2);e2.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Prototyping");s.setProficiency(90);s.setCategory("Design");s.setEmployee(e2);e2.getSkills().add(s);}
        {Skill s=new Skill();s.setName("HTML");s.setProficiency(75);s.setCategory("Frontend");s.setEmployee(e2);e2.getSkills().add(s);}
        {Certification c=new Certification();c.setName("Google UX Design Certificate");c.setIssuer("Google");c.setDateObtained("2022-09-10");c.setExpiryDate("2027-09-10");c.setStatus("active");c.setEmployee(e2);e2.getCertifications().add(c);}
        employeeRepo.save(e2);

        Employee e3 = new Employee();
        e3.setName("Rahul Verma"); e3.setEmail("rahul@co.com");
        e3.setDepartment("Data Science"); e3.setTitle("Machine Learning Engineer");
        e3.setLocation("Hyderabad"); e3.setAvailability(40);
        e3.setJoinDate("2022-01-10"); e3.setBio("ML engineer specializing in NLP and computer vision.");
        {Skill s=new Skill();s.setName("Python");s.setProficiency(95);s.setCategory("Backend");s.setEmployee(e3);e3.getSkills().add(s);}
        {Skill s=new Skill();s.setName("TensorFlow");s.setProficiency(90);s.setCategory("AI/ML");s.setEmployee(e3);e3.getSkills().add(s);}
        {Skill s=new Skill();s.setName("PyTorch");s.setProficiency(88);s.setCategory("AI/ML");s.setEmployee(e3);e3.getSkills().add(s);}
        {Skill s=new Skill();s.setName("SQL");s.setProficiency(82);s.setCategory("Database");s.setEmployee(e3);e3.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Data Analysis");s.setProficiency(85);s.setCategory("Data");s.setEmployee(e3);e3.getSkills().add(s);}
        {Skill s=new Skill();s.setName("NLP");s.setProficiency(87);s.setCategory("AI/ML");s.setEmployee(e3);e3.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Computer Vision");s.setProficiency(80);s.setCategory("AI/ML");s.setEmployee(e3);e3.getSkills().add(s);}
        {Certification c=new Certification();c.setName("TensorFlow Developer");c.setIssuer("Google");c.setDateObtained("2023-03-01");c.setExpiryDate("2026-03-01");c.setStatus("active");c.setEmployee(e3);e3.getCertifications().add(c);}
        {Certification c=new Certification();c.setName("AWS ML Specialty");c.setIssuer("Amazon");c.setDateObtained("2023-08-15");c.setExpiryDate("2026-08-15");c.setStatus("active");c.setEmployee(e3);e3.getCertifications().add(c);}
        employeeRepo.save(e3);

        Employee e4 = new Employee();
        e4.setName("Sneha Patel"); e4.setEmail("sneha@co.com");
        e4.setDepartment("Engineering"); e4.setTitle("Backend Developer");
        e4.setLocation("Pune"); e4.setAvailability(90);
        e4.setJoinDate("2023-02-20"); e4.setBio("Backend specialist in microservices and distributed systems.");
        {Skill s=new Skill();s.setName("Java");s.setProficiency(90);s.setCategory("Backend");s.setEmployee(e4);e4.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Spring Boot");s.setProficiency(88);s.setCategory("Backend");s.setEmployee(e4);e4.getSkills().add(s);}
        {Skill s=new Skill();s.setName("PostgreSQL");s.setProficiency(85);s.setCategory("Database");s.setEmployee(e4);e4.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Kafka");s.setProficiency(75);s.setCategory("Backend");s.setEmployee(e4);e4.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Docker");s.setProficiency(80);s.setCategory("DevOps");s.setEmployee(e4);e4.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Kubernetes");s.setProficiency(72);s.setCategory("DevOps");s.setEmployee(e4);e4.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Redis");s.setProficiency(78);s.setCategory("Database");s.setEmployee(e4);e4.getSkills().add(s);}
        {Certification c=new Certification();c.setName("Oracle Java SE 11");c.setIssuer("Oracle");c.setDateObtained("2022-11-01");c.setExpiryDate("2025-11-01");c.setStatus("expiring");c.setEmployee(e4);e4.getCertifications().add(c);}
        {Certification c=new Certification();c.setName("Spring Professional");c.setIssuer("VMware");c.setDateObtained("2023-05-15");c.setExpiryDate("2026-05-15");c.setStatus("active");c.setEmployee(e4);e4.getCertifications().add(c);}
        employeeRepo.save(e4);

        Employee e5 = new Employee();
        e5.setName("Vikram Singh"); e5.setEmail("vikram@co.com");
        e5.setDepartment("DevOps"); e5.setTitle("Senior DevOps Engineer");
        e5.setLocation("Delhi"); e5.setAvailability(55);
        e5.setJoinDate("2021-09-05"); e5.setBio("DevOps expert in CI/CD and cloud architecture.");
        {Skill s=new Skill();s.setName("AWS");s.setProficiency(93);s.setCategory("Cloud");s.setEmployee(e5);e5.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Terraform");s.setProficiency(90);s.setCategory("DevOps");s.setEmployee(e5);e5.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Docker");s.setProficiency(92);s.setCategory("DevOps");s.setEmployee(e5);e5.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Kubernetes");s.setProficiency(88);s.setCategory("DevOps");s.setEmployee(e5);e5.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Jenkins");s.setProficiency(85);s.setCategory("DevOps");s.setEmployee(e5);e5.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Linux");s.setProficiency(90);s.setCategory("DevOps");s.setEmployee(e5);e5.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Python");s.setProficiency(70);s.setCategory("Backend");s.setEmployee(e5);e5.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Ansible");s.setProficiency(82);s.setCategory("DevOps");s.setEmployee(e5);e5.getSkills().add(s);}
        {Certification c=new Certification();c.setName("AWS DevOps Professional");c.setIssuer("Amazon");c.setDateObtained("2022-04-20");c.setExpiryDate("2025-04-20");c.setStatus("expiring");c.setEmployee(e5);e5.getCertifications().add(c);}
        {Certification c=new Certification();c.setName("CKA Kubernetes Admin");c.setIssuer("CNCF");c.setDateObtained("2023-07-01");c.setExpiryDate("2026-07-01");c.setStatus("active");c.setEmployee(e5);e5.getCertifications().add(c);}
        {Certification c=new Certification();c.setName("Terraform Associate");c.setIssuer("HashiCorp");c.setDateObtained("2023-01-10");c.setExpiryDate("2025-01-10");c.setStatus("expired");c.setEmployee(e5);e5.getCertifications().add(c);}
        employeeRepo.save(e5);

        Employee e6 = new Employee();
        e6.setName("Ananya Reddy"); e6.setEmail("ananya@co.com");
        e6.setDepartment("Marketing"); e6.setTitle("Digital Marketing Manager");
        e6.setLocation("Chennai"); e6.setAvailability(80);
        e6.setJoinDate("2022-06-15"); e6.setBio("Data-driven marketer with expertise in SEO.");
        {Skill s=new Skill();s.setName("SEO");s.setProficiency(90);s.setCategory("Marketing");s.setEmployee(e6);e6.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Google Analytics");s.setProficiency(88);s.setCategory("Marketing");s.setEmployee(e6);e6.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Content Strategy");s.setProficiency(85);s.setCategory("Marketing");s.setEmployee(e6);e6.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Social Media");s.setProficiency(82);s.setCategory("Marketing");s.setEmployee(e6);e6.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Email Marketing");s.setProficiency(80);s.setCategory("Marketing");s.setEmployee(e6);e6.getSkills().add(s);}
        {Skill s=new Skill();s.setName("SQL");s.setProficiency(60);s.setCategory("Database");s.setEmployee(e6);e6.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Data Analysis");s.setProficiency(65);s.setCategory("Data");s.setEmployee(e6);e6.getSkills().add(s);}
        {Certification c=new Certification();c.setName("Google Analytics Certified");c.setIssuer("Google");c.setDateObtained("2023-02-01");c.setExpiryDate("2026-02-01");c.setStatus("active");c.setEmployee(e6);e6.getCertifications().add(c);}
        {Certification c=new Certification();c.setName("HubSpot Inbound Marketing");c.setIssuer("HubSpot");c.setDateObtained("2022-10-15");c.setExpiryDate("2024-10-15");c.setStatus("expired");c.setEmployee(e6);e6.getCertifications().add(c);}
        employeeRepo.save(e6);

        Employee e7 = new Employee();
        e7.setName("Karthik Nair"); e7.setEmail("karthik@co.com");
        e7.setDepartment("Engineering"); e7.setTitle("Frontend Developer");
        e7.setLocation("Bengaluru"); e7.setAvailability(85);
        e7.setJoinDate("2023-08-01"); e7.setBio("Frontend enthusiast with keen eye for performance.");
        {Skill s=new Skill();s.setName("React");s.setProficiency(88);s.setCategory("Frontend");s.setEmployee(e7);e7.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Vue.js");s.setProficiency(80);s.setCategory("Frontend");s.setEmployee(e7);e7.getSkills().add(s);}
        {Skill s=new Skill();s.setName("TypeScript");s.setProficiency(82);s.setCategory("Frontend");s.setEmployee(e7);e7.getSkills().add(s);}
        {Skill s=new Skill();s.setName("CSS");s.setProficiency(90);s.setCategory("Frontend");s.setEmployee(e7);e7.getSkills().add(s);}
        {Skill s=new Skill();s.setName("JavaScript");s.setProficiency(92);s.setCategory("Frontend");s.setEmployee(e7);e7.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Next.js");s.setProficiency(78);s.setCategory("Frontend");s.setEmployee(e7);e7.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Tailwind CSS");s.setProficiency(88);s.setCategory("Frontend");s.setEmployee(e7);e7.getSkills().add(s);}
        {Certification c=new Certification();c.setName("Meta Frontend Developer");c.setIssuer("Meta");c.setDateObtained("2023-11-01");c.setExpiryDate("2026-11-01");c.setStatus("active");c.setEmployee(e7);e7.getCertifications().add(c);}
        employeeRepo.save(e7);

        Employee e8 = new Employee();
        e8.setName("Meera Joshi"); e8.setEmail("meera@co.com");
        e8.setDepartment("Product"); e8.setTitle("Senior Product Manager");
        e8.setLocation("Bengaluru"); e8.setAvailability(50);
        e8.setJoinDate("2020-11-20"); e8.setBio("Strategic product manager in B2B SaaS.");
        {Skill s=new Skill();s.setName("Product Strategy");s.setProficiency(92);s.setCategory("Product");s.setEmployee(e8);e8.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Agile/Scrum");s.setProficiency(90);s.setCategory("Product");s.setEmployee(e8);e8.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Data Analysis");s.setProficiency(78);s.setCategory("Data");s.setEmployee(e8);e8.getSkills().add(s);}
        {Skill s=new Skill();s.setName("SQL");s.setProficiency(70);s.setCategory("Database");s.setEmployee(e8);e8.getSkills().add(s);}
        {Skill s=new Skill();s.setName("User Research");s.setProficiency(82);s.setCategory("Design");s.setEmployee(e8);e8.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Roadmapping");s.setProficiency(88);s.setCategory("Product");s.setEmployee(e8);e8.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Stakeholder Mgmt");s.setProficiency(90);s.setCategory("Product");s.setEmployee(e8);e8.getSkills().add(s);}
        {Certification c=new Certification();c.setName("Certified Scrum Product Owner");c.setIssuer("Scrum Alliance");c.setDateObtained("2021-05-01");c.setExpiryDate("2025-05-01");c.setStatus("expiring");c.setEmployee(e8);e8.getCertifications().add(c);}
        {Certification c=new Certification();c.setName("Pragmatic Marketing");c.setIssuer("Pragmatic Institute");c.setDateObtained("2022-03-10");c.setExpiryDate("2027-03-10");c.setStatus("active");c.setEmployee(e8);e8.getCertifications().add(c);}
        employeeRepo.save(e8);

        Employee e9 = new Employee();
        e9.setName("Deepak Kumar"); e9.setEmail("deepak@co.com");
        e9.setDepartment("Data Science"); e9.setTitle("Data Analyst");
        e9.setLocation("Noida"); e9.setAvailability(95);
        e9.setJoinDate("2024-01-15"); e9.setBio("Data analyst with strong SQL skills.");
        {Skill s=new Skill();s.setName("SQL");s.setProficiency(88);s.setCategory("Database");s.setEmployee(e9);e9.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Python");s.setProficiency(72);s.setCategory("Backend");s.setEmployee(e9);e9.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Excel");s.setProficiency(90);s.setCategory("Data");s.setEmployee(e9);e9.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Tableau");s.setProficiency(80);s.setCategory("Data");s.setEmployee(e9);e9.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Data Analysis");s.setProficiency(78);s.setCategory("Data");s.setEmployee(e9);e9.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Power BI");s.setProficiency(75);s.setCategory("Data");s.setEmployee(e9);e9.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Statistics");s.setProficiency(70);s.setCategory("Data");s.setEmployee(e9);e9.getSkills().add(s);}
        {Certification c=new Certification();c.setName("Microsoft Data Analyst Associate");c.setIssuer("Microsoft");c.setDateObtained("2024-02-01");c.setExpiryDate("2027-02-01");c.setStatus("active");c.setEmployee(e9);e9.getCertifications().add(c);}
        employeeRepo.save(e9);

        Employee e10 = new Employee();
        e10.setName("Riya Gupta"); e10.setEmail("riya@co.com");
        e10.setDepartment("Engineering"); e10.setTitle("QA Lead");
        e10.setLocation("Gurugram"); e10.setAvailability(70);
        e10.setJoinDate("2021-06-01"); e10.setBio("QA professional in test automation.");
        {Skill s=new Skill();s.setName("Selenium");s.setProficiency(92);s.setCategory("Testing");s.setEmployee(e10);e10.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Jest");s.setProficiency(85);s.setCategory("Testing");s.setEmployee(e10);e10.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Cypress");s.setProficiency(88);s.setCategory("Testing");s.setEmployee(e10);e10.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Python");s.setProficiency(75);s.setCategory("Backend");s.setEmployee(e10);e10.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Java");s.setProficiency(70);s.setCategory("Backend");s.setEmployee(e10);e10.getSkills().add(s);}
        {Skill s=new Skill();s.setName("API Testing");s.setProficiency(90);s.setCategory("Testing");s.setEmployee(e10);e10.getSkills().add(s);}
        {Skill s=new Skill();s.setName("Performance Testing");s.setProficiency(82);s.setCategory("Testing");s.setEmployee(e10);e10.getSkills().add(s);}
        {Skill s=new Skill();s.setName("CI/CD");s.setProficiency(75);s.setCategory("DevOps");s.setEmployee(e10);e10.getSkills().add(s);}
        {Certification c=new Certification();c.setName("ISTQB Foundation");c.setIssuer("ISTQB");c.setDateObtained("2021-08-01");c.setExpiryDate("2099-12-31");c.setStatus("active");c.setEmployee(e10);e10.getCertifications().add(c);}
        {Certification c=new Certification();c.setName("AWS Cloud Practitioner");c.setIssuer("Amazon");c.setDateObtained("2023-06-01");c.setExpiryDate("2026-06-01");c.setStatus("active");c.setEmployee(e10);e10.getCertifications().add(c);}
        employeeRepo.save(e10);

        // Load all saved employees
        List<Employee> allEmps = employeeRepo.findAll();

        Project p1 = new Project();
        p1.setName("E-Commerce Platform v2.0"); p1.setDescription("Complete redesign and rebuild of customer-facing e-commerce platform.");
        p1.setStatus("active"); p1.setPriority("high");
        p1.setBudget("$450K"); p1.setStartDate("2025-10-01"); p1.setEndDate("2026-09-30");
        {RequiredSkill r=new RequiredSkill();r.setName("React");r.setMinProficiency(80);r.setProject(p1);p1.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("Node.js");r.setMinProficiency(75);r.setProject(p1);p1.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("AWS");r.setMinProficiency(70);r.setProject(p1);p1.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("UI/UX Design");r.setMinProficiency(80);r.setProject(p1);p1.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("TypeScript");r.setMinProficiency(75);r.setProject(p1);p1.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("Docker");r.setMinProficiency(65);r.setProject(p1);p1.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("Selenium");r.setMinProficiency(70);r.setProject(p1);p1.getRequiredSkills().add(r);}
        p1.getEmployees().add(allEmps.get(0));
        p1.getEmployees().add(allEmps.get(1));
        p1.getEmployees().add(allEmps.get(4));
        p1.getEmployees().add(allEmps.get(6));
        p1.getEmployees().add(allEmps.get(7));
        p1.getEmployees().add(allEmps.get(9));
        projectRepo.save(p1);

        Project p2 = new Project();
        p2.setName("AI Recommendation Engine"); p2.setDescription("Build ML-powered product recommendation system.");
        p2.setStatus("active"); p2.setPriority("high");
        p2.setBudget("$320K"); p2.setStartDate("2026-01-15"); p2.setEndDate("2026-12-31");
        {RequiredSkill r=new RequiredSkill();r.setName("Python");r.setMinProficiency(85);r.setProject(p2);p2.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("TensorFlow");r.setMinProficiency(80);r.setProject(p2);p2.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("NLP");r.setMinProficiency(75);r.setProject(p2);p2.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("Data Analysis");r.setMinProficiency(70);r.setProject(p2);p2.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("AWS");r.setMinProficiency(65);r.setProject(p2);p2.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("SQL");r.setMinProficiency(70);r.setProject(p2);p2.getRequiredSkills().add(r);}
        p2.getEmployees().add(allEmps.get(2));
        p2.getEmployees().add(allEmps.get(7));
        p2.getEmployees().add(allEmps.get(1));
        projectRepo.save(p2);

        Project p3 = new Project();
        p3.setName("Microservices Migration"); p3.setDescription("Migrate monolithic backend to microservices with Kubernetes.");
        p3.setStatus("active"); p3.setPriority("medium");
        p3.setBudget("$280K"); p3.setStartDate("2026-03-01"); p3.setEndDate("2026-11-30");
        {RequiredSkill r=new RequiredSkill();r.setName("Java");r.setMinProficiency(80);r.setProject(p3);p3.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("Spring Boot");r.setMinProficiency(80);r.setProject(p3);p3.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("Docker");r.setMinProficiency(75);r.setProject(p3);p3.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("Kubernetes");r.setMinProficiency(70);r.setProject(p3);p3.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("Kafka");r.setMinProficiency(65);r.setProject(p3);p3.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("PostgreSQL");r.setMinProficiency(70);r.setProject(p3);p3.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("CI/CD");r.setMinProficiency(65);r.setProject(p3);p3.getRequiredSkills().add(r);}
        p3.getEmployees().add(allEmps.get(0));
        p3.getEmployees().add(allEmps.get(3));
        p3.getEmployees().add(allEmps.get(4));
        p3.getEmployees().add(allEmps.get(9));
        projectRepo.save(p3);

        Project p4 = new Project();
        p4.setName("Data Analytics Dashboard"); p4.setDescription("Comprehensive analytics dashboard for real-time BI.");
        p4.setStatus("planning"); p4.setPriority("medium");
        p4.setBudget("$180K"); p4.setStartDate("2026-07-01"); p4.setEndDate("2027-03-31");
        {RequiredSkill r=new RequiredSkill();r.setName("Python");r.setMinProficiency(70);r.setProject(p4);p4.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("SQL");r.setMinProficiency(80);r.setProject(p4);p4.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("Data Analysis");r.setMinProficiency(75);r.setProject(p4);p4.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("Tableau");r.setMinProficiency(70);r.setProject(p4);p4.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("React");r.setMinProficiency(65);r.setProject(p4);p4.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("Power BI");r.setMinProficiency(65);r.setProject(p4);p4.getRequiredSkills().add(r);}
        p4.getEmployees().add(allEmps.get(2));
        p4.getEmployees().add(allEmps.get(7));
        p4.getEmployees().add(allEmps.get(8));
        projectRepo.save(p4);

        Project p5 = new Project();
        p5.setName("Cloud Infrastructure Optimization"); p5.setDescription("Optimize cloud infrastructure for cost reduction.");
        p5.setStatus("active"); p5.setPriority("low");
        p5.setBudget("$150K"); p5.setStartDate("2026-02-01"); p5.setEndDate("2026-08-31");
        {RequiredSkill r=new RequiredSkill();r.setName("AWS");r.setMinProficiency(85);r.setProject(p5);p5.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("Terraform");r.setMinProficiency(80);r.setProject(p5);p5.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("Docker");r.setMinProficiency(75);r.setProject(p5);p5.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("Kubernetes");r.setMinProficiency(75);r.setProject(p5);p5.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("Linux");r.setMinProficiency(80);r.setProject(p5);p5.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("Ansible");r.setMinProficiency(70);r.setProject(p5);p5.getRequiredSkills().add(r);}
        p5.getEmployees().add(allEmps.get(4));
        projectRepo.save(p5);

        Project p6 = new Project();
        p6.setName("Digital Marketing Revamp"); p6.setDescription("Overhaul digital marketing strategy with SEO and analytics.");
        p6.setStatus("planning"); p6.setPriority("medium");
        p6.setBudget("$120K"); p6.setStartDate("2026-08-01"); p6.setEndDate("2027-01-31");
        {RequiredSkill r=new RequiredSkill();r.setName("SEO");r.setMinProficiency(80);r.setProject(p6);p6.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("Google Analytics");r.setMinProficiency(75);r.setProject(p6);p6.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("Content Strategy");r.setMinProficiency(70);r.setProject(p6);p6.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("Social Media");r.setMinProficiency(70);r.setProject(p6);p6.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("Data Analysis");r.setMinProficiency(60);r.setProject(p6);p6.getRequiredSkills().add(r);}
        {RequiredSkill r=new RequiredSkill();r.setName("Email Marketing");r.setMinProficiency(65);r.setProject(p6);p6.getRequiredSkills().add(r);}
        p6.getEmployees().add(allEmps.get(5));
        projectRepo.save(p6);

        System.out.println("=== SkillForge Data Initialized: " + employeeRepo.count() + " employees, " + projectRepo.count() + " projects ===");
    }
}
