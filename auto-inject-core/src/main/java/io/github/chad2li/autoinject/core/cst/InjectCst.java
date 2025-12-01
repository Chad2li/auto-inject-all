package io.github.chad2li.autoinject.core.cst;

import io.github.chad2li.autoinject.core.annotation.Inject;

/**
 * 静态值
 *
 * @author chad
 * @date 2022/5/18 21:17
 * @since 1 create by chad
 */
public class InjectCst {
    /**
     * spring bean 注入名称前缀
     */
    public static final String SPRING_BEAN_NAME_PREFIX = "springBean";
    /**
     * 字典默认的 parentId
     */
    public static final String DEFAULT_PARENT_ID = "0";
//
//    /**
//     * 字典ID属性后缀
//     */
//    public static final String FIELD_DICT_ID_SUFFIX = "Id";
//    /**
//     * 字典项属性后缀
//     */
//    public static final String FIELD_DICT_ITEM_SUFFIX = "Item";
    /**
     * 属性名：fromField
     */
    public static final String FROM_FIELD_NAME = "fromField";
    /**
     * 属性名：targetSpel
     */
    public static final String TARGET_SPEL_NAME = "targetSpel";
    /**
     * 属性名：override
     */
    public static final String OVERRIDE_NAME = "override";
    /**
     * 属性名：setNull
     */
    public static final String SET_NULL_NAME = "setNull";
    /**
     * 解析时root
     */
    public static final String SPEL_VALUE_ROOT = "value";

}
