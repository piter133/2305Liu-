package org.example.yyh.config;


//import org.example.yiyangsys.common.Constants;
import org.example.yyh.common.Constants;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;
import org.springframework.web.util.UrlPathHelper;

import java.nio.charset.StandardCharsets;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {



    /**
     * 处理中文资源无法映射到本地的问题
     * @param configurer
     */
    @Override
    public void configurePathMatch(PathMatchConfigurer configurer) {
        UrlPathHelper urlPathHelper=new UrlPathHelper();
        urlPathHelper.setUrlDecode(false);
        urlPathHelper.setDefaultEncoding(StandardCharsets.UTF_8.name());
        configurer.setUrlPathHelper(urlPathHelper);
    }

    /**
     * 本地资源映射
     * @param registry
     */
        @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

            registry.addResourceHandler("/advertisement/**")
                    .addResourceLocations(Constants.ADVERTSEMENT_IMAGES_PATH);
//            // 添加 Knife4j 的静态资源映射
//      registry.addResourceHandler("/doc.html")
//         .addResourceLocations("classpath:/META-INF/resources/");
//      registry.addResourceHandler("/webjars/**").
//              addResourceLocations("classpath:/META-INF/resources/webjars/");
//
//
//           //url: http://localhost:8888//img/serviceImages/175576214085903.jpg
//            registry.addResourceHandler("/img/serviceImages/**")
//                    .addResourceLocations(Constants.SERVICE_IMAGES_PATH);



            registry.addResourceHandler("/service/**")
                    .addResourceLocations(Constants.SERVICE_IMAGES_PATH);
//http://localhost:8080/volunteer/1758082684465_%E5%B1%8F%E5%B9%95%E6%88%AA%E5%9B%BE%202025-06-12%20103006.png
            registry.addResourceHandler("/volunteer/**")
                    .addResourceLocations(Constants.VOLUNTEER_IMAGES_PATH);
    }

    /**
     *配置解决跨域问题
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                // 设置允许跨域请求的域名
                .allowedOriginPatterns("*")
                // 放行全部请求类型
                .allowedMethods("*")
                // .allowedMethods("GET", "POST", "DELETE", "PUT")
                // 是否发送Cookie
                .allowCredentials(true)
                //暴露哪些头部信息
                .exposedHeaders("*");
    }
}
