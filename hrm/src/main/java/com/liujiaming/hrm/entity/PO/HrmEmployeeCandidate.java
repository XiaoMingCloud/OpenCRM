package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 员工候选人关联表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_employee_candidate")
/** HrmEmployeeCandidate对象 **/
public class HrmEmployeeCandidate implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * id
     **/
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 员工id
     **/
    private Integer employeeId;

    /**
     * 候选人id
     **/
    private Integer candidateId;


}
