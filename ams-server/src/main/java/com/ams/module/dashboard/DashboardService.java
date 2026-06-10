package com.ams.module.dashboard;

import com.ams.module.asset.AssetMapper;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * 仪表盘统计服务
 */
@Service
public class DashboardService {

    private final AssetMapper assetMapper;

    public DashboardService(AssetMapper assetMapper) {
        this.assetMapper = assetMapper;
    }

    /**
     * 获取仪表盘统计数据
     */
    public Map<String, Object> getStats() {
        Map<String, Object> stats = new LinkedHashMap<>();

        // 按状态统计
        List<AssetMapper.StatusCount> statusCounts = assetMapper.countByStatus();
        long total = 0;
        long inUse = 0, idle = 0, repairing = 0, scrapped = 0, transferred = 0;

        for (AssetMapper.StatusCount sc : statusCounts) {
            total += sc.cnt;
            switch (sc.status) {
                case "in_use"      -> inUse = sc.cnt;
                case "idle"        -> idle = sc.cnt;
                case "repairing"   -> repairing = sc.cnt;
                case "scrapped"    -> scrapped = sc.cnt;
                case "transferred" -> transferred = sc.cnt;
            }
        }

        stats.put("total", total);
        stats.put("inUse", inUse);
        stats.put("idle", idle);
        stats.put("repairing", repairing);
        stats.put("scrapped", scrapped);
        stats.put("transferred", transferred);

        // 按部门统计
        List<AssetMapper.DeptCount> deptCounts = assetMapper.countByDepartment();
        List<Map<String, Object>> deptStats = deptCounts.stream().map(dc -> {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("name", dc.name);
            m.put("count", dc.cnt);
            return m;
        }).toList();
        stats.put("deptStats", deptStats);

        return stats;
    }
}
