package demo;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;

// BPP 依賴另一個 Bean：Helper 會在啟動早期就被建立
public class BppWithDependency implements BeanPostProcessor {
    public BppWithDependency(Helper helper) { System.out.println("  [BPP] 建構子拿到 helper"); }
    @Override
    public Object postProcessAfterInitialization(Object bean, String name) throws BeansException { return bean; }
}
