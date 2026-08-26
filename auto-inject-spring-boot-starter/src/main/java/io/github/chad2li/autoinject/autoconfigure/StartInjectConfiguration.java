package io.github.chad2li.autoinject.autoconfigure;

import io.github.chad2li.autoinject.core.aop.AutoInjectAspect;
import io.github.chad2li.autoinject.core.strategy.AutoInjectStrategy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

import java.util.Set;

/**
 * 自动配置 Dict 注入
 *
 * @author chad
 * @since 1 create by chad at 2022/5/19 12:34
 */
@EnableAspectJAutoProxy
public class StartInjectConfiguration {
    @Bean(AutoInjectAspect.SPRING_BEAN_NAME)
    public AutoInjectAspect dictAopHandler(Set<AutoInjectStrategy<?, ?, ?, ?>> strategyHandlerSet) {
        return new AutoInjectAspect(strategyHandlerSet);
    }
}
