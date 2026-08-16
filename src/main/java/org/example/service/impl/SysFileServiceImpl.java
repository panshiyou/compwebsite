package org.example.service.impl;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.entity.SysFile;
import org.example.mapper.SysFileMapper;
import org.example.service.SysFileService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

@Service
public class SysFileServiceImpl extends ServiceImpl<SysFileMapper, SysFile> implements SysFileService {

    @Value("${upload.path}")
    private String uploadPath;

    @Override
    public SysFile upload(MultipartFile file) {
        String originalName = file.getOriginalFilename();
        String suffix = FileUtil.extName(originalName);
        String newFileName = IdUtil.fastSimpleUUID() + "." + suffix;
        String dateDir = java.time.LocalDate.now().toString();
        File dir = new File(uploadPath + dateDir);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        File dest = new File(dir, newFileName);
        try {
            file.transferTo(dest);
        } catch (IOException e) {
            throw new RuntimeException("文件上传失败", e);
        }
        String fileUrl = "/upload/" + dateDir + "/" + newFileName;
        SysFile sysFile = new SysFile();
        sysFile.setOriginalName(originalName);
        sysFile.setFileUrl(fileUrl);
        sysFile.setFileSize(file.getSize());
        sysFile.setCreateTime(LocalDateTime.now());
        save(sysFile);
        return sysFile;
    }
}
