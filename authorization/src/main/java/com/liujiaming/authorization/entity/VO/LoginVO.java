package com.liujiaming.authorization.entity.VO;

import lombok.Data;
import lombok.ToString;
import lombok.experimental.Accessors;

/**
 * @author liujiaming
 * 登录成功的vo
 */

/**
 * 登录成功返回对象
 **/
@Accessors(chain = true)
@Data
@ToString
public class LoginVO {
    private String adminToken;
}
