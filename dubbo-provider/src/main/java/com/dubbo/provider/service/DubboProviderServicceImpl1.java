package com.dubbo.provider.service;

import com.dubbo.api.service.ProviderService;
import com.dubbo.model.entity.Student;
import org.apache.dubbo.config.annotation.DubboService;


/**
 * 如果 @DubboReference 和 @DubboService 都配置了 timeout，优先以消费者 @DubboReference 配置为准。
 * @author xiaoluo
 * @date 2026/12/05 11:12:97
 */
@DubboService(weight = 4,version = "2.0.0",timeout = 5000)
public class DubboProviderServicceImpl1 implements ProviderService {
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
