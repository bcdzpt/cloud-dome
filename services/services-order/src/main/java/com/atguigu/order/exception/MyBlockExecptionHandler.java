package com.atguigu.order.exception;

import com.alibaba.csp.sentinel.adapter.spring.webmvc_v6x.callback.BlockExceptionHandler;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import com.atguigu.common.R;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.PrintWriter;

//sentinel专门定义的处理springmvc，javaweb接口的异常
//放入容器即可生效
@Component
public class MyBlockExecptionHandler implements BlockExceptionHandler {
    //springmvc提供的json工具
    private ObjectMapper objectMapper = new ObjectMapper();
    @Override
    public void handle(HttpServletRequest httpServletRequest,
                       HttpServletResponse httpServletResponse,
                       String resourceName, BlockException e) throws Exception {
        //解决中文乱码
        httpServletResponse.setContentType("application/json;charset=utf-8");
        //只需要给外界一个json数据
        PrintWriter writer = httpServletResponse.getWriter();
        R error = R.error(500, resourceName + "被sentinel限制了，原因：" + e.getClass());
        //转为json
        String s = objectMapper.writeValueAsString(error);
        writer.write(s);

        writer.flush();
        writer.close();

    }
}
