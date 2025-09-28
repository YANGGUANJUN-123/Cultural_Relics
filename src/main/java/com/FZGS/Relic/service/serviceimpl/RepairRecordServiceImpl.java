package com.FZGS.Relic.service.serviceimpl;

import com.FZGS.Relic.mapper.RepairRecordMapper;
import com.FZGS.Relic.pojo.RepairRecord;
import com.FZGS.Relic.service.RepairRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class RepairRecordServiceImpl implements RepairRecordService {

    // 注入Mapper接口
    @Autowired
    private RepairRecordMapper repairRecordMapper;
    @Override
    public void deleteById(Integer id) {
        repairRecordMapper.deleteById(id); // MyBatis-Plus 自带的删除方法
    }
    /**
     * 新增修复记录
     */
    @Override
    public void addRepairRecord(RepairRecord repairRecord) {
        repairRecordMapper.insert(repairRecord); // MyBatis-Plus 自动插入
    }

    /**
     * 根据文物ID查询修复记录
     */
    @Override
    public List<RepairRecord> getByRid(Integer rid) {
        return repairRecordMapper.selectByRid(rid);
    }

    /**
     * 查询所有修复记录（不分页）
     */
    @Override
    public List<RepairRecord> getAll() {
        return repairRecordMapper.selectAll();
    }

    /**
     * 分页查询修复记录
     * @param pageNum 页码（从1开始）
     * @param pageSize 每页条数
     * @return 包含分页数据的Map
     */
    @Override
    public Map<String, Object> pageQuery(Integer pageNum, Integer pageSize) {
        // 1. 验证分页参数（避免页码小于1或每页条数不合理）
        if (pageNum < 1) {
            pageNum = 1;
        }
        if (pageSize < 1 || pageSize > 100) {
            pageSize = 10; // 限制最大每页100条
        }

        // 2. 计算分页起始索引（LIMIT startIndex, pageSize）
        int startIndex = (pageNum - 1) * pageSize;

        // 3. 调用Mapper查询当前页数据
        List<RepairRecord> records = repairRecordMapper.selectByPage(startIndex, pageSize);

        // 4. 调用Mapper查询总记录数
        int total = repairRecordMapper.countTotal();

        // 5. 计算总页数（向上取整）
        int totalPages = (total + pageSize - 1) / pageSize;

        // 6. 封装分页结果
        Map<String, Object> pageData = new HashMap<>();
        pageData.put("records", records);      // 当前页数据列表
        pageData.put("total", total);          // 总记录数
        pageData.put("totalPages", totalPages);// 总页数
        pageData.put("pageNum", pageNum);      // 当前页码
        pageData.put("pageSize", pageSize);    // 每页条数

        return pageData;
    }
}