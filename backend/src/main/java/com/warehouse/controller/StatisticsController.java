package com.warehouse.controller;

import com.warehouse.common.Result;
import com.warehouse.mapper.StatisticsMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 统计报表 Controller
 */
@RestController
@RequestMapping("/api/statistics")
public class StatisticsController {

    /** 库存预警阈值 */
    private static final int LOW_STOCK_THRESHOLD = 20;

    @Autowired
    private StatisticsMapper statisticsMapper;

    /** 概览卡片数据 */
    @GetMapping("/overview")
    public Result<Map<String, Object>> overview() {
        Map<String, Object> map = new HashMap<>();
        map.put("productCount", statisticsMapper.countProducts());
        map.put("totalQuantity", statisticsMapper.sumQuantity());
        map.put("totalValue", statisticsMapper.sumValue());
        map.put("todayIn", statisticsMapper.todayIn());
        map.put("todayOut", statisticsMapper.todayOut());
        map.put("pendingOut", statisticsMapper.pendingOutCount());
        map.put("lowStockCount", statisticsMapper.lowStockCount(LOW_STOCK_THRESHOLD));
        map.put("threshold", LOW_STOCK_THRESHOLD);
        return Result.success(map);
    }

    /** 各仓库库存分布（柱状图） */
    @GetMapping("/stockByWarehouse")
    public Result<List<Map<String, Object>>> stockByWarehouse() {
        return Result.success(statisticsMapper.stockByWarehouse());
    }

    /** 各分类库存价值分布（饼图） */
    @GetMapping("/stockByCategory")
    public Result<List<Map<String, Object>>> stockByCategory() {
        return Result.success(statisticsMapper.stockByCategory());
    }

    /** 近 7 天出入库趋势（折线图，日期补零） */
    @GetMapping("/inOutTrend")
    public Result<Map<String, Object>> inOutTrend(@RequestParam(defaultValue = "7") Integer days) {
        List<Map<String, Object>> inList = statisticsMapper.inTrend(days);
        List<Map<String, Object>> outList = statisticsMapper.outTrend(days);

        // 生成近 days 天的日期标签（MM-dd），无数据补 0
        List<String> dayLabels = new ArrayList<>();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("MM-dd");
        for (int i = days - 1; i >= 0; i--) {
            dayLabels.add(LocalDate.now().minusDays(i).format(fmt));
        }

        Map<String, Long> inMap = new HashMap<>();
        for (Map<String, Object> m : inList) {
            inMap.put(String.valueOf(m.get("day")), ((Number) m.get("qty")).longValue());
        }
        Map<String, Long> outMap = new HashMap<>();
        for (Map<String, Object> m : outList) {
            outMap.put(String.valueOf(m.get("day")), ((Number) m.get("qty")).longValue());
        }

        List<Long> inData = new ArrayList<>();
        List<Long> outData = new ArrayList<>();
        for (String d : dayLabels) {
            inData.add(inMap.getOrDefault(d, 0L));
            outData.add(outMap.getOrDefault(d, 0L));
        }

        Map<String, Object> result = new HashMap<>();
        result.put("days", dayLabels);
        result.put("inData", inData);
        result.put("outData", outData);
        return Result.success(result);
    }

    /** 库存明细分页查询 */
    @GetMapping("/inventoryPage")
    public Result<Map<String, Object>> inventoryPage(@RequestParam(defaultValue = "1") Integer pageNum,
                                                     @RequestParam(defaultValue = "10") Integer pageSize,
                                                     @RequestParam(required = false) String keyword) {
        // 参数防御：页码从 1 开始，每页最大 100
        int page = Math.max(pageNum, 1);
        int size = Math.min(Math.max(pageSize, 1), 100);
        int offset = (page - 1) * size;

        Map<String, Object> result = new HashMap<>();
        result.put("list", statisticsMapper.inventoryPage(keyword, offset, size));
        result.put("total", statisticsMapper.inventoryCount(keyword));
        result.put("pageNum", page);
        result.put("pageSize", size);
        return Result.success(result);
    }

    /** 库存预警列表 */
    @GetMapping("/lowStock")
    public Result<List<Map<String, Object>>> lowStock(@RequestParam(defaultValue = "20") Integer threshold) {
        return Result.success(statisticsMapper.lowStockList(threshold));
    }
}
