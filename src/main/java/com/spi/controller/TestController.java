package com.spi.controller;

import com.spi.bean.BusinessOrder;
import com.spi.service.impl.BusinessOrderServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping
public class TestController {

    @Autowired
    private BusinessOrderServiceImpl businessOrderService;

    @RequestMapping("/test01")
    public void test01(){
        System.out.println("即将执行service。。。");
        businessOrderService.createOrder();
    }
    @RequestMapping("/query")
    public List<BusinessOrder> query(@RequestParam("userid") String userid){
        return businessOrderService.queryByUserid(userid);
    }
}
