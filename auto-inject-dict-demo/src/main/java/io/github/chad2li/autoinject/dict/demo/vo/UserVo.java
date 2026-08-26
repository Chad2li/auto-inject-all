package io.github.chad2li.autoinject.dict.demo.vo;

import io.github.chad2li.autoinject.dict.annotation.InjectDict;
import io.github.chad2li.autoinject.dict.demo.dto.DictItemDemo;
import lombok.Data;

import java.io.Serializable;

/**
 * @author chad
 * @date 2022/5/13 22:50
 * @since 1 create by chad
 */
@Data
public class UserVo implements Serializable {
    private int id;

    private Long genderId;
    /**
     * 自动解析被注入的属性名，genderId去掉后缀Id，加上后缀Item
     */
    @InjectDict(type = "GENDER")
    private DictItemDemo genderItem;
    @InjectDict(type = "LEVEL")
    private DictItemDemo levelItem;
    private String name;
    /**
     * 没有 DictId 后缀
     */
    private Long age;
    @InjectDict(type = "AGE", fromField = "age")
    private DictItemDemo ageItem;
    /**
     * 一个字符字段
     */
    private Long a;
    @InjectDict(type = "A", fromField = "a")
    private DictItemDemo abDict;

    private AddressVo address;

    private static final long serialVersionUID = 1L;
}
