package DTO;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Builder;
import lombok.Data;

@Data
@JsonPropertyOrder({
        "id",
        "firstName",
        "lastName",
        "email",
        "gender",
        "age",
        "salary",
        "department",
        "salaryLevel",
        "employeeCount"
})
public class AggregationResponse {
    private int id;
    private String firstName;
    private String lastName;
    private String email;
    private String gender;
    private Integer age;
    private int salary;
    private DepartmentResponse department;
    private String salaryLevel;
    private Long employeeCount;
}
