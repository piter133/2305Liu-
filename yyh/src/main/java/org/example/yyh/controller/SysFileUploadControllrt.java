package org.example.yyh.controller;


import org.example.yyh.common.Result;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@RestController
@RequestMapping("/sys/file")
public class SysFileUploadControllrt {

    //文件上传
    @PostMapping("/uploadFile")
    public Result<String> upload(@RequestParam ("file") MultipartFile uploadFile,String moduleName) {
        //1.生成上传文件的路径
        //上传文件名称:当前时间的毫秒数+上传文件原始名称
        String fileName = System.currentTimeMillis()+"_"+uploadFile.getOriginalFilename();
        //上传文件的目录
        //获取当前项目的目录
        String projectPath = System.getProperty("user.dir");
        String path = projectPath+"\\upload\\"+moduleName;
        //判断文件目录是否存在
        File uploadDir = new File( path);
        if(!uploadDir.exists()){
            //创建文件目录
            uploadDir.mkdirs();
        }
        //5.上传文件的路径+名称
        String finaPath = path+"\\"+fileName;
        //6.最终要上传的文件的位置
        File finalFile = new File(finaPath);

        //上传文件的路径
        String imagePath = moduleName+"/"+fileName;

        //7.上传文件
        try {
            uploadFile.transferTo(finalFile);
            //8.返回上传文件的访问路径给前端
            String imgPath = moduleName+ "/"+fileName;
            return Result.ok(imagePath,"文件上传成功");
        }catch(IOException e){
            //throw new RuntimeException(e);
            return Result.error("服务端内部异常，文件上传失败");
        }
    }

}
