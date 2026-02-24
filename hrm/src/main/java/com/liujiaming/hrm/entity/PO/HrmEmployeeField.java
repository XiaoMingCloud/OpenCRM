package com.liujiaming.hrm.entity.PO;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.liujiaming.core.common.Const;
import lombok.Data;
import lombok.EqualsAndHashCode;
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
 * @since 2024-05-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_employee_field")
/** HrmEmployeeField对象 **/
public class HrmEmployeeField implements Serializable {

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
     * 字段类型 1 单行文本 2 多行文本 3 单选 4日期 5 数字 6 小数 7 手机  8 文件 9 多选   10 日期时间 11 邮箱 12 籍贯地区
     **/
    private Integer type;

    /**
     * 关联表类型 0 不需要关联 1 hrm员工 2 hrm部门 3 hrm职位 4 系统用户 5 系统部门 6 招聘渠道
     **/
    private Integer componentType;

    /**
     * 标签 1 个人信息 2 岗位信息 3 合同 4 工资社保
     **/
    private Integer label;

    /**
     * 标签分组 * 1 员工个人信息 2 通讯信息 3 教育经历 4 工作经历 5 证书/证件 6 培训经历 7 联系人 11 岗位信息 12 离职信息 21 合同信息 31 工资卡信息 32 社保信息
     **/
    private Integer labelGroup;

    /**
     * 字段说明
     **/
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
     * 如果类型是选项，此处不能为空，使用kv格式
     **/
    private String options;

    /**
     * 是否固定字段 0 否 1 是
     **/
    private Integer isFixed;

    /**
     * 000000 (1:标题,2:选项,3:必填,4:唯一,5:隐藏,6:删除)
     **/
    private Integer operating;

    /**
     * 是否隐藏  0不隐藏 1隐藏
     **/
    private Integer isHidden;

    /**
     * 是否可以修改值 0 否 1 是
     **/
    private Integer isUpdateValue;

    /**
     * 是否在列表头展示 0 否 1 是
     **/
    private Integer isHeadField;

    /**
     * 是否需要导入字段 0 否 1 是
     **/
    private Integer isImportField;

    /**
     * 是否员工可见 0 否 1 是
     **/
    private Integer isEmployeeVisible;

    /**
     * 是否员工可修改 0 否 1 是
     **/
    private Integer isEmployeeUpdate;

    /**
     * 最后修改时间
     **/
    @TableField(fill = FieldFill.UPDATE)
    private Date updateTime;

    @TableField(exist = false)
    private Object value;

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
    private List<?> setting;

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
    private List<HrmFieldExtend> fieldExtendList;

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
