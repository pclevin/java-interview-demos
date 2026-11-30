package demo;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;

// BPP：每個 Bean 實例化後，初始化方法前、後各被呼叫一次
public class LogBpp implements BeanPostProcessor {
    @Override
    public Object postProcessBeforeInitialization(Object bean, String name) throws BeansException {
        if (bean instanceof Greeter) System.out.println("[BPP 前] " + name + "：初始化方法之前，message=" + ((Greeter) bean).getMessage());
        if (bean instanceof InitOrderBean) System.out.println("[BPP 前] " + name + "：postProcessBeforeInitialization");
        return bean;
    }
    @Override
    public Object postProcessAfterInitialization(Object bean, String name) throws BeansException {
        if (bean instanceof Greeter) System.out.println("[BPP 後] " + name + "：初始化方法之後（這裡可以回傳代理）");
        if (bean instanceof InitOrderBean) System.out.println("[BPP 後] " + name + "：postProcessAfterInitialization");
        return bean;
    }
}
