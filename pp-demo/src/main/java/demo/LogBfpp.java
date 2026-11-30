package demo;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;

// BFPP：此時還沒有一般 Bean 被實例化，只能改「Bean 定義」
public class LogBfpp implements BeanFactoryPostProcessor {
    @Override
    public void postProcessBeanFactory(ConfigurableListableBeanFactory bf) throws BeansException {
        System.out.println("[BFPP] 開始：Greeter 已被實例化了嗎？ " + (bf.containsSingleton("greeter") ? "是" : "否"));
        BeanDefinition def = bf.getBeanDefinition("greeter");
        System.out.println("[BFPP] 改 Bean 定義前：message 屬性 = " + def.getPropertyValues().get("message"));
        def.getPropertyValues().add("message", "被 BFPP 改過的定義");
        System.out.println("[BFPP] 改 Bean 定義後：message 屬性 = " + def.getPropertyValues().get("message"));
    }
}
