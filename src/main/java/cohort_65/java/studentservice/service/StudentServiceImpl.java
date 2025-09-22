package cohort_65.java.studentservice.service;

import cohort_65.java.studentservice.dao.StudentRepository;
import cohort_65.java.studentservice.dto.NewStudentDto;
import cohort_65.java.studentservice.dto.ScoreDto;
import cohort_65.java.studentservice.dto.StudentDto;
import cohort_65.java.studentservice.dto.UpdateStudentDto;
import cohort_65.java.studentservice.dto.exception.StudentNotFoundException;
import cohort_65.java.studentservice.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    StudentRepository studentRepository;

    @Override
    public boolean addStudent(NewStudentDto newStudent) {
        if (studentRepository.findById(newStudent.getId()).isPresent()) {
            return false;
        }
        Student student = new Student(newStudent.getId(), newStudent.getFirstName(), newStudent.getLastName());
        studentRepository.save(student);
        return true;
    }

    @Override
    public StudentDto findStudent(int id) {
        Student student = studentRepository.findById(id).orElseThrow(StudentNotFoundException::new);
        return new StudentDto(student.getId(), student.getFirstName(), student.getLastName());
    }

    //TODO: Implement removeStudent method
    @Override
    public StudentDto removeStudent(int id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(StudentNotFoundException::new);

        studentRepository.deleteById(student.getId());

        return new StudentDto(student.getId(), student.getFirstName(), student.getLastName());
    }

    @Override
    public StudentDto updateStudent(UpdateStudentDto updateStudent, int id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(StudentNotFoundException::new);

        student.setFirstName(updateStudent.getFirstName());
        student.setLastName(updateStudent.getLastName());

        studentRepository.save(student);

        return new StudentDto(student.getId(), student.getFirstName(), student.getLastName());
    }

    @Override
    public Boolean addScore(int id, ScoreDto scoreDto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(StudentNotFoundException::new);

        if (scoreDto.getExam() == null || scoreDto.getScore() == null) {
            return false;
        }

        student.getScores().put(scoreDto.getExam(), scoreDto.getScore());
        studentRepository.save(student);
        return true;
    }

    @Override
    public List<StudentDto> findStudentsByName(String name) {
        return studentRepository.findAll().stream()
                .filter(student ->
                        student.getFirstName().equalsIgnoreCase(name) ||
                                student.getLastName().equalsIgnoreCase(name)
                )
                .map(student -> new StudentDto(
                        student.getId(),
                        student.getFirstName(),
                        student.getLastName()
                ))
                .toList();
    }


    public Integer getStudentsNamesQuantity(Set<String> names) {
        return (int) studentRepository.findAll().stream()
                .filter(student -> names.contains(student.getFirstName()))
                .count();
    }

    @Override
    public List<StudentDto> getStudentsByExamMinScore(String exam, Integer minScore) {
        return studentRepository.findAll().stream()
                .filter(student -> {
                    Integer score = student.getScores().get(exam);
                    return score != null && score >= minScore;
                })
                .map(student -> new StudentDto(
                        student.getId(),
                        student.getFirstName(),
                        student.getLastName()
                ))
                .toList();
    }
}
