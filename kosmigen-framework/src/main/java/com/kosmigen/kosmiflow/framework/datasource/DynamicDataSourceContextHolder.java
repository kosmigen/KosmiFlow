package com.kosmigen.kosmiflow.framework.datasource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Stack;

/**
 * 基于 ThreadLocal + Stack 的数据源切换上下文（支持嵌套切换与安全恢复）
 */
public class DynamicDataSourceContextHolder {

    private static final Logger log = LoggerFactory.getLogger(DynamicDataSourceContextHolder.class);

    private static final ThreadLocal<Stack<String>> CONTEXT_HOLDER = new ThreadLocal<>();

    /** 获取当前线程栈顶的数据源标识 */
    public static String getDataSourceType() {
        Stack<String> stack = CONTEXT_HOLDER.get();
        if (stack == null || stack.empty()) {
            return null;
        }
        return stack.lastElement();
    }

    /** 压栈切换数据源 */
    public static void setDataSourceType(String dsType) {
        if (CONTEXT_HOLDER.get() == null) {
            CONTEXT_HOLDER.set(new Stack<>());
        }
        CONTEXT_HOLDER.get().push(dsType);
        log.debug("切换到 {} 数据源，当前嵌套深度 {}", dsType, CONTEXT_HOLDER.get().size());
    }

    /** 弹栈并恢复上一层数据源；栈空时主动 remove 避免内存泄漏 */
    public static void clearDataSourceType() {
        Stack<String> dsStack = CONTEXT_HOLDER.get();
        if (dsStack == null || dsStack.empty()) {
            CONTEXT_HOLDER.remove();
            return;
        }
        String dsType = dsStack.pop();
        log.debug("退出数据源 {}，当前恢复为 {}，剩余深度 {}",
                dsType, dsStack.empty() ? "default" : dsStack.lastElement(), dsStack.size());
        if (dsStack.empty()) {
            CONTEXT_HOLDER.remove();
        }
    }
}