package com.FZGS.Relic.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
/**
 * 页面跳转控制器
 */
@Controller
public class PageController {
    // 访问后台页面
    @RequestMapping("/backstage/{page}")
    public String showPageBackstage(@PathVariable String page){
        return "/backstage/"+page;
    }

    // 访问前台页面 废弃
//    @RequestMapping("/frontdesk/{page}")
//    public String showPageFrontdesk(@PathVariable String page){
//        return "/frontdesk/"+page;
//    }

    // 忽略访问项目logo
    @RequestMapping("favicon.ico")
    @ResponseBody
    void returnNoFavicon(){}
}
