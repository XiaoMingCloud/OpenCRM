package com.liujiaming.admin.entity.PO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 授权坐席
 * </p>
 *
 * @author liujiaming
 * @since 2024-06-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_admin_user_his_table")
/** AdminUserHisTable对象 **/
public class AdminUserHisTable implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "his_table_id", type = IdType.AUTO)
    private Integer hisTableId;

    private Long userId;

    /**
     * 0 没有 1 有
     **/
    private Integer hisTable;


    /**
     * 1.坐席授权 2.设置默认名片 3.关联员工
     **/
    private Integer type;


}
