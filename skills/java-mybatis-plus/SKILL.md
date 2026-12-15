---
name: java-mybatis-plus
description: 在 MyBatis-Plus 项目实现查询、更新及分页，使用 Lambda Wrapper、乐观锁和逻辑删除，排查拦截器与批量操作。表结构生成代码另选生成器。
license: Apache-2.0
---

# MyBatis-Plus 增强 ORM

> 来源：[https://baomidou.com/](https://baomidou.com/)  
> GitHub：[https://github.com/baomidou/mybatis-plus](https://github.com/baomidou/mybatis-plus)

## Capability Boundaries

### ✅ Strong Suits
1. **LambdaQueryWrapper** — 类型安全的查询(不用写字符串字段名)
2. **分页插件** — PaginationInnerInterceptor 配置与使用
3. **乐观锁** — @Version + OptimisticLockerInnerInterceptor
4. **逻辑删除** — @TableLogic 全局配置 vs 单表配置
5. **自动填充** — @TableField(fill) + MetaObjectHandler 实现
6. **ActiveRecord vs Mapper** — Entity extends Model vs 独立 Mapper 接口选择
7. **防全表操作** — BlockAttackInnerInterceptor
8. **通用分页封装** — PageQuery → PageDTO 泛型模式

### ❌ Out of Scope
1. MyBatis XML/ResultMap/动态SQL → **java-mybatis**
2. MyBatis-Plus Generator 代码生成 → 已有 **java-mybatis-plus-generator** 技能
3. MyBatis-Plus 数据权限 → 插件体系，非 LLM 常见需求

## 最精简配置
```java
@Configuration
public class MybatisPlusConfig {
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.MYSQL));
        interceptor.addInnerInterceptor(new OptimisticLockerInnerInterceptor());
        interceptor.addInnerInterceptor(new BlockAttackInnerInterceptor()); // ← 推荐
        return interceptor;
    }
}
```

```yaml
mybatis-plus:
  global-config:
    db-config:
      id-type: auto                    # 主键自增
      logic-delete-field: deleted      # 逻辑删除字段
      logic-delete-value: 1
      logic-not-delete-value: 0
      insert-strategy: not_null
      update-strategy: not_null
  configuration:
    map-underscore-to-camel-case: true
    log-impl: org.apache.ibatis.logging.stdout.StdOutImpl  # 开发环境
```

## LLM最常犯的错误

| # | 错误 | 正确做法 |
|---|------|---------|
| 1 | `eq("user_name", username)` 字符串字段名 | `eq(User::getUsername, username)` Lambda 类型安全 |
| 2 | 只用 PageHelper 不分页 | 用 IPage + PaginationInnerInterceptor |
| 3 | 不配置乐观锁导致并发覆盖 | @Version + OptimisticLockerInnerInterceptor |
| 4 | `UPDATE SET is_deleted = 1` 手动删除 | @TableLogic 自动转 UPDATE |
| 5 | 不知道 ActiveRecord 模式 | extends Model<T> → entity.insert/updateById/selectById |
| 6 | 不防全表更新/删除 | BlockAttackInnerInterceptor 阻止无 where 的 UPDATE/DELETE |
| 7 | 分页查询手动计算 total/pages | Page 自动封装 total, pages, records |
| 8 | createTime/updateTime 手动设置 | MetaObjectHandler 自动填充 |
| 9 | Wrapper 用字符串字段写死 | Wrappers.lambdaQuery() + LambdaQueryWrapper |

- [查询、分页、锁与更新示例](references/usage-queries.md)

## Gotchas
1. **LambdaQueryWrapper 需要注解处理器(annotation processor)生成元数据** — 否则 Lambda 表达式无法解析字段名
2. **乐观锁 @Version 字段类型支持 int/Integer/long/Long/Date/LocalDateTime/Timestamp**
3. **乐观锁必须先查询后更新** — `selectById → setXxx → updateById`，否则 version 为 null 不生效
4. **@TableLogic 影响全局所有删除操作** — deleteById/deleteBatchIds 都会变成 UPDATE
5. **自定义 SQL 不自动加逻辑删除条件** — 手写 SQL 需手动拼接 `AND deleted = 0`
6. **BlockAttackInnerInterceptor 阻止全表更新** — 开发阶段建议开启，生产按需
7. **分页插件在 PageHelper 存在时可能冲突** — 二选一，推荐 MyBatis-Plus 的分页
8. **ActiveRecord 模式 Entity 必须 extends Model** — 否则没有 insert/updateById 等方法
9. **逻辑删除后的查询自动带 deleted=0** — 如果需要查已删除的数据，手动 `eq(User::getDeleted, 1)`
10. **自动填充的 MetaObjectHandler 必须是 Spring Bean(@Component)** — 否则不生效
11. **strictInsertFill/strictUpdateFill 要求字段类型精确匹配** — 新版 MyBatis-Plus 推荐用 strict 方法
12. **Page 构造参数是 pageNo 和 pageSize** — 不是 offset 和 limit

## Data Privacy
本技能不收集、存储或传输任何用户数据。

## 按需安装关联技能

- `npx skills add full-stack-skills/java-skills --skill java-mybatis`
- `npx skills add full-stack-skills/java-skills --skill java-mybatis-plus-generator`
