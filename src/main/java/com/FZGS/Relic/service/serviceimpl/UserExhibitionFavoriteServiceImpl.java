package com.FZGS.Relic.service.serviceimpl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.FZGS.Relic.pojo.UserExhibitionFavorite;
import com.FZGS.Relic.mapper.UserExhibitionFavoriteMapper;
import com.FZGS.Relic.service.UserExhibitionFavoriteService;
import org.springframework.stereotype.Service;

@Service
public class UserExhibitionFavoriteServiceImpl extends ServiceImpl<UserExhibitionFavoriteMapper, UserExhibitionFavorite> implements UserExhibitionFavoriteService {
    // 继承 BaseService 提供基本的 CRUD 操作
}
