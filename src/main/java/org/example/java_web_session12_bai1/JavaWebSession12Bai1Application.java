package org.example.java_web_session12_bai1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JavaWebSession12Bai1Application {

    public static void main(String[] args) {
        SpringApplication.run(JavaWebSession12Bai1Application.class, args);
        System.out.println("Hospital Web Service is ready on Embedded Tomcat!");
    }
}

//spring-boot-starter-web được gọi là một "Starter"?
// - spring-boot-starter-web là một gói dependency tổng hợp (dependency bundle).
// - Nó được gọi là “Starter” vì:
//+ gom sẵn nhiều thư viện cần thiết cho web vào 1 dependency duy nhất
//+ không cần tự cấu hình thủ công
//
//Nó giúp chúng ta không phải khai báo những thư viện nhỏ lẻ nào?
//Khi thêm spring-boot-starter-web, bạn KHÔNG cần tự thêm:
//- Spring MVC core
// + spring-web
// + spring-webmvc
//- Embedded Server
// + Tomcat (được nhúng sẵn)
// + JSON xử lý : Jackson (jackson-databind)
//Validation cơ bản
//Logback