package com.dubbo.provider.service;

import com.dubbo.api.service.ProviderService;
import com.dubbo.model.entity.Student;

public class DubboProviderMock implements ProviderService {
    @Override
    public String sayHello() {
        // 返回熔断降级的默认数据
        return "Service is currently unavailable. Please try again later.";
    }

    @Override
    public Student getStudentInfo() {
        // 返回熔断降级的默认数据
        Student fallbackStudent = new Student();
        fallbackStudent.setName("Fallback Student");
        fallbackStudent.setAge(0);
        return fallbackStudent;
    }
}
