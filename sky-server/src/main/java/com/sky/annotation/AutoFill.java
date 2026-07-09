package com.sky.annotation;

import com.sky.enumeration.OperationType;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * ClassName:AutoFill 自定义注解，用于标识某个方法需要进行公共字段的自动填充处理
 * Package:com.sky.annotation
 * Description:
 *
 * @Author Heisenberg
 * @Create 2026/7/9 14:01
 * @Version 1.0
 */
@Target(ElementType.METHOD) //表示主角只能加在方法上面
@Retention(RetentionPolicy.RUNTIME)
public @interface AutoFill {
    // 数据库操作类型：UPDATE INSERT
    OperationType value();
}
