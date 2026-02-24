package com.liujiaming.hrm.entity.BO;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class WriteAppraisalBO {

    /**
     * 员工考核id
     **/
    private Integer employeeAppraisalId;

    /**
     * 考核项
     **/
    private List<SegListBean> segList;
    /**
     * 是否为草稿 0否 1是
     **/
    private Integer isDraft;

    @Getter
    @Setter
    public static class SegListBean {

        /**
         * 模板考核项id(新添加的是0)
         **/
        private Integer tempSegId;
        /**
         * 考核项名称
         **/
        private String segName;
        /**
         * 考核项值
         **/
        private String value;
        /**
         * 是否固定 0 否 1 是
         **/
        private Integer isFixed;
        /**
         * 权重
         **/
        private BigDecimal weight;
        /**
         * 考核子项
         **/
        private List<ItemsBean> items;
    }

    @Getter
    @Setter
    public static class ItemsBean {
        /**
         * 模板考核子项项id(新添加的是0)
         **/
        private Integer tempItemId;
        /**
         * 考核项名称
         **/
        private String itemName;
        /**
         * 考核项值
         **/
        private String value;
    }
}
