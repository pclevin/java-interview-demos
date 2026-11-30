package demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

// 場景 3：BPP 依賴另一個 Bean（Helper）
@Configuration
@Profile("bppdep")
public class BppDepConfig {
    @Bean
    public Helper helper() { return new Helper(); }
    @Bean
    public static BppWithDependency bppWithDependency(Helper helper) { return new BppWithDependency(helper); }
    @Bean
    public Greeter greeter() { Greeter g = new Greeter(); g.setMessage("原本的定義"); return g; }
}
