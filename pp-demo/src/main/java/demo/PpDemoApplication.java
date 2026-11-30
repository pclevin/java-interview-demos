package demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// 三個場景用 profile 切換：normal（預設）、nonstatic、bppdep
@SpringBootApplication
public class PpDemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(PpDemoApplication.class, args);
    }
}
