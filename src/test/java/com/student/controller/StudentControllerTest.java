package com.student.controller;

import java.util.Collection;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import com.student.core.College;
import com.student.core.Student;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class StudentControllerTest {

    private String URL = "http://localhost:8081/college/student";
    private HttpHeaders headers;

    @BeforeEach
    void setUp() {
        headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
    }

    @Test
void testAdd() {
    Student student = new Student(0L, "Susan", "Doubtfire", "French", 75.00);
    student.setCollege(new College("【entity-Boston College¦canonical_name=Boston College】", "140 Commonwealth Avenue", "Chestnut Hill", "Massachusetts"));

    ResponseEntity<String> responseEntity = new RestTemplate()
            .postForEntity(URL, new HttpEntity<Student>(student, headers), String.class);

    String locationUrl = responseEntity.getHeaders().get("location").get(0);
    System.out.println("Location: " + locationUrl);

    ResponseEntity<Student> response = new RestTemplate()
            .getForEntity("http://localhost:8081" + locationUrl, Student.class);

    System.out.println(response.getBody());
    assertThat(response.getStatusCode(), equalTo(HttpStatus.OK));
}

@Test
void testAddNegative() {
    // firstName = null -> o StudentServiceImpl não chama o DAO -> 400
    Student student = new Student(0L, null, "Doubtfire", "French", 75.00);
    student.setCollege(new College("【entity-Boston College¦canonical_name=Boston College】", "140 Commonwealth Avenue", "Chestnut Hill", "Massachusetts"));

    Assertions.assertThrows(HttpClientErrorException.class, () -> {
        new RestTemplate().postForEntity(URL, new HttpEntity<Student>(student, headers), String.class);
    });
}

    @Test
    void testGetAll() {
        ResponseEntity<Collection<Student>> responseEntity =
                new RestTemplate().exchange(URL, HttpMethod.GET, null,
                        new ParameterizedTypeReference<Collection<Student>>() {
                        });

        assertThat(responseEntity.getStatusCode(), equalTo(HttpStatus.OK));
        responseEntity.getBody().forEach(p -> {
            System.out.println(p);
        });
    }

    @Test
    void testGetOnePathParam() {
        ResponseEntity<Student> responseEntity =
                new RestTemplate().exchange(URL + "/{id}", HttpMethod.GET, null, Student.class, 3);

        assertThat(responseEntity.getStatusCode(), equalTo(HttpStatus.OK));
        System.out.println(responseEntity.getBody());
    }
    @Test
void testGetOneRequestParam() {
    // 1. Pedir XML
    HttpHeaders headers = new HttpHeaders();
    headers.add("accept", MediaType.APPLICATION_XML_VALUE);

    ResponseEntity<String> responseEntity = new RestTemplate()
            .exchange(URL + "/single?id={id}", HttpMethod.GET,
                    new HttpEntity<String>(headers), String.class, 1);
    System.out.println("XML: " + responseEntity.getBody());

    // 2. Pedir JSON
    headers = new HttpHeaders();
    headers.add("accept", MediaType.APPLICATION_JSON_VALUE);

    responseEntity = new RestTemplate()
            .exchange(URL + "/single?id={id}", HttpMethod.GET,
                    new HttpEntity<String>(headers), String.class, 1);
    System.out.println("JSON: " + responseEntity.getBody());

    // 3. Pedir os dois, XML primeiro
    headers = new HttpHeaders();
    headers.add("accept", "application/xml, application/json");

    responseEntity = new RestTemplate()
            .exchange(URL + "/single?id={id}", HttpMethod.GET,
                    new HttpEntity<String>(headers), String.class, 1);
    System.out.println("XML+JSON: " + responseEntity.getBody());
}
}