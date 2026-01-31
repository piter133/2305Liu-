package org.example.yyh.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.yyh.common.Result;
import org.example.yyh.domain.Member;
import org.example.yyh.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@Tag(name ="会员管理", description ="会员接口")
@RestController//相当于@Controller+@ResponseBody
public class MemberController {

    @Autowired
    private MemberService memberService;

    /*
    获取会员分页列表
     */
//    @GetMapping("/getMemberPage")
//    @Operation(summary = "分页获取会员信息列表",description = "description分页获取会员信息列表")
//    public Result<Page<Member>>getMemberPage(
//            @Parameter(description = "当前页码", required = true)Integer pageNo,
//            @Parameter(description = "每页记录数",required = true)Integer pageSize){
////        Page<Member> page = memberService.page(new Page<>(pageNo, pageSize));
//        Page<Member> page = memberService.getPage(pageNo, pageSize, "长沙望城区");
//        return Result.ok( page,"会员分页列表获取成功");
//    }
    @GetMapping("/getMemberPage")
@Operation(summary = "分页获取会员信息列表", description = "分页获取会员信息列表")
public Result<Page<Member>> getMemberPage(
        @Parameter(description = "当前页码", required = true) Integer pageNo,
        @Parameter(description = "每页记录数", required = true) Integer pageSize) {
    // 临时去除地区限制进行测试
    Page<Member> page = memberService.getPage(pageNo, pageSize, null);
    return Result.ok(page, "会员分页列表获取成功");
}


    /*
    添加会员
     */
    @PostMapping("/addMember")
    @Operation(summary = "添加会员记录",description = "description添加会员记录")
    public Result<String> addMember(@Parameter(description ="会员对象",required = true) @RequestBody Member member) {
        boolean result = memberService.save(member);
        if (!result) {
            return Result.error("添加会员失败");
        }
        return Result.ok("添加会员成功");
    }

    /*
    根据id查询会员
     */
    @GetMapping("/getMemberById")
    @Operation(summary = "根据id查询会员记录",description = "description根据id查询会员记录")
    public Result<Member> getMemberById(@Parameter(description ="会员id",required = true) Long id) {
        Member member = memberService.getById(id);
        return Result.ok(member,"根据会员ID查询成功");
    }

    /*
    修改会员（提供id）
     */
    @PutMapping("/updateMember")
    @Operation(summary = "修改会员记录",description = "description修改会员记录")
    public Result<String> updateMember(@Parameter(description ="会员对象",required = true) @RequestBody Member member) {
        boolean result = memberService.saveOrUpdate(member);
        if (!result){
            return Result.error("修改会员失败");
        }
        return Result.ok("修改会员成功");
    }

    /*
    删除会员
     */
    @DeleteMapping("/deleteMember")
    @Operation(summary = "删除会员记录",description = "description删除会员记录")
    public Result<String> deleteMember(@Parameter(description ="会员id",required = true) Long id) {
        boolean result = memberService.removeById(id);
        if (!result){
            return Result.error("删除会员失败");
        }
        return Result.ok("删除会员成功");
    }

}
