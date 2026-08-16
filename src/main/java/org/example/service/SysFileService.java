package org.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.example.entity.SysFile;
import org.springframework.web.multipart.MultipartFile;

public interface SysFileService extends IService<SysFile> {
    SysFile upload(MultipartFile file);
}
