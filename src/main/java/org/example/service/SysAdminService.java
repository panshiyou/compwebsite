package org.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.example.entity.SysAdmin;

public interface SysAdminService extends IService<SysAdmin> {
    SysAdmin login(String username, String password);
    String encodePassword(String rawPassword);
}
