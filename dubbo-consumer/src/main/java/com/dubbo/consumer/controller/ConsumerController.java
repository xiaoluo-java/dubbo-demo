package com.dubbo.consumer.controller;

import com.dubbo.api.service.ProviderService;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ConsumerController {

    /*
    * round-robin： 轮询，默认策略，按服务提供者列表顺序依次调用服务提供者。
    * random： 随机，随机选择一个服务提供者调用。
    * least active： 最少活跃调用数，选择当前活跃调用数最少的服务提供者调用。
    * */
    @DubboReference(loadbalance = "random",version = "1.0.0",timeout = 5000,mock = "com.dubbo.provider.service.DubboProviderMock")
    ProviderService providerService;

    @GetMapping("/consumer")
    public String consumer() {
        return providerService.sayHello();
    }


    @GetMapping("/getStudentInfo")
    public String getStudentInfo() {
        return providerService.getStudentInfo().toString();
    }


}
