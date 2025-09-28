package com.FZGS.Relic.mapper;

import com.FZGS.Relic.pojo.RepairRecord;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface RepairRecordMapper extends BaseMapper<RepairRecord> {
    // 新增修复记录
    int insert(RepairRecord record);
    // 根据文物ID查询修复记录
    List<RepairRecord> selectByRid(@Param("rid") Integer rid);
    // 查询所有修复记录
    List<RepairRecord> selectAll();

    // 新增分页查询方法
    List<RepairRecord> selectByPage(
            @Param("startIndex") int startIndex,  // 分页起始索引
            @Param("pageSize") int pageSize       // 每页条数
    );

    // 新增总记录数查询方法
    int countTotal();
}