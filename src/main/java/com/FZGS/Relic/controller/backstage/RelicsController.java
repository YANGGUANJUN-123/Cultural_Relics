package com.FZGS.Relic.controller.backstage;


import com.FZGS.Relic.bean.WangEditorResult;
import com.FZGS.Relic.pojo.Relics;
import com.FZGS.Relic.pojo.RepairRecord;
import com.FZGS.Relic.pojo.Type;
import com.FZGS.Relic.service.RelicsService;
import com.FZGS.Relic.service.RepairRecordService;
import com.FZGS.Relic.service.TypeService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.ui.Model;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;
/**
 * @Description:
 * @Author: FZGS
 * @Date: 2020/2/26 17:05
 * @Version: 1.0
 */
@Controller
@RequestMapping("/backstage/relics")
public class RelicsController {
    @Autowired
    private RelicsService relicsService;
    @Autowired
    private RepairRecordService repairRecordService;

    @Autowired
    private TypeService typeService;

    //    @RequestMapping("/all")
//    public ModelAndView all(@RequestParam(defaultValue = "1") int page, @RequestParam(defaultValue = "5") int size) {
//        Page<Relics> relicsPage = relicsService.findPage(page,size);
//        ModelAndView modelAndView = new ModelAndView();
//        modelAndView.addObject("relicsPage",relicsPage);
//        modelAndView.setViewName("/backstage/relics_all");
//        return modelAndView;
//    }
    @RequestMapping("/all")
    public ModelAndView all(@RequestParam(defaultValue = "1") int page, @RequestParam(defaultValue = "5") int size) {
        Page<Relics> relicsPage = relicsService.findPage(page, size);
        for (Relics relic : relicsPage.getRecords()) {
            System.out.println("Relics rid: " + relic.getRid() + ", no: " + relic.getNo());
        }
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.addObject("relicsPage", relicsPage);
        modelAndView.setViewName("/backstage/relics_all");
        return modelAndView;
    }
//    @GetMapping("/all")
//    public String getAll(Model model) {
//        // 调用现有分页方法，获取第1页，每页1000条（实际相当于获取全部数据）
//        Page<Relics> relicsPage = relicsService.findPage(1, 1000);
//
//        // 打印no属性值，用于调试是否为null
//        for (Relics relic : relicsPage.getRecords()) {
//            System.out.println("Relics rid: " + relic.getRid() + ", no: " + relic.getNo());
//        }
//
//        model.addAttribute("relicsPage", relicsPage);
//        return "backstage/relics_all";
//    }

    // 状态更新接口（保持不变）
    @GetMapping("/updateStatus")
    public String updateStatus(Integer rid) {
        relicsService.updateStatus(rid);
        return "redirect:/backstage/relics/all"; // 重定向到列表页，确保数据刷新
    }

    //    @GetMapping("/detail/{rid}")
//    public String relicDetail(@PathVariable("rid") Integer rid, Model model) {
//        Relics relics = relicsService.getById(rid);
//        model.addAttribute("relics", relics);
//        return "backstage/relic_detail";
//    }
    @GetMapping("/detail/{rid}")
    public String relicDetail(@PathVariable("rid") Integer rid, Model model) {
        Relics relics = relicsService.getById(rid);
        model.addAttribute("relics", relics);

        // 正确：返回 "文件夹名/文件名"（对应 templates/backstage/relics_detail.html）
        return "backstage/relics_detail";
    }
    @RequestMapping("/addPage")
    public ModelAndView addPage() {
        // 查询所有产品类别
        List<Type> typeList = typeService.findAll();
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.addObject("typeList", typeList);
        modelAndView.setViewName("/backstage/relics_add");
        return modelAndView;
    }

    @RequestMapping("/add")
    public String add(Relics relics) {
        relicsService.add(relics);
        return "redirect:/backstage/relics/all";
    }

    @RequestMapping("/upload")
    @ResponseBody
    public WangEditorResult upload(HttpServletRequest request, MultipartFile file) throws IOException {
        // 创建文件夹，存放上传文件
        // 1.设置上传文件夹的真实路径
        String realPath = ResourceUtils.getURL("classpath:").getPath() + "/static/upload";
        // 2.判断该文件夹是否存在，如果不存在，新建文件夹
        File dir = new File(realPath);
        if (!dir.exists()){
            dir.mkdirs();
        }
        // 拿到上传文件名

//测试2：去除随机 ID+name 是否能解决问题  NO  发现问题在  并没有进行保持上传过来的图片名即图片  只能使用原来的图片名
        String filename = file.getOriginalFilename();

//测试1：除去“-” 是否能解决问题    NO
//        filename = UUID.randomUUID().toString().replace("-","")+filename;
//        filename = UUID.randomUUID()+filename;


        // 创建空文件
        File newFile = new File(dir, filename);
        // 将上传的文件写到空文件中
        file.transferTo(newFile);

        // 构造返回结果
        WangEditorResult wangEditorResult = new WangEditorResult();
        wangEditorResult.setErrno(0);
        String[] data = {"/upload/img/product/small/"+filename};
        wangEditorResult.setData(data);
        return wangEditorResult;
    }

    @RequestMapping("/edit")
    public ModelAndView edit(Integer rid){
        // 查询被修改的产品
        Relics relics = relicsService.findOne(rid);
        // 查询所有产品类别
        List<Type> typeList = typeService.findAll();

        ModelAndView modelAndView = new ModelAndView();
        modelAndView.addObject("relics",relics);
        modelAndView.addObject("typeList",typeList);
        modelAndView.setViewName("/backstage/relics_edit");
        return modelAndView;
    }

    @RequestMapping("/update")
    public String update(Relics relics){
        relicsService.update(relics);
        return "redirect:/backstage/relics/all";
    }

    @RequestMapping("/updateStatus")
    public String updateStatus(Integer rid,@RequestHeader("Referer") String referer){
        relicsService.updateStatus(rid);
        return "redirect:"+referer;
    }
//
//    // ========== 1. 图片上传接口（复用你项目中已有的上传逻辑） ==========
//    @RequestMapping("/upload")
//    @ResponseBody
//    public WangEditorResult upload(HttpServletRequest request, MultipartFile file) throws IOException {
//        // 1. 确定上传目录（与 relics 上传目录保持一致，示例：static/upload/repair/）
//        String realPath = ResourceUtils.getURL("classpath:").getPath() + "/static/upload/repair/";
//        File dir = new File(realPath);
//        if (!dir.exists()) {
//            dir.mkdirs(); // 不存在则创建目录
//        }
//
//        // 2. 生成唯一文件名（避免重名）
//        String originalFilename = file.getOriginalFilename();
//        String fileName = UUID.randomUUID().toString() + originalFilename.substring(originalFilename.lastIndexOf("."));
//
//        // 3. 保存文件到服务器
//        File newFile = new File(dir, fileName);
//        file.transferTo(newFile);
//
//        // 4. 构造返回结果（前端可通过 "/upload/repair/文件名" 访问图片）
//        WangEditorResult result = new WangEditorResult();
//        result.setErrno(0);
//        String[] data = {"/upload/repair/" + fileName};
//        result.setData(data);
//        return result;
//    }

    // ========== 2. 新增修复记录页面（跳转到新增页面） ==========
//    @GetMapping("/addPage")
//    public ModelAndView addPage() {
//        ModelAndView mv = new ModelAndView();
//        mv.setViewName("backstage/repair/repair_add"); // 对应 templates/backstage/repair/repair_add.html
//        return mv;
//    }

    // ========== 3. 新增修复记录接口（接收表单 + 图片路径） ==========
    @PostMapping("/addRepair") // 路径修改为/addRepair，不再与/add冲突
    public String addRepairRecord(RepairRecord repairRecord) {
        try {
            repairRecordService.addRepairRecord(repairRecord);
            return "redirect:/backstage/repair/list";
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/backstage/repair/addPage?error=1";
        }
    }

    // ========== 4. 修复记录列表页面（示例，需根据实际需求实现） ==========
    @GetMapping("/list")
    public ModelAndView list() {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("backstage/repair/repair_list"); // 对应 templates/backstage/repair/repair_list.html
        // 若需要查询列表数据，可在此处调用 service 查询后放入 mv
        return mv;
    }
    // 添加删除接口
//    @PostMapping("/delete/{id}")
//    @ResponseBody
//    public Result delete(@PathVariable("id") Integer id) {
//        try {
//            repairRecordService.deleteById(id);
//            return new Result(true, "删除成功");
//        } catch (Exception e) {
//            e.printStackTrace();
//            return new Result(false, "删除失败：" + e.getMessage());
//        }
//    }
}

