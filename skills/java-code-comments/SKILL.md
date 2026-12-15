---
name: java-code-comments
description: 为指定 Java 类、方法和字段补充或审查 Javadoc，按现有注释风格解释业务语义、参数、返回值和异常。批量补注释时限定在指定范围。
license: Apache-2.0
---

# Java 注释与 Javadoc

只处理指定的文件、符号或模块。检查目标签名、实际调用和同模块注释，涉及业务语义时核对契约。保留手工说明，避免改动逻辑、捏造作者、异常和返回值。需求明确时直接处理，只有范围歧义影响交付时才确认。核对参数、返回值和异常与代码一致，按项目要求运行文档检查。

- [批量补充注释时，按需查看组件清单、示例与进度格式](references/usage-batch-comments.md)

### Comment Quality Guidelines

**IMPORTANT: Comment Format Standards**

This skill follows two standards:
1. **Standard JavaDoc** (default): See [javadoc-standards.md](reference/javadoc-standards.md) (within this skill)
2. **Java Coding Standards** (strict): See [java-coding-standards.md](reference/java-coding-standards.md) (within this skill)

The Java Coding Standards require:
- **Description must be wrapped in `<p>` tags**: `<p>description</p>`
- **Parameter types must be declared**: `@param paramName paramType description`
- **Return types must be declared**: `@return returnType description`
- **Exception types must be declared with full package name**: `@exception java.lang.Exception description`

**Class Comments Should Include:**
- Clear description of the class purpose (wrapped in `<p>` tags if following Java Coding Standards)
- Main responsibilities
- Usage examples (if complex)
- Related classes or components
- Author and version (if available)

**Method Comments Should Include:**
- Clear description of what the method does (wrapped in `<p>` tags if following Java Coding Standards)
- All parameters with descriptions and types
- Return value description with type
- Exceptions that may be thrown (with full package names)
- Usage examples (for complex methods)
- Side effects (if any)

**Field Comments Should Include:**
- Clear description of what the field represents (wrapped in `<p>` tags if following Java Coding Standards)
- Data type and constraints (if applicable)
- Default values (if applicable)
- Relationships to other fields (if applicable)

### Best Practices

1. **Be concise but complete**: Comments should be clear and informative without being verbose
2. **Use JavaDoc format**: Follow standard JavaDoc conventions
3. **Maintain consistency**: Use consistent style across all comments
4. **Update todo list**: For large batches, track completed types in the existing task list
5. **One class at a time**: Process one complete class before moving to the next
6. **Respect existing code**: Don't modify code logic, only add comments
7. **Context-aware**: Comments should reflect the actual code behavior and business context

### Comment Templates

For different component types, use appropriate templates from the `templates/` directory:
- [`templates/controller-comment-template.md`](templates/controller-comment-template.md) - Controller class comments
- [`templates/service-comment-template.md`](templates/service-comment-template.md) - Service interface comments
- Service 实现引用接口契约，补充实现特有的事务、异常和副作用。
- [`templates/application-service-comment-template.md`](templates/application-service-comment-template.md) - Application Service comments (DDD)
- [`templates/domain-service-comment-template.md`](templates/domain-service-comment-template.md) - Domain Service comments (DDD)
- [`templates/feign-service-comment-template.md`](templates/feign-service-comment-template.md) - Feign Service Interface comments
- [`templates/mapper-comment-template.md`](templates/mapper-comment-template.md) - Mapper comments
- [`templates/entity-comment-template.md`](templates/entity-comment-template.md) - Entity class comments
- DTO 字段说明序列化名称、单位、可空性与校验约束。

### Comment Standards Reference

**Note**: All reference documents are located within this skill's directory structure.

- **Standard JavaDoc**: See [reference/javadoc-standards.md](reference/javadoc-standards.md) (local reference)
- **Java Coding Standards** (strict format): See [reference/java-coding-standards.md](reference/java-coding-standards.md) (local reference)

**When to use Java Coding Standards format:**
- When the project explicitly follows 《JAVA 编程规范》
- When the project requires strict format with `<p>` tags for descriptions
- When parameter and return types must be explicitly declared in comments

### Examples

See the `examples/` directory for complete examples:
- [`examples/controller-example.md`](examples/controller-example.md) - Controller commenting example
- [`examples/service-example.md`](examples/service-example.md) - Service commenting example
- [`examples/entity-example.md`](examples/entity-example.md) - Entity commenting example
- [`examples/full-workflow-example.md`](examples/full-workflow-example.md) - Complete workflow example

## Keywords

**English keywords:**
java, code comments, javadoc, documentation, class comments, method comments, field comments, code annotation, code documentation, java documentation, add comments, generate comments, document code, code comments java, java code comments, controller comments, service comments, mapper comments, entity comments, dto comments

**Chinese keywords (中文关键词):**
Java 代码注释, 添加注释, 生成注释, 代码注释, 文档注释, JavaDoc, 类注释, 方法注释, 属性注释, 字段注释, 给代码添加注释, 代码文档, Java 文档, 注释生成, 一句话添加注释, Controller 注释, Service 注释, Mapper 注释, Entity 注释, DTO 注释, 代码注解

## 常见陷阱 (Gotchas)

1. **版本兼容性**：注意框架版本与依赖库的兼容性，不同版本 API 可能有差异
2. **配置文件格式**：配置文件格式错误是最常见的问题，建议使用编辑器的语法检查
3. **环境变量**：确保所有必要的环境变量已正确设置，敏感信息不要硬编码
4. **依赖冲突**：多版本共存时注意依赖冲突，使用 lock 文件锁定版本
5. **性能陷阱**：大数据量场景下注意性能优化，避免 N+1 查询等常见问题
