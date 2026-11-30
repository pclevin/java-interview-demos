package demo;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;

// 一般 Bean：message 的值由 Bean 定義決定
public class Greeter {
    private String message;
    public void setMessage(String message) { this.message = message; }
    public String getMessage() { return message; }

    public Greeter() { System.out.println("  [Greeter] 建構子：實例化"); }
    @PostConstruct
    public void init() { System.out.println("  [Greeter] @PostConstruct：初始化，message=" + message); }
}
