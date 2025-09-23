package cohort_65.java.studentservice.dao;

import cohort_65.java.studentservice.model.Student;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

public interface StudentRepository extends MongoRepository<Student, Integer> {
    Stream<Student> findByFirstNameIgnoreCase(String name);
    List<Student> findAllStudentsByFirstName(Set <String> names);
    @Query("{ 'scores.?0': { $gte: ?1 } }")
    List<Student> findByExamScoreGreaterThanEqual(String exam, Integer minScore);

}