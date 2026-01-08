package com.manage.common.domain.dto;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

/**
 * @author lizb
 * 文件上传参数
 */
@Data
public class FileUploadDto {
    private MultipartFile file;
}
