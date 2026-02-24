package com.liujiaming.hrm.constant;

import lombok.Getter;

/**
 * @author liujiaming
 */

@Getter
public enum ClockType {

    /**
     * 打卡类型
     */
    GO_TO(1, "上班"),
    GET_OFF(2, "下班");

    private int value;
    private String name;

    ClockType(int value, String name) {
        this.value = value;
        this.name = name;
    }

    public static String valueOfName(Integer value) {
        for (ClockType clockType : values()) {
            if (clockType.value == value) {
                return clockType.name;
            }
        }
        return null;
    }
}
