package cohort_65.java.studentservice.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.HashMap;
import java.util.Map;

@Document(collection="students")
public class Student {
    @Getter
    @Id
    private Integer id;
    @Getter
    @Setter
    private String firstName;
    @Getter
    @Setter
    private String lastName;
    @Setter
    Map<String, Integer> scores = new HashMap<>();

    public Student(Integer id, String firstName, String lastName) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
    }
    public boolean addScore(String subject, Integer score) {
        return scores.put(subject, score) == null;
    }

}
