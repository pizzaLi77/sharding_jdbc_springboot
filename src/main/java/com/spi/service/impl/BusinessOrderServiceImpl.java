package com.spi.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.spi.bean.BusinessOrder;
import com.spi.mapper.BusinessOrderMapper;
import com.spi.service.BusinessOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class BusinessOrderServiceImpl implements BusinessOrderService {

    @Autowired
    private BusinessOrderMapper businessOrderMapper;

    public void createOrder() {
        BusinessOrder order = new BusinessOrder();

        // id 可以让 ShardingSphere 的 snowflake 生成
        // 如果你业务里已经有雪花算法，也可以自己生成 id
        order.setUserId(1001L);
        order.setOrderNo("ORD202605240001");
        order.setAmount(new BigDecimal("99.99"));
        order.setStatus(1);
        order.setCreateTime(LocalDateTime.now());
        order.setUpdateTime(LocalDateTime.now());

        businessOrderMapper.insert(order);
    }

    @Override
    public List<BusinessOrder> queryByUserid(String userid) {
        LambdaQueryWrapper<BusinessOrder> queryWrapper = new LambdaQueryWrapper<>();
        //注：一定要与实体类字段类型保持一致，否则sharding-jdbc路由不到 会报错
        queryWrapper.eq(BusinessOrder::getUserId, Long.valueOf(userid));
        return businessOrderMapper.selectList(queryWrapper);
    }
}
