package com.in28minutes.microservices.beans;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;

@Data
@AllArgsConstructor
public class Limits {
    private int minimum;
    private int maximum;

}
