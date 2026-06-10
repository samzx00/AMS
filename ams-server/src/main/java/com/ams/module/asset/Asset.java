package com.ams.module.asset;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 资产台账实体
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Asset {

    /** 资产编号，格式 AST-YYYYMMDD-XXXX */
    private String id;

    /** 资产名称 */
    private String name;

    /** 分类ID */
    private String categoryId;

    /** 分类名称（冗余字段） */
    private String categoryName;

    /** 规格型号 */
    private String model;

    /** 品牌 */
    private String brand;

    /** 序列号 */
    private String serialNumber;

    /** 单价 */
    private BigDecimal unitPrice;

    /** 数量 */
    private Integer quantity;

    /** 状态: in_use/idle/repairing/scrapped/transferred */
    private String status;

    /** 存放位置 */
    private String location;

    /** 所属部门ID */
    private String departmentId;

    /** 部门名称 */
    private String departmentName;

    /** 保管人ID */
    private String custodianId;

    /** 保管人姓名 */
    private String custodianName;

    /** 购置日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate purchaseDate;

    /** 质保到期日 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate warrantyExpiry;

    /** 备注 */
    private String remark;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedAt;
}
