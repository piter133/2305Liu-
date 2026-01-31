package org.example.yyh.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.yyh.domain.Product;
import org.example.yyh.service.ProductService;
import org.example.yyh.mapper.ProductMapper;
import org.springframework.stereotype.Service;

/**
* @author 龙炜波
* @description 针对表【t_product】的数据库操作Service实现
* @createDate 2025-08-22 13:35:20
*/
@Service
public class ProductServiceImpl extends ServiceImpl<ProductMapper, Product>
    implements ProductService{

}




