package com.atguigu.order.interceptor;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;


//feign官网显示在运行时回去组件中寻找这些功能的实现，只需要放入组件即可


@Component
public class XTokenRequestInterceptor implements RequestInterceptor {
    /**
     *
     * @param requestTemplate 请求模版，请求的详细信息
     *                        想要编辑请求信息，只需要用类似.header的方法，编辑即可
     */
    @Override
    public void apply(RequestTemplate requestTemplate) {
        System.out.println("拦截器开始工作");
        requestTemplate.header("X-token", UUID.randomUUID().toString());
    }
}
