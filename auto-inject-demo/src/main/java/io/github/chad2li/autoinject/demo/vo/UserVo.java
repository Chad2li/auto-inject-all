package io.github.chad2li.autoinject.demo.vo;

import io.github.chad2li.autoinject.core.annotation.Inject;
import io.github.chad2li.autoinject.demo.consts.DemoConst;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @author chad
 * @date 2022/5/13 22:50
 * @since 1 create by chad
 */
@Data
public class UserVo implements Serializable {
    private int id;
    /**
     * 活动id
     */
    private Long promotionId;
    /**
     * 使用spel提取指定内容
     */
    @Inject(strategy = DemoConst.PROMOTION_NAME, fromField = "promotionId", targetSpel = "value" +
            ".name")
    private String promotionName;
    /**
     * 整个对象
     */
    @Inject(strategy = DemoConst.PROMOTION_NAME, fromField = "promotionId")
    private PromotionVo promotionItem;
    private List<Long> promotionIdList;
    @Inject(strategy = DemoConst.PROMOTION_NAME, fromField = "promotionIdList", targetSpel = "value.name")
    private List<String> promotionNameList;
    private String name;

    private static final long serialVersionUID = 1L;
}
