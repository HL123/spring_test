package cn.bjut;

import cn.bjut.ai.javaconfig.JavaConfig;
import cn.bjut.ai.javaconfig.UseFunService;
import cn.bjut.edu.config.DIconfig;
import cn.bjut.edu.di.UseFunctionService;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class SpringContextTest {

    @Test
    void diConfigShouldInjectFunctionService() {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(DIconfig.class)) {
            UseFunctionService service = context.getBean(UseFunctionService.class);
            assertNotNull(service);
            assertEquals("Hello di !", service.sayHello("di"));
            assertNotNull(context.getBean("aaaa", UseFunctionService.class));
        }
    }

    @Test
    void javaConfigShouldWireFunService() {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(JavaConfig.class)) {
            UseFunService service = context.getBean(UseFunService.class);
            assertNotNull(service);
            assertEquals("Hello java config !", service.sayHello("java config"));
        }
    }
}
