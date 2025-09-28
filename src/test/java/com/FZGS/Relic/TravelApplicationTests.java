package com.FZGS.Relic;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.FZGS.Relic.pojo.Admin;
import com.FZGS.Relic.service.AdminService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TravelApplicationTests {

    @Autowired
    private AdminService adminService;
    @Test
    void contextLoads() {
        Page<Admin> page=adminService.findPage(1,5);
        System.out.println(page);
    }

}
