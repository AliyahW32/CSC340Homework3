package com.csc340.crud_jpa_demo.student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AnimalController {

  @Autowired
  private AnimalService studentService;

  /**
   * Endpoint to get all students
   *
   * @return List of all students
   */
  @GetMapping("/students")
  public Object getAllStudents() {
    return studentService.getAllStudents();
  }

  /**
   * Endpoint to get a student by ID
   *
   * @param id The ID of the student to retrieve
   * @return The student with the specified ID
   */
  @GetMapping("/students/{id}")
  public Animal getStudentById(@PathVariable long id) {
    return studentService.getStudentById(id);
  }

  /**
   * Endpoint to get students by name
   *
   * @param name The name of the student to search for
   * @return List of students with the specified name
   */
  @GetMapping("/students/name")
  public Object getStudentsByName(@RequestParam String key) {
    if (key != null) {
      return studentService.getStudentsByName(key);
    } else {
      return studentService.getAllStudents();
    }

  }

  /**
   * Endpoint to get students by major
   *
   * @param major The major to search for
   * @return List of students with the specified major
   */
  @GetMapping("/students/major/{major}")
  public Object getStudentsByMajor(@PathVariable String major) {
    return studentService.getStudentsByMajor(major);
  }

  /**
   * Endpoint to get honors students with GPA above a specified threshold
   *
   * @param gpa The GPA threshold for honors students
   * @return List of honors students with GPA above the specified threshold
   */
  @GetMapping("/students/honors")
  public Object getHonorsStudents(@RequestParam(name = "gpa", defaultValue = "3.0") double gpa) {
    return new ResponseEntity<>(studentService.getHonorsStudents(gpa), HttpStatus.OK);

  }

  /**
   * Endpoint to add a new student
   *
   * @param student The student to add
   * @return List of all students
   */
  @PostMapping("/students")
  public Object addStudent(@RequestBody Animal student) {
    return studentService.addStudent(student);
  }

  /**
   * Endpoint to update a student
   *
   * @param id      The ID of the student to update
   * @param student The updated student information
   * @return The updated student
   */
  @PutMapping("/students/{id}")
  public Animal updateStudent(@PathVariable Long id, @RequestBody Animal student) {
    studentService.updateStudent(id, student);
    return studentService.getStudentById(id);
  }

  /**
   * Endpoint to delete a student
   *
   * @param id The ID of the student to delete
   * @return List of all students
   */
  @DeleteMapping("/students/{id}")
  public Object deleteStudent(@PathVariable Long id) {
    studentService.deleteStudent(id);
    return studentService.getAllStudents();
  }

  /**
   * Endpoint to write a student to a JSON file
   *
   * @param student The student to write
   * @return An empty string indicating success
   */
  @PostMapping("/students/writeFile")
  public Object writeJson(@RequestBody Animal student) {
    return studentService.writeJson(student);
  }

  /**
   * Endpoint to read a JSON file and return its contents
   *
   * @return The contents of the JSON file
   */
  @GetMapping("/students/readFile")
  public Object readJson() {
    return studentService.readJson();

  }

}
