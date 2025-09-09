package com.nithin.sellmycar.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor // generates a constructor with all fields
@NoArgsConstructor // generates a default empty constructor
@Data
public class Jobpost {
    private int postId;
    private String postProfile;
    private String postDesc;
    private int reqExperience;
    private List<String> postTechStack;
}
