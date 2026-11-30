package demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

// 場景 2：回傳 BFPP 的 @Bean 方法「不是」static
@Configuration
@Profile("nonstatic")
public class NonStaticConfig {
    @Bean
    public LogBfpp logBfpp() { return new LogBfpp(); }
    @Bean
    public Greeter greeter() { Greeter g = new Greeter(); g.setMessage("原本的定義"); return g; }
}
