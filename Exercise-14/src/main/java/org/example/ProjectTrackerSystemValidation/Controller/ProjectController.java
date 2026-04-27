package org.example.ProjectTrackerSystemValidation.Controller;
import jakarta.validation.Valid;
import org.example.ProjectTrackerSystemValidation.Api.ApiResponse;
import org.example.ProjectTrackerSystemValidation.Model.ProjectModel;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/projects")
public class ProjectController {

    ArrayList<ProjectModel> projectsArray = new ArrayList<>();

    @PostMapping("/create")
    public ResponseEntity<?> createProject(@RequestBody @Valid ProjectModel project, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.badRequest().body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        projectsArray.add(project);
        return ResponseEntity.ok(new ApiResponse("Project added successfully"));
    }

    @GetMapping("/get")
    public ResponseEntity<?> getAllProjects() {
        return ResponseEntity.ok(projectsArray);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProject(@PathVariable int id, @RequestBody @Valid ProjectModel projectModel, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.badRequest().body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        for (int i = 0; i < projectsArray.size(); i++) {
            if (projectsArray.get(i).getId() == id) {
                projectsArray.set(i, projectModel);
                return ResponseEntity.status(200).body(new ApiResponse("Project updated successfully"));
            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("Project not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProject(@PathVariable @Valid int id) {
        for (ProjectModel p : projectsArray) {
            if (p.getId() == id) {
                projectsArray.remove(p);
                return ResponseEntity.status(200).body(new ApiResponse("Project deleted successfully"));
            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("Project not found"));
    }

    @PutMapping("/change-status/{id}")
    public ResponseEntity<?> changeStatus(@PathVariable @Valid int id) {
        for (ProjectModel p : projectsArray) {
            if (p.getId() == id) {
                if (p.getStatus().equalsIgnoreCase("Not Started")) p.setStatus("in Progress");
                else p.setStatus("Completed");

                return ResponseEntity.status(200).body(new ApiResponse("Status updated to: " + p.getStatus()));
            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("Project not found"));
    }

    @GetMapping("/search/{title}")
    public ResponseEntity<?> searchByTitle(@PathVariable @Valid String title) {
        for (ProjectModel p : projectsArray) {
            if (p.getTitle().equalsIgnoreCase(title)) {
                return ResponseEntity.status(200).body(p);
            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("Project with title '" + title + "' not found"));
    }
    @GetMapping("/company/{companyName}")
    public ResponseEntity<?> getByCompany(@PathVariable @Valid String companyName) {
        ArrayList<ProjectModel> companyProjects = new ArrayList<>();

        for (ProjectModel p : projectsArray) {
            if (p.getCompanyName().equalsIgnoreCase(companyName)) {
                companyProjects.add(p);
            }
        }
        if (companyProjects.isEmpty()) {
            return ResponseEntity.status(404).body(new ApiResponse("No projects found for company: " + companyName));
        }
        return ResponseEntity.status(200).body(companyProjects);
    }
}