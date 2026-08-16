package org.example.controller;

import org.example.common.Result;
import org.example.entity.CmsMessage;
import org.example.service.CmsMessageService;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;

@RestController
@RequestMapping("/api/message")
public class MessageController {

    @Resource
    private CmsMessageService messageService;

    @PostMapping("/submit")
    public Result submit(@RequestBody CmsMessage message) {
        if (message.getName() == null || message.getName().trim().isEmpty()) {
            return Result.error("姓名不能为空");
        }
        if (message.getContent() == null || message.getContent().trim().isEmpty()) {
            return Result.error("留言内容不能为空");
        }
        message.setReadStatus(0);
        messageService.save(message);
        return Result.success("留言提交成功");
    }
}
