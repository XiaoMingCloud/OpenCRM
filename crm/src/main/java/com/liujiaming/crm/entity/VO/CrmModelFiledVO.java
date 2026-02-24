package com.liujiaming.crm.entity.VO;

import cn.hutool.core.util.StrUtil;
import com.liujiaming.core.common.FieldEnum;
import com.liujiaming.crm.entity.PO.CrmFieldExtend;
import lombok.Data;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @author liujiaming
 * crm的新增，保存需要查询的字段对象
 */
@Data
@ToString
@Accessors(chain = true)
/** crm需要的自定义字段对象 **/
public class CrmModelFiledVO implements Serializable {

    /**
     * 主键ID
     **/
    private Integer fieldId;
    /**
     * 自定义字段英文标识
     **/
    private String fieldName;
    /**
     * 字段类型
     **/
    private String formType;
    /**
     * 字段名称
     **/
    private String name;
    /**
     * 字段类型 1 单行文本 2 多行文本 3 单选 4日期 5 数字 6 小数 7 手机  8 文件 9 多选 10 人员 11 附件 12 部门 13 日期时间 14 邮箱 15客户 16 商机 17 联系人 18 地图 19 产品类型 20 合同 21 回款计划
     **/
    private Integer type;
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
     * 如果类型是选项，此处不能为空，多个选项以，隔开
     **/
    private String options;
    /**
     * 字段类型
     **/
    private Integer fieldType;
    /**
     * 设置列表
     **/
    private List<Object> setting = new ArrayList<>();
    /**
     * 权限 1不可编辑不可查看 2可查看不可编辑 3可编辑可查看
     **/
    private Integer authLevel;
    /**
     * value
     **/
    private Object value;
    /**
     * 系统字段
     **/
    private Integer sysInformation;
    /**
     * 开启自动编号 0 否 1 是
     **/
    private Integer autoGeneNumber;
    /**
     * 排序 从小到大
     **/
    private Integer sorting;
    /**
     * 样式百分比  1 100%  2 75%  3 50%  4 25%
     **/
    private Integer stylePercent;
    /**
     * 限制的最大数值
     **/
    private String maxNumRestrict;
    /**
     * 限制的最小数值
     **/
    private String minNumRestrict;
    /**
     * 精度，允许的最大小数位/地图精度/明细表格、逻辑表单展示方式
     **/
    private Integer precisions;
    /**
     * 表单定位 坐标格式： 1,1
     **/
    private String formPosition;
    /**
     * 表单辅助id，前端生成
     **/
    private Integer formAssistId;
    /**
     * 坐标
     */
    /**
     * x轴
     **/
    private Integer xAxis;
    /**
     * y轴
     **/
    private Integer yAxis;
    /**
     * 逻辑表单数据
     **/
    private Map<String, Object> optionsData;
    /**
     * 扩展字段
     **/
    private List<CrmFieldExtend> fieldExtendList;
    /**
     * 字段说明  特别用途 - 明细表格：添加字段说明 | 单选/多选： 标识开启逻辑表单
     **/
    private String remark;

    public CrmModelFiledVO() {

    }

    public CrmModelFiledVO(String fieldName, String name) {
        this.fieldName = fieldName;
        this.name = name;
    }

    public CrmModelFiledVO(String fieldName, FieldEnum fieldEnum) {
        this.fieldName = StrUtil.toCamelCase(fieldName);
        this.type = fieldEnum.getType();
        this.formType = fieldEnum.getFormType();
    }

    public CrmModelFiledVO(String fieldName, FieldEnum fieldEnum, Integer fieldType) {
        this.fieldName = StrUtil.toCamelCase(fieldName);
        this.type = fieldEnum.getType();
        this.formType = fieldEnum.getFormType();
        this.fieldType = fieldType;
    }

    public CrmModelFiledVO(String fieldName, FieldEnum fieldEnum, String name, Integer fieldType) {
        this.fieldName = StrUtil.toCamelCase(fieldName);
        this.type = fieldEnum.getType();
        this.formType = fieldEnum.getFormType();
        this.name = name;
        this.fieldType = fieldType;
    }

    public CrmModelFiledVO setFieldName(String fieldName) {
        this.fieldName = StrUtil.toCamelCase(fieldName);
        return this;
    }

}
