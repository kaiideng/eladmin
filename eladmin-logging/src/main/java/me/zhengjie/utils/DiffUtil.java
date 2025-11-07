/*
 *  Copyright 2019-2025 Zheng Jie
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *  http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */
package me.zhengjie.utils;

import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONArray;

import java.util.Set;
import java.util.Map;
import java.util.HashMap;

/**
 * 差异对比工具类
 * @author Zheng Jie
 * @date 2023-01-01
 */
public class DiffUtil {

    /**
     * 比较两个JSON对象的差异
     * @param before 操作前数据
     * @param after 操作后数据
     * @return 差异结果，包含字段名和差异内容
     */
    public static Map<String, Object> compareJson(String before, String after) {
        Map<String, Object> diffResult = new HashMap<>();
        
        if (before == null || before.isEmpty()) {
            before = "{}";
        }
        
        if (after == null || after.isEmpty()) {
            after = "{}";
        }
        
        JSONObject beforeJson = JSONObject.parseObject(before);
        JSONObject afterJson = JSONObject.parseObject(after);
        
        // 获取所有字段名
        Set<String> allKeys = beforeJson.keySet();
        allKeys.addAll(afterJson.keySet());
        
        for (String key : allKeys) {
            Object beforeValue = beforeJson.get(key);
            Object afterValue = afterJson.get(key);
            
            // 比较值
            if (beforeValue == null && afterValue == null) {
                continue;
            } else if (beforeValue == null) {
                // 新增字段
                diffResult.put(key, "新增: " + afterValue);
            } else if (afterValue == null) {
                // 删除字段
                diffResult.put(key, "删除: " + beforeValue);
            } else if (!beforeValue.equals(afterValue)) {
                // 修改字段
                diffResult.put(key, "修改: " + beforeValue + " -> " + afterValue);
            }
        }
        
        return diffResult;
    }
    
    /**
     * 生成高亮的HTML差异
     * @param diffResult 差异结果
     * @return 高亮的HTML
     */
    public static String generateHtmlDiff(Map<String, Object> diffResult) {
        StringBuilder html = new StringBuilder();
        
        html.append("<table border='1' cellspacing='0' cellpadding='5' style='border-collapse: collapse; width: 100%;'>");
        html.append("<tr><th>字段名</th><th>差异内容</th></tr>");
        
        for (Map.Entry<String, Object> entry : diffResult.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            
            html.append("<tr>");
            html.append("<td style='background-color: #f5f5f5; font-weight: bold;'>").append(key).append("</td>");
            
            String diffText = value.toString();
            if (diffText.startsWith("新增: ")) {
                // 新增字段，绿色高亮
                html.append("<td style='background-color: #d4edda; color: #155724;'>")
                    .append(diffText.replace("新增: ", "<strong>新增:</strong> "))
                    .append("</td>");
            } else if (diffText.startsWith("删除: ")) {
                // 删除字段，红色高亮
                html.append("<td style='background-color: #f8d7da; color: #721c24;'>")
                    .append(diffText.replace("删除: ", "<strong>删除:</strong> "))
                    .append("</td>");
            } else if (diffText.startsWith("修改: ")) {
                // 修改字段，黄色高亮
                html.append("<td style='background-color: #fff3cd; color: #856404;'>")
                    .append(diffText.replace("修改: ", "<strong>修改:</strong> "))
                    .append("</td>");
            } else {
                html.append("<td>").append(diffText).append("</td>");
            }
            
            html.append("</tr>");
        }
        
        html.append("</table>");
        
        return html.toString();
    }
}
