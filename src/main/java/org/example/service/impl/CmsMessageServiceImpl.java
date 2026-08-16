package org.example.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.entity.CmsMessage;
import org.example.mapper.CmsMessageMapper;
import org.example.service.CmsMessageService;
import org.springframework.stereotype.Service;

@Service
public class CmsMessageServiceImpl extends ServiceImpl<CmsMessageMapper, CmsMessage> implements CmsMessageService {
}
