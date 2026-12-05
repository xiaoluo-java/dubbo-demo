package com.dubbo.provider.service;

import com.dubbo.api.service.ProviderService;
import com.dubbo.model.entity.Student;
import org.apache.dubbo.config.annotation.DubboService;

@DubboService(weight = 4,version = "1.0.0")
public class DubboProviderServicceImpl implements ProviderService {
    @Override
    public String sayHello() {
        return "我是dubbo的提供者-4";
    }

    @Override
    public Student getStudentInfo() {

        Student student = new Student("张三", 18);

        try {
            Thread.sleep(3000); // 模拟耗时操作，延迟3秒
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        return student;
    }
}
