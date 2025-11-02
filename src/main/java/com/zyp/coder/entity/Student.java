package com.zyp.coder.entity;

import lombok.Data;
import org.springframework.stereotype.Component;

import java.util.Map;

@Data
@Component
public class Student {
    private String name;
    private Integer age;
    private String sex;
    private Map<String, Integer> scores;

    public Student() {
    }
}
