package demo;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.InitializingBean;

// 三種初始化方式都放：@PostConstruct、InitializingBean.afterPropertiesSet、@Bean(initMethod)
public class InitOrderBean implements InitializingBean {
    public InitOrderBean() { System.out.println("  [InitOrderBean] 建構子：實例化"); }
    @PostConstruct
    public void postConstruct() { System.out.println("  [InitOrderBean] @PostConstruct"); }
    @Override
    public void afterPropertiesSet() { System.out.println("  [InitOrderBean] afterPropertiesSet（InitializingBean）"); }
    public void customInit() { System.out.println("  [InitOrderBean] init-method（@Bean(initMethod)）"); }
}
