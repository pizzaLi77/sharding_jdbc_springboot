package com.spi.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.spi.bean.BusinessOrder;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface BusinessOrderMapper extends BaseMapper<BusinessOrder> {
}
