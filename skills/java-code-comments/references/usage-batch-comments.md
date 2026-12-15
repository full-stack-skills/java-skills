# 批量补充注释时，按需查看组件清单、示例与进度格式

仅在批量任务中按需选用以下清单。已明确的范围和约定直接沿用，示例问卷仅用于无法从需求和项目确定的关键决策。

1. Check the selected Java types and their directly relevant contracts.

2. **Read related documentation**:
   - README.md files
   - API documentation
   - Architecture documentation
   - Business requirements documents (if available)

3. **Understand the context**:
   - What does each class do?
   - What is the purpose of each method?
   - What do fields represent?
   - How do components interact with each other?

4. **Identify patterns**:
   - Naming conventions used in the project
   - Existing comment styles (if any)
   - Architecture patterns (MVC, DDD, etc.)
   - Framework usage (Spring, MyBatis, etc.)

**Output**: A summary of your understanding of the codebase, including:
- Project structure overview
- Key components identified
- Architecture patterns detected
- Existing documentation status

#### Step 2: Confirm Component Types

Use the following checklist only when the requested scope is ambiguous.

Optional scope checklist

```
请确认需要进行代码注释的分类（可多选）：
- [ ] Controller（控制器）
- [ ] Service（服务接口）
- [ ] ServiceImpl（服务实现）
- [ ] Application Service（应用服务，DDD架构）
- [ ] Domain Service（领域服务，DDD架构）
- [ ] Feign Service Interface（Feign远程服务接口）
- [ ] Mapper（数据访问层）
- [ ] Model（数据模型）
- [ ] Entity（实体类）
- [ ] BO（业务对象）
- [ ] DTO（数据传输对象）
- [ ] VO（视图对象）
- [ ] DAO（数据访问对象）
- [ ] Repository（仓储）
- [ ] Configuration（配置类）
- [ ] Component（组件类）
- [ ] Utility（工具类）
- [ ] Exception（异常类）
- [ ] 其他（请 specify）
```

**Also ask about comment types:**
- [ ] 类注释（Class-level comments）
- [ ] 方法注释（Method-level comments）
- [ ] 属性注释（Field-level comments）


#### Step 3: Create Todo List

For large batches, reuse the task list once the scope is clear.

For each component type selected by the user:

1. **Scan the codebase** to find all matching classes:
   - Use file search to find classes matching the pattern (e.g., `*Controller.java`, `*Service.java`)
   - List all classes that need comments

2. **For each class, identify**:
   - Class name
   - Methods that need comments
   - Fields that need comments

3. **Generate a structured todo list** in the following format:

```markdown
## Todo List: Java Code Comments

### Controller 层
- [ ] UserController
  - [ ] 类注释
  - [ ] createUser() - 方法注释
  - [ ] updateUser() - 方法注释
  - [ ] deleteUser() - 方法注释
  - [ ] userId - 属性注释

### Service 层
- [ ] UserService
  - [ ] 类注释
  - [ ] findUserById() - 方法注释
  - [ ] saveUser() - 方法注释

### ServiceImpl 层
- [ ] UserServiceImpl
  - [ ] 类注释
  - [ ] findUserById() - 方法注释
  - [ ] saveUser() - 方法注释

### Mapper 层
- [ ] UserMapper
  - [ ] 类注释
  - [ ] selectById() - 方法注释

### Model/Entity 层
- [ ] User
  - [ ] 类注释
  - [ ] id - 属性注释
  - [ ] username - 属性注释
  - [ ] email - 属性注释
```

**Important**:
- Organize by component type
- List all classes that match the selected types
- Include all methods and fields that need comments
- Use checkboxes for tracking progress

#### Step 4: Execute Commenting Work

按组件核对类、方法和字段注释，批量任务复用现有进度记录。

**Order of execution:**
1. **Class-level comments** (类注释) - First
2. **Method-level comments** (方法注释) - Second
3. **Field-level comments** (属性注释) - Third

**For each item in the todo list:**

1. **Process one class at a time**:
   - Start with class-level comment
   - Then process all methods in that class
   - Finally process all fields in that class
   - Update the todo list after completing each class

2. **Class-level comment format** (Standard JavaDoc):
   ```java
   /**
    * [Class description]
    *
    * <p>This class [purpose and responsibility]
    *
    * @author [Author name if available]
    * @since [Version or date if available]
    */
   public class UserController {
   ```

   **Class-level comment format** (Java Coding Standards - strict):
   ```java
   /**
    * <p>[Class description]</p>
    *
    * <p>This class [purpose and responsibility]</p>
    *
    * @author [Author name if available]
    * @since [Version or date if available]
    */
   public class UserController {
   ```

   **Specialized class comment formats** (Java Coding Standards - strict):

   **Application Service:**
   ```java
   /**
    * {服务名称}应用服务
    *
    * <p>{详细描述服务的业务功能、职责和应用场景}</p>
    * <p>主要功能包括:</p>
    * <ul>
    *   <li>{功能点1}</li>
    *   <li>{功能点2}</li>
    *   <li>{功能点3}</li>
    * </ul>
    *
    * @author system
    * @since 2025-01-21
    */
   public class UserApplicationService {
   ```

   **Domain Service:**
   ```java
   /**
    * {服务名称}领域服务
    *
    * <p>{详细描述服务的领域职责和业务逻辑}</p>
    * <p>主要功能包括:</p>
    * <ul>
    *   <li>{功能点1}</li>
    *   <li>{功能点2}</li>
    * </ul>
    *
    * @author system
    * @since 2025-01-21
    */
   public class UserDomainService {
   ```

   **Feign Service Interface:**
   ```java
   /**
    * {服务名称}Feign远程服务接口
    *
    * <p>通过Feign调用{目标服务}的远程接口</p>
    * <p>主要功能:</p>
    * <ul>
    *   <li>{接口功能1}</li>
    *   <li>{接口功能2}</li>
    * </ul>
    *
    * @author system
    * @since 2025-01-21
    */
   public interface UserFeignService {
   ```

3. **Method-level comment format** (Standard JavaDoc):
   ```java
   /**
    * [Method description]
    *
    * @param [paramName] [parameter description]
    * @return [return value description]
    * @throws [ExceptionType] [exception description]
    */
   public UserDTO createUser(@RequestBody UserCreateRequest request) {
   ```

   **Method-level comment format** (Java Coding Standards - strict):
   ```java
   /**
    * <p>[Method description]</p>
    *
    * <p>[Detailed description]</p>
    *
    * @param [paramName] [paramType] [parameter description]
    * @return [returnType] [return value description]
    * @exception [full.package.ExceptionType] [exception description]
    */
   public UserDTO createUser(@RequestBody UserCreateRequest request) {
   ```

4. **Field-level comment format** (Standard JavaDoc):
   ```java
   /**
    * [Field description]
    */
   private Long userId;
   ```

   **Field-level comment format** (Java Coding Standards - strict):
   ```java
   /**
    * <p>[Field description]</p>
    *
    * <p>[Detailed description if needed]</p>
    */
   private Long userId;
   ```

5. **After completing each class**:
   - Update the todo list: mark completed items with `[x]`
   - Show progress to the user
   - Continue to the next class

**Example progress update:**
```markdown
## Progress Update

✅ Completed: UserController
  - [x] 类注释
  - [x] createUser() - 方法注释
  - [x] updateUser() - 方法注释
  - [x] deleteUser() - 方法注释
  - [x] userId - 属性注释

🔄 In Progress: UserService
  - [x] 类注释
  - [ ] findUserById() - 方法注释
  - [ ] saveUser() - 方法注释
```
