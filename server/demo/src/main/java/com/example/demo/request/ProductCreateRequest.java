package com.example.demo.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Schema(description = "商品创建请求")
public class ProductCreateRequest {

    @Schema(description = "商品名称", required = true)
    @NotBlank(message = "商品名称不能为空")
    @Size(max = 100, message = "商品名称长度不能超过100")
    private String name;

    @Schema(description = "商品分类")
    @Size(max = 50, message = "商品分类长度不能超过50")
    private String category;

    @Schema(description = "价格", required = true)
    @NotNull(message = "价格不能为空")
    @DecimalMin(value = "0.01", message = "价格最小值为0.01")
    @Digits(integer = 8, fraction = 2, message = "价格格式不正确")
    private BigDecimal price;

    @Schema(description = "库存", required = true)
    @NotNull(message = "库存不能为空")
    @Min(value = 0, message = "库存最小值为0")
    private Integer stock;

    @Schema(description = "商品描述")
    @Size(max = 500, message = "商品描述长度不能超过500")
    private String description;

    @Schema(description = "商品图片URL")
    @Size(max = 255, message = "图片URL长度不能超过255")
    private String imageUrl;
}
