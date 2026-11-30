package demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

// 場景 4：自訂 BPP 與三種初始化方式的實際順序
@Configuration
@Profile("initorder")
public class InitOrderConfig {
    @Bean
    public static LogBpp logBpp() { return new LogBpp(); }
    @Bean(initMethod = "customInit")
    public InitOrderBean initOrderBean() { return new InitOrderBean(); }
}
