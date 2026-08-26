package io.github.chad2li.autoinject.autoconfigure;

import io.github.chad2li.autoinject.core.aop.AutoInjectAspect;
import io.github.chad2li.autoinject.core.strategy.AutoInjectStrategy;
import io.github.chad2li.autoinject.dict.properties.DictAutoProperties;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

import java.util.Set;

/**
 * 自动配置 Dict 注入
 *
 * @author chad
 * @since 1 create by chad at 2022/5/19 12:34
 */
@ConditionalOnClass(name = "io.github.chad2li.autoinject.dict.properties.DictAutoProperties")
@EnableConfigurationProperties(DictAutoProperties.class)
public class StartDictInjectConfiguration {
}
