package com.ams.module.asset;

import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 资产台账 Mapper
 */
@Mapper
public interface AssetMapper {

    /** 分页查询资产列表（支持多条件筛选） */
    @Select("""
        <script>
        SELECT * FROM assets WHERE 1=1
        <if test='keyword != null and keyword != \"\"'>
            AND (name LIKE CONCAT('%', #{keyword}, '%') OR serial_number LIKE CONCAT('%', #{keyword}, '%'))
        </if>
        <if test='categoryId != null and categoryId != \"\"'>
            AND category_id = #{categoryId}
        </if>
        <if test='status != null and status != \"\"'>
            AND status = #{status}
        </if>
        <if test='departmentId != null and departmentId != \"\"'>
            AND department_id = #{departmentId}
        </if>
        ORDER BY created_at DESC
        LIMIT #{pageSize} OFFSET #{offset}
        </script>
    """)
    List<Asset> findByPage(@Param("keyword") String keyword,
                           @Param("categoryId") String categoryId,
                           @Param("status") String status,
                           @Param("departmentId") String departmentId,
                           @Param("offset") int offset,
                           @Param("pageSize") int pageSize);

    /** 统计符合条件的资产总数 */
    @Select("""
        <script>
        SELECT COUNT(*) FROM assets WHERE 1=1
        <if test='keyword != null and keyword != \"\"'>
            AND (name LIKE CONCAT('%', #{keyword}, '%') OR serial_number LIKE CONCAT('%', #{keyword}, '%'))
        </if>
        <if test='categoryId != null and categoryId != \"\"'>
            AND category_id = #{categoryId}
        </if>
        <if test='status != null and status != \"\"'>
            AND status = #{status}
        </if>
        <if test='departmentId != null and departmentId != \"\"'>
            AND department_id = #{departmentId}
        </if>
        </script>
    """)
    long count(@Param("keyword") String keyword,
               @Param("categoryId") String categoryId,
               @Param("status") String status,
               @Param("departmentId") String departmentId);

    /** 按ID查询 */
    @Select("SELECT * FROM assets WHERE id = #{id}")
    Asset findById(@Param("id") String id);

    /** 查询当天最大资产编号 */
    @Select("SELECT MAX(id) FROM assets WHERE id LIKE CONCAT(#{prefix}, '%')")
    String findMaxIdByPrefix(@Param("prefix") String prefix);

    /** 新增资产 */
    @Insert("""
        INSERT INTO assets (id, name, category_id, category_name, model, brand,
            serial_number, unit_price, quantity, status, location,
            department_id, department_name, custodian_id, custodian_name,
            purchase_date, warranty_expiry, remark, created_at, updated_at)
        VALUES (#{id}, #{name}, #{categoryId}, #{categoryName}, #{model}, #{brand},
            #{serialNumber}, #{unitPrice}, #{quantity}, #{status}, #{location},
            #{departmentId}, #{departmentName}, #{custodianId}, #{custodianName},
            #{purchaseDate}, #{warrantyExpiry}, #{remark}, NOW(), NOW())
    """)
    int insert(Asset asset);

    /** 更新资产 */
    @Update("""
        UPDATE assets SET name=#{name}, category_id=#{categoryId}, category_name=#{categoryName},
            model=#{model}, brand=#{brand}, serial_number=#{serialNumber},
            unit_price=#{unitPrice}, quantity=#{quantity}, status=#{status},
            location=#{location}, department_id=#{departmentId}, department_name=#{departmentName},
            custodian_id=#{custodianId}, custodian_name=#{custodianName},
            purchase_date=#{purchaseDate}, warranty_expiry=#{warrantyExpiry},
            remark=#{remark}, updated_at=NOW()
        WHERE id=#{id}
    """)
    int update(Asset asset);

    /** 删除资产 */
    @Delete("DELETE FROM assets WHERE id = #{id}")
    int deleteById(@Param("id") String id);

    /** 按状态统计数量 */
    @Select("SELECT status, COUNT(*) AS cnt FROM assets GROUP BY status")
    List<StatusCount> countByStatus();

    /** 按部门统计数量 */
    @Select("SELECT department_name AS name, COUNT(*) AS cnt FROM assets GROUP BY department_name ORDER BY cnt DESC")
    List<DeptCount> countByDepartment();

    /** 统计内部类 */
    class StatusCount {
        public String status;
        public long cnt;
    }

    class DeptCount {
        public String name;
        public long cnt;
    }
}
