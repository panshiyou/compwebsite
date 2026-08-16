package org.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.example.entity.SysConfig;
import java.util.Map;

public interface SysConfigService extends IService<SysConfig> {
    Map<String, String> getAllConfig();
}
