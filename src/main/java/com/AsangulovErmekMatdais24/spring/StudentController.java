package com.AsangulovErmekMatdais24.spring;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/students")
public class StudentController {
    private final StudentRepository repository;

    public StudentController(StudentRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public String getAllStudents(Model model){
        model.addAttribute("students",repository.findAll());
        return "students";
    }
    // 🔍 Get student by ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentsById(@PathVariable Long id){
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ➕ Create student (save to DB)
    @PostMapping
    public String createStudent(@ModelAttribute Student student) {
        repository.save(student);
        return "redirect:/students";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model){
        Student student = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid student ID"));
        model.addAttribute("student", student);
        return "edit-student";
    }
    // ✏️ Update student
    @PostMapping("/update/{id}")
    public String updateStudent(@PathVariable Long id,
                                @ModelAttribute Student updatedStudent){

        Student student = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid student ID"));

        student.setName(updatedStudent.getName());
        student.setAge(updatedStudent.getAge());
        student.setGpa(updatedStudent.getGpa());

        repository.save(student);

        return "redirect:/students";
    }

    // ❌ Delete student
    @PostMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id){
        repository.deleteById(id);
        return "redirect:/students";
    }

    // 📝 Show form
    @GetMapping("/new")
    public String showCreateForm(Model model){
        model.addAttribute("student", new Student());
        return "create-student";
    }
}
