package org.example.yyh.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.commons.lang3.StringUtils;
import org.example.yyh.common.Result;
import org.example.yyh.domain.User;
import org.example.yyh.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/sys/user")
public class UserController {

    @Autowired
    private UserService userService;

    //管理员登录
    @PostMapping("/adminLogin")
    public Result<User> adminLogin(@RequestBody User pramUser){
        //1.根据条件查询用户
        User user = userService.adminLogin(pramUser.getUsername(), pramUser.getPassword());
        //返回结果
        if(user == null){
            return Result.error("请检查用户名或密码！");
        }
        return Result.ok(user,"欢迎使用健康颐养平台后台管理系统");
    }
    @GetMapping("/getUserPage")
    public Result<Page<User>> getUserPage(
           @RequestParam("page") Integer pageNo,
           @RequestParam("limit") Integer pageSize,
           @RequestParam(value = "mobile",defaultValue = "")String mobile){
//        //1.创建Page对象
//        Page<User> page = new Page<>(pageNum, pageSize);
//       //2.创建一个查询条件
//        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
//        if(StringUtils.isNotBlank(mobile)){//如果手机号  不为空
//           queryWrapper.like("mobile",mobile);
//        }
//        //3.分页查询
//        userService.page(page,queryWrapper);
        //添加默认地址的分页方法
        Page userPage = userService.getUserPage(pageNo,pageSize,mobile);
        return Result.ok(userPage,"获取用户列表分页数据成功");
    }
}
