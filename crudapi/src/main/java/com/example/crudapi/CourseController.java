package com.example.crudapi;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/course")
public class CourseController {
    private final CourseRepository repo;
    public CourseController(CourseRepository repo){
        this.repo = repo;
    }

    @GetMapping
    public List<Course> getAll(){
        return repo.findAll();
    }

    @PostMapping
    public String addition(@RequestBody Course course){
        repo.save(course);
        return "Item added successfully";
    }

    @PutMapping("/{id}")
    public String updateItem(@PathVariable int id, @RequestBody Course updatedCourse) {
        return repo.findById(id)
                .map(course -> {
                    course.setName(updatedCourse.getName());
                    repo.save(course);
                    return "Subject updated successfully";
                })
                .orElse("Subject not updated");
    }

    @DeleteMapping("/{id}")
    public String deleteItem(@PathVariable int id){
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return "Subject deleted successfully!";
        } else {
            return "Subject not found!";
        }
    }
}
