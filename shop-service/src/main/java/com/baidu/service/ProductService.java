package com.baidu.service;



import com.baidu.config.PageResult;
import com.baidu.pojo.Product;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author xiaoye
 * @since 2025-04-15
 */
public interface ProductService extends IService<Product> {
    public PageResult<Product> getProductByPage(String pname , Integer currentPage , Integer pageSize);
}
