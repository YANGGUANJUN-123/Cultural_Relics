package com.FZGS.Relic.controller.backstage;

import com.FZGS.Relic.bean.Result;
import com.FZGS.Relic.pojo.Relics;
import com.FZGS.Relic.pojo.RepairRecord;
import com.FZGS.Relic.service.RelicsService;
import com.FZGS.Relic.service.serviceimpl.RepairRecordServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
/**
 * 修复记录管理控制器
 */
@Controller
@RequestMapping("/backstage/repair")
public class RepairRecordController {

    @Autowired
    private RepairRecordServiceImpl repairRecordService;
    @Autowired
    private RelicsService relicsService;

    @PostMapping("/delete/{id}")
    @ResponseBody
    public Result delete(@PathVariable("id") Integer id) {
        try {
            repairRecordService.deleteById(id);
            return new Result(true, "删除成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new Result(false, "删除失败：" + e.getMessage());
        }
    }

    // 其他修复记录相关接口（如列表、新增等）可在此添加



    @GetMapping("/addPage")
    public String addRepairRecordPage(Model model) {
        // 查询所有文物信息
        List<Relics> allRelics = relicsService.getAllRelics();
        // 将文物数据添加到模型中，传递给前端
        model.addAttribute("allRelics", allRelics);
        return "backstage/repair_add";
    }

    // 保存修复记录
    @PostMapping("/add")
    public String add(RepairRecord record,
                      @RequestParam("beforeFile") MultipartFile beforeFile,
                      @RequestParam("afterFile") MultipartFile afterFile,
                      HttpServletRequest request) throws IOException {

        String uploadPath = request.getServletContext().getRealPath("/upload/repair/");
        File dir = new File(uploadPath);
        if (!dir.exists()) dir.mkdirs();

        // 处理修复前照片
        if (!beforeFile.isEmpty()) {
            String beforeName = UUID.randomUUID() + "_" + beforeFile.getOriginalFilename();
            beforeFile.transferTo(new File(uploadPath + beforeName));
            record.setBeforePhoto("/upload/repair/" + beforeName);
        }

        // 处理修复后照片
        if (!afterFile.isEmpty()) {
            String afterName = UUID.randomUUID() + "_" + afterFile.getOriginalFilename();
            afterFile.transferTo(new File(uploadPath + afterName));
            record.setAfterPhoto("/upload/repair/" + afterName);
        }

        repairRecordService.addRepairRecord(record);
        return "redirect:/backstage/repair/list";
    }

//    // 查看修复记录列表
//    @GetMapping("/list")
//    public String list(Model model) {
//        model.addAttribute("repairRecords", repairRecordService.getAll());
//        return "backstage/repair_list";
//    }
@GetMapping("/list")
public String list(Model model,
                   @RequestParam(defaultValue = "1") Integer pageNum,
                   @RequestParam(defaultValue = "10") Integer pageSize) {
    // 调用分页查询方法
    Map<String, Object> pageData = repairRecordService.pageQuery(pageNum, pageSize);
    model.addAttribute("pageData", pageData);
    return "backstage/repair_list";
//    return "backstage/repair/list";
}
//@GetMapping("/list")
//public String list(Model model) {
//    List<RepairRecord> repairRecords = repairRecordService.getAll();
//    model.addAttribute("repairRecords", repairRecords);
//    return "backstage/repair_list";
//}
}