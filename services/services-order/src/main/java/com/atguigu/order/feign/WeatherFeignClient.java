package com.atguigu.order.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

//调用第三方服务，例如支付宝，阿里下的天气服务等等，没有固定的服务名
//但是需要指定精确的url地址，一般在官网寻找
//例如这个http://aliv18.data.moji.com/whapi/json/alicityweather/condition
//url里面放的是域名
//@FeignClient(value = "weather-client",url = "http://aliv18.data.moji.com")
//public interface WeatherFeignClient {
//    @PostMapping("/whapi/json/alicityweather/condition")
//    String weather(@RequestHeader("Authorization") String auth,
//                 @RequestParam("token") String token,
//                 @RequestParam("cityId") String cityId);
//}
//上面的要钱，这个免费测试
@FeignClient(name = "weather-client", url = "https://ali-weather.showapi.com")
public interface WeatherFeignClient {
    @GetMapping("/phone-post-code-weeather")
    String getWeatherByPostCode(
            @RequestHeader("Authorization") String authorization,
            @RequestParam(value = "post_code") String postCode);
}
