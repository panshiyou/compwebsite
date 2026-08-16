package org.example.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.entity.SysConfig;
import org.example.mapper.SysConfigMapper;
import org.example.service.SysConfigService;
import org.springframework.stereotype.Service;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class SysConfigServiceImpl extends ServiceImpl<SysConfigMapper, SysConfig> implements SysConfigService {

    @Override
    public Map<String, String> getAllConfig() {
        List<SysConfig> list = list();
        Map<String, String> map = new LinkedHashMap<>();
        for (SysConfig config : list) {
            map.put(config.getConfigKey(), config.getConfigValue());
        }
        return map;
    }
}
