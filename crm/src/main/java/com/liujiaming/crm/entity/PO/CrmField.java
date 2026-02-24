package com.liujiaming.crm.entity.PO;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.liujiaming.core.common.Const;
import com.liujiaming.core.common.FieldEnum;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 自定义字段表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-19
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@NoArgsConstructor
@TableName("xiaomingcloud_crm_field")
/** CrmField对象 **/
public class CrmField implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     **/
    @TableId(value = "field_id", type = IdType.AUTO)
    private Integer fieldId;

    /**
     * 自定义字段英文标识
     **/
    private String fieldName;

    /**
     * 字段名称
     **/
    private String name;

    /**
     * 字段类型 1 单行文本 2 多行文本 3 单选 4日期 5 数字 6 小数 7 手机  8 文件 9 多选 10 人员 11 附件 12 部门 13 日期时间 14 邮箱 15客户 16 商机 17 联系人 18 地图 19 产品类型 20 合同 21 回款计划
     **/
    private Integer type;

    /**
     * 标签 1 线索 2 客户 3 联系人 4 产品 5 商机 6 合同 7回款8.回款计划 18 发票
     **/
    private Integer label;

    /**
     * 字段说明  特别用途 - 明细表格：添加字段说明 | 单选/多选： 标识开启逻辑表单
     **/
    @TableField(fill = FieldFill.UPDATE)
    private String remark;

    /**
     * 输入提示
     **/
    private String inputTips;

    /**
     * 最大长度
     **/
    private Integer maxLength;

    /**
     * 默认值
     **/
    private Object defaultValue;

    /**
     * 是否唯一 1 是 0 否
     **/
    private Integer isUnique;

    /**
     * 是否必填 1 是 0 否
     **/
    private Integer isNull;

    /**
     * 排序 从小到大
     **/
    private Integer sorting;

    /**
     * 如果类型是选项，此处不能为空，多个选项以，隔开
     **/
    private String options;

    /**
     * 是否可以删除修改 0 改删 1 改 2 删 3 无 4 不可修改必填
     **/
    private Integer operating;

    /**
     * 是否隐藏  0不隐藏 1隐藏
     **/
    private Integer isHidden;

    /**
     * 最后修改时间
     **/
    @TableField(fill = FieldFill.UPDATE)
    private Date updateTime;

    /**
     * 字段来源  0.自定义 1.原始固定 2原始字段但值存在扩展表中
     **/
    private Integer fieldType;

    /**
     * 只有线索需要，转换客户的自定义字段ID
     **/
    private Integer relevant;


    /**
     * 样式百分比  1 100%  2 75%  3 50%  4 25%
     **/
    private Integer stylePercent;

    /**
     * 精度，允许的最大小数位/地图精度/明细表格、逻辑表单展示方式
     **/
    @TableField(fill = FieldFill.UPDATE)
    private Integer precisions;

    /**
     * 表单定位 坐标格式： 1,1
     **/
    private String formPosition;

    /**
     * 限制的最大数值
     **/
    @TableField(fill = FieldFill.UPDATE)
    private String maxNumRestrict;

    /**
     * 限制的最小数值
     **/
    @TableField(fill = FieldFill.UPDATE)
    private String minNumRestrict;

    /**
     * 表单辅助id，前端生成
     **/
    private Integer formAssistId;

    @TableField(exist = false)
    /** 类型 **/
    private String formType;

    @TableField(exist = false)
    /** 设置列表 **/
    private List<String> setting;
    /**
     * 坐标
     */
    @TableField(exist = false)
    /** x轴 **/
    @JsonIgnore
    private Integer xAxis;
    @TableField(exist = false)
    /** y轴 **/
    @JsonIgnore
    private Integer yAxis;
    @TableField(exist = false)
    /** 逻辑表单数据 **/
    private Map<String, Object> optionsData;
    @TableField(exist = false)
    /** 扩展字段 **/
    private List<CrmFieldExtend> fieldExtendList;

    public CrmField(String fieldName, String name, FieldEnum fieldEnum) {
        this.fieldName = fieldName;
        this.name = name;
        this.type = fieldEnum.getType();
    }

    public void setFormPosition(String formPosition) {
        this.formPosition = formPosition;
        if (StrUtil.isNotEmpty(formPosition)) {
            if (formPosition.contains(Const.SEPARATOR)) {
                String[] axisArr = formPosition.split(Const.SEPARATOR);
                if (axisArr.length == 2) {
                    if (axisArr[0].matches("[0-9]+") && axisArr[1].matches("[0-9]+")) {
                        this.xAxis = Integer.valueOf(axisArr[0]);
                        this.yAxis = Integer.valueOf(axisArr[1]);
                        return;
                    }
                }
            }
        }
        this.xAxis = -1;
        this.yAxis = -1;
    }
}
