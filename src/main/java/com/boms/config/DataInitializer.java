package com.boms.config;

import com.boms.entity.User;
import com.boms.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class DataInitializer implements CommandLineRunner {
    
    private final UserService userService;
    
    public DataInitializer(UserService userService) {
        this.userService = userService;
    }
    
    @Override
    public void run(String... args) throws Exception {
        // Create default admin user
        if (userService.findByUsername("admin").isEmpty()) {
            User admin = new User("admin", "admin123", "admin@boms.com", "System Administrator", User.Role.ADMIN);
            userService.createUser(admin);
            System.out.println("Default admin user created: admin/admin123");
        }
        
        // Create sample sales user
        if (userService.findByUsername("sales1").isEmpty()) {
            User sales = new User("sales1", "sales123", "sales1@boms.com", "Sales Executive", User.Role.SALES_TEAM);
            userService.createUser(sales);
            System.out.println("Sample sales user created: sales1/sales123");
        }
        
        // Create sample executive user
        if (userService.findByUsername("executive1").isEmpty()) {
            User executive = new User("executive1", "exec123", "executive1@boms.com", "Project Director", User.Role.EXECUTIVE_TEAM);
            userService.createUser(executive);
            System.out.println("Sample executive user created: executive1/exec123");
        }
        
        // Create 10 dummy team members
        String[] teamMembers = {
            "john_dev:John Smith:Developer",
            "sarah_design:Sarah Johnson:UI Designer", 
            "mike_qa:Mike Wilson:QA Engineer",
            "lisa_pm:Lisa Brown:Project Manager",
            "david_backend:David Davis:Backend Developer",
            "emma_frontend:Emma Miller:Frontend Developer",
            "alex_devops:Alex Garcia:DevOps Engineer",
            "maria_analyst:Maria Rodriguez:Business Analyst",
            "tom_architect:Tom Anderson:Solution Architect",
            "jane_tester:Jane Taylor:Test Engineer"
        };
        
        for (String member : teamMembers) {
            String[] parts = member.split(":");
            String username = parts[0];
            String fullName = parts[1];
            String role = parts[2];
            
            if (userService.findByUsername(username).isEmpty()) {
                User teamMember = new User(username, "team123", username + "@boms.com", fullName + " (" + role + ")", User.Role.EXECUTIVE_TEAM);
                userService.createUser(teamMember);
                System.out.println("Team member created: " + username + "/team123");
            }
        }
        

    }
}