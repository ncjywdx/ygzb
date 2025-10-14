package com.baidu.service.impl;

//import com.baidu.myshop.dao.ProductMapper;
//import com.baidu.myshop.pojo.Product;
//import com.baidu.myshop.service.ProductService;
//import com.baidu.myshop.utils.PageResult;
import com.baidu.config.PageResult;
import com.baidu.dao.ProductMapper;
import com.baidu.pojo.Product;
import com.baidu.service.ProductService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author xiaoye
 * @since 2025-04-15
 */
@Service
public class ProductServiceImpl extends ServiceImpl<ProductMapper, Product> implements ProductService {
    @Autowired
    private ProductMapper productMapper;
    //根据pname和当前页，页面容量进行模糊分页查询和普通分页查询
    public PageResult<Product> getProductByPage(String pname , Integer currentPage , Integer pageSize){
        //创建PageResult对象,封装分页的条件
        Page<Product> page = new Page<>();
        page.setCurrent(currentPage);
        page.setSize(pageSize);


        //创建querywapper对象
        QueryWrapper<Product> queryWrapper = new QueryWrapper<>();

        if(pname!=null){//模糊分页
            queryWrapper.like("pname",pname);


        }

        //执行分页查询
        List<Product> list = productMapper.selectList(page,queryWrapper);

        //查询总记录数
        Long count = productMapper.selectCount(queryWrapper);
        int total = count.intValue();

        //创建PageResult对象，封装分页结果
        PageResult<Product> pageResult = new PageResult<>();
        pageResult.setCode(0);
        pageResult.setMsg("分页查询成功");
        pageResult.setCount(total);
        pageResult.setData(list);


        return pageResult;



    }

}
