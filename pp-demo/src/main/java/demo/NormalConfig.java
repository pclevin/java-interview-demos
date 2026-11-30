package demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

// 場景 1：正常寫法。回傳 BFPP 的 @Bean 方法是 static
@Configuration
@Profile("normal")
public class NormalConfig {
    @Bean
    public static LogBfpp logBfpp() { return new LogBfpp(); }
    @Bean
    public static LogBpp logBpp() { return new LogBpp(); }
    @Bean
    public Greeter greeter() { Greeter g = new Greeter(); g.setMessage("原本的定義"); return g; }
}
