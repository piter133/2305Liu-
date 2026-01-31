package org.example.yyh.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.yyh.common.Result;
import org.example.yyh.domain.Member;
import org.example.yyh.domain.Product;
import org.example.yyh.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "商品管理", description ="商品接口")
@RestController
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/getProductPage")
    @Operation(summary = "获取商品列表",description = "description获取商品列表")
    public Result<Page<Product>> getProductPage(
            @Parameter(description = "当前页码", required = true)Integer pageNo,
            @Parameter(description = "每页记录数",required = true)Integer pageSize){
        Page<Product> page = productService.page(new Page<>(pageNo, pageSize));
        return Result.ok( page,"商品分页列表获取成功");
    }

    @PostMapping("/addProduct")
    @Operation(summary = "添加商品记录",description = "description添加商品记录")
    public Result<String> addProduct(@Parameter(description ="商品对象",required = true) @RequestBody Product product){
        boolean result = productService.save(product);
        if(!result){
            return Result.error("商品添加失败");
        }
            return Result.ok("商品添加成功");
    }

    @GetMapping("/getProductById")
    @Operation(summary = "根据id查询商品记录",description = "description根据id查询商品记录")
    public Result<Product> getProductById(@Parameter(description ="商品id",required = true) Long id){
        Product product = productService.getById(id);
        return Result.ok(product,"商品查询成功");
    }

    @PutMapping("/updateProduct")
    @Operation(summary = "修改商品记录",description = "description修改商品记录")
    public Result<String> updateProduct(@Parameter(description ="商品对象",required = true) @RequestBody Product product){
        boolean result = productService.updateById(product);
        if(!result){
            return Result.error("商品修改失败");
        }
        return Result.ok("商品修改成功");
    }

    @GetMapping("/deleteProduct")
    @Operation(summary = "删除商品记录",description = "description删除商品记录")
    public Result<String> deleteProduct(@Parameter(description ="商品id",required = true) Long id){
        boolean result = productService.removeById(id);
        if(!result){
            return Result.error("商品删除失败");
        }
        return Result.ok("商品删除成功");
    }



}
