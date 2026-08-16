package org.example.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("cms_product")
public class CmsProduct {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private String cover;
    private String content;
    private Integer sort;
    private Integer status;
    private LocalDateTime createTime;
}
