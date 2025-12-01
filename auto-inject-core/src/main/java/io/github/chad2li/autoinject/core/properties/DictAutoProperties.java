package io.github.chad2li.autoinject.core.properties;

import io.github.chad2li.autoinject.core.cst.InjectCst;
import io.github.chad2li.autoinject.core.util.StrUtil;
import lombok.Getter;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * 配置
 *
 * @author chad
 * @copyright 2023 chad
 * @since created at 2023/8/25 20:39
 */
@Getter
@ConfigurationProperties(prefix = "dict-auto")
public class DictAutoProperties {
    /**
     * 默认的 parentId 值，通常为根级id或code
     */
    private String defaultParentId;

    public void setDefaultParentId(String defaultParentId) {
        if (StrUtil.isEmpty(defaultParentId)) {
            return;
        }
        this.defaultParentId = defaultParentId;
    }

    public DictAutoProperties() {
        this.defaultParentId = InjectCst.DEFAULT_PARENT_ID;
    }
}
