package com.FZGS.Relic.controller.backstage;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.FZGS.Relic.pojo.Type;
import com.FZGS.Relic.service.TypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/backstage/type")
public class TypeController {
    @Autowired
    private TypeService typeService;

    @RequestMapping("/all")
    public ModelAndView all(@RequestParam(defaultValue = "1") int page,
                            @RequestParam(defaultValue = "10")int size){
        Page<Type> typePage = typeService.findPage(page, size);
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.addObject("typePage",typePage);
        modelAndView.setViewName("/backstage/type_all");
        return modelAndView;
    }

    @RequestMapping("/add")
    public String add(Type type){
        typeService.add(type);
        return "redirect:/backstage/type/all";
    }

    @RequestMapping("/edit")
    public ModelAndView edit(Integer teid){
        Type type = typeService.findById(teid);
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.addObject("type",type);
        modelAndView.setViewName("/backstage/type_edit");
        return modelAndView;
    }

    @RequestMapping("/update")
    public String update(Type type){
        typeService.update(type);
        return "redirect:/backstage/type/all";
    }

    @RequestMapping("/delete")
    public String delete(Integer teid){
        typeService.delete(teid);
        return "redirect:/backstage/type/all";
    }
}
