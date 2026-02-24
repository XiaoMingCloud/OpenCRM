package com.liujiaming.hrm.constant;

public enum QuitTypeEnum {
    /**
     * 离职类型
     */
    INITIATIVE(1, "主动离职"), PASSIVE(2, "被动离职");

    private String name;
    private int value;

    QuitTypeEnum(int value, String name) {
        this.value = value;
        this.name = name;
    }

    public static String parseName(int type) {
        for (QuitTypeEnum value : QuitTypeEnum.values()) {
            if (value.value == type) {
                return value.name;
            }
        }
        return "";
    }

    public String getName() {
        return name;
    }

    public int getValue() {
        return value;
    }

}

