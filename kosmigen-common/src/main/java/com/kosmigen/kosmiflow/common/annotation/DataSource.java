package com.kosmigen.kosmiflow.common.annotation;

import com.kosmigen.kosmiflow.common.enums.DataSourceType;

import java.lang.annotation.*;

/**
 * 自定义多数据源切换注解（方法级优先级高于类级）
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Inherited
public @interface DataSource {
    DataSourceType value() default DataSourceType.MASTER;
}