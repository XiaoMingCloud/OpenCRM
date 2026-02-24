package com.liujiaming.core.feign.hrm.service;

import com.liujiaming.core.common.Result;
import com.liujiaming.core.feign.hrm.entity.HrmEmployee;
import com.liujiaming.core.feign.hrm.fallback.HrmServiceFallback;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Set;

@FeignClient(name = "hrm", contextId = "hrm", fallbackFactory = HrmServiceFallback.class)
public interface HrmService {

    /**
     * 通过员工ids查询
     *
     * @param employeeIds
     * @return
     */
    @PostMapping("/hrm/queryEmployeeListByIds")
    Result<Set<HrmEmployee>> queryEmployeeListByIds(@RequestBody List<Integer> employeeIds);

    @PostMapping("/hrmJob/employeeChangeRecords")
    public void employeeChangeRecords();

    /**
     * 查询登陆用户是否在人资员工中
     *
     * @return
     */
    @PostMapping("/hrmEmployee/queryIsInHrm")
    public Result<Boolean> queryIsInHrm();


}
