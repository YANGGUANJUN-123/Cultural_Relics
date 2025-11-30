package com.FZGS.Relic.controller.backstage;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.FZGS.Relic.pojo.Type;
import com.FZGS.Relic.service.TypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
/**
 * @author FZGS
 * @create 2023-05-05-16:04
 */
@Controller
@RequestMapping("/backstage/type")
public class TypeController {
    @Autowired
    private TypeService typeService;
    /**
     * 跳转到所有分类页面
     */

    @RequestMapping("/all")
    public ModelAndView all(@RequestParam(defaultValue = "1") int page,
                            @RequestParam(defaultValue = "10")int size){
        Page<Type> typePage = typeService.findPage(page, size);
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.addObject("typePage",typePage);
        modelAndView.setViewName("/backstage/type_all");
        return modelAndView;
    }
/**
 * 添加分类
 */
    @RequestMapping("/add")
    public String add(Type type){
        typeService.add(type);
        return "redirect:/backstage/type/all";
    }
/**
 * 修改分类
 */
    @RequestMapping("/edit")
    public ModelAndView edit(Integer teid){
        Type type = typeService.findById(teid);
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.addObject("type",type);
        modelAndView.setViewName("/backstage/type_edit");
        return modelAndView;
    }
/**
 * 修改分类
 */
    @RequestMapping("/update")
    public String update(Type type){
        typeService.update(type);
        return "redirect:/backstage/type/all";
    }
/**
 * 删除分类
 */
    @RequestMapping("/delete")
    public String delete(Integer teid){
        typeService.delete(teid);
        return "redirect:/backstage/type/all";
    }
}
