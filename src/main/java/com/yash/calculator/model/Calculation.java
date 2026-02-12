package  com.yash.calculator.model;

// import jakarta.annotation.Generated;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import  jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;


@Entity
@Data
public class Calculation{
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private  Long id;

    private  String expression;
    private  String result;
    private LocalDateTime createdAt = LocalDateTime.now();
}
