package com.spi.service;

import com.spi.bean.BusinessOrder;

import java.util.List;

public interface BusinessOrderService {

    void createOrder();

    List<BusinessOrder> queryByUserid(String userid);
}
