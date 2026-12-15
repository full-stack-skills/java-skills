---
name: java-junit-mockito
description: 编写 Java 单元测试、迁移 JUnit 4 到 JUnit 5，或使用 Mockito 隔离依赖、核对调用和异常时使用。根据依赖边界选择纯单测、切片或 Spring 上下文。
license: Apache-2.0
---

# JUnit5 + Mockito 测试规则

> 来源：[https://junit.org/junit5/docs/current/user-guide/](https://junit.org/junit5/docs/current/user-guide/)  
> Mockito：[https://javadoc.io/doc/org.mockito/mockito-core/latest/org/mockito/Mockito.html](https://javadoc.io/doc/org.mockito/mockito-core/latest/org/mockito/Mockito.html)

## Capability Boundaries

### ✅ Strong Suits
1. **JUnit5 迁移规则** — @ExtendWith 替代 @RunWith, @Test 导入 org.junit.jupiter.api
2. **Mockito 规则** — @Mock(外部依赖) + @InjectMocks(被测试对象), 不 Mock POJO
3. **测试隔离(FIRST原则)** — Fast/Independent/Repeatable/Self-Validating/Timely
4. **切片测试** — @WebMvcTest(Controller) / @DataJpaTest(Repository) / @JsonTest
5. **BDD风格** — BDDMockito.given()/willReturn()/then().should() 替代 when/thenReturn/verify
6. **行为验证** — verify() + ArgumentCaptor
7. **@ParameterizedTest + @MethodSource** — 参数化测试简化多场景
8. **@Nested 分组** — 组织相关测试场景

### ❌ Out of Scope
1. 集成测试/端到端测试 → **Playwright**/**Selenium**（已有技能）
2. 性能测试 → **JMH**（Java Microbenchmark Harness）

## JUnit4 → JUnit5 迁移对照

| JUnit4 | JUnit5 | 说明 |
|--------|--------|------|
| `@RunWith(SpringRunner.class)` | `@ExtendWith(SpringExtension.class)` | 扩展机制 |
| `@RunWith(MockitoJUnitRunner.class)` | `@ExtendWith(MockitoExtension.class)` | Mockito扩展 |
| `@Test(expected = Exception.class)` | `assertThrows(Exception.class, () -> {...})` | 异常断言 |
| `@Before` | `@BeforeEach` | 每个测试前执行 |
| `@After` | `@AfterEach` | 每个测试后执行 |
| `@BeforeClass` | `@BeforeAll` | 所有测试前(static) |
| `@AfterClass` | `@AfterAll` | 所有测试后(static) |
| `@Ignore` | `@Disabled` | 禁用测试 |
| `@FixMethodOrder` | `@TestMethodOrder(MethodName)` | 测试顺序 |

## LLM最常犯的错误

| # | 错误 | 正确做法 |
|---|------|---------|
| 1 | `import org.junit.Test` (JUnit4) | `import org.junit.jupiter.api.Test` (JUnit5) |
| 2 | `@RunWith(MockitoJUnitRunner.class)` | `@ExtendWith(MockitoExtension.class)` |
| 3 | 测试 Service 用 @SpringBootTest 启动整个上下文 | 用 `@ExtendWith(MockitoExtension.class)` 纯 Mockito |
| 4 | Controller 测试启动整个应用 | @WebMvcTest + @MockBean 只加载 Controller 层 |
| 5 | Mock 值对象(POJO/DTO) | 只 Mock 外部依赖(DB/HTTP/MQ)，POJO 直接 new |
| 6 | `verify(mock, never())` 不写 `times(0)` | `verify(mock, never()).method()` 或 `verify(mock, times(0)).method()` |
| 7 | 每个测试方法都 `initMocks(this)` | @ExtendWith 自动初始化 |
| 8 | 用 `when().thenReturn()` (非BDD) | BDD 风格: `given().willReturn()` |
| 9 | @SpringBootTest 做单元测试(慢，3s+) | 切片测试 < 200ms |
| 10 | 不写 `@DisplayName` | 测试方法中文描述，方便定位 |

- [JUnit 与 Mockito 核心用法、隔离与测试示例](references/usage-testing.md)

## 测试选择决策树

```
需要测试什么？
├── Service/业务逻辑
│   ├── 纯逻辑(无外部依赖) → @Test + new 对象
│   └── 有DB/HTTP/MQ依赖 → @ExtendWith(MockitoExtension.class) + @Mock/@InjectMocks
├── Controller/API
│   └── @WebMvcTest + @MockBean
├── Repository/数据层
│   └── @DataJpaTest + TestEntityManager
├── JSON序列化
│   └── @JsonTest
└── 集成测试(多组件)
    └── @SpringBootTest(慎用，仅关键流程)
```

## Gotchas
1. **@Mock 不 Mock POJO** — 只 Mock 外部依赖，POJO 直接 new
2. **@SpringBootTest 启动整个上下文(慢)** — 优先用切片测试 @WebMvcTest/@DataJpaTest
3. **AssertJ 断言优于 assertEquals** — `assertThat(x).isEqualTo(y)` 更可读、链式调用
4. **@MockBean 和 @Mock 不同** — @MockBean 是 Spring 容器中的 Mock(集成测试)，@Mock 是纯 Mockito(单元测试)
5. **verify() 验证次数默认 times(1)** — 调用0次需显式用 `never()` 或 `times(0)`
6. **@MockitoExtension 自动初始化 mocks** — 不需要在 @BeforeEach 调用 MockitoAnnotations.openMocks(this)
7. **测试方法命名** — `methodName_StateUnderTest_ExpectedBehavior` 或 `@DisplayName` 中文描述
8. **JUnit5 @Nested 组织相关测试** — 替代 JUnit4 的 @FixMethodOrder
9. **@InjectMocks 必须是具体类** — 不能是接口或抽象类(需要实例化)
10. **Mockito 不能 Mock 构造方法、final 类、静态方法(默认)** — 需要 PowerMock/Mockito Inline
11. **BDDMockito.then(mock).should() 替代 verify(mock)** — 更符合 Given-When-Then 结构
12. **@Captor 比手动创建 ArgumentCaptor 更简洁** — 声明式参数捕获

## Data Privacy
本技能不收集、存储或传输任何用户数据。
