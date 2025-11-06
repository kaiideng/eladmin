# ELADMIN 工作流管理模块

## 功能介绍

ELADMIN 工作流管理模块是一个基于 Spring Boot 和 JPA 的流程引擎，提供以下核心功能：

### 1. 流程设计
- **可视化流程设计**：支持通过节点连线构建审批流程
- **多种节点类型**：开始节点、任务节点、网关节点、结束节点
- **条件分支**：支持基于表达式的条件分支配置
- **并行任务**：支持并行网关配置

### 2. 流程配置
- **表单字段关联**：将流程变量与表单字段动态关联
- **权限绑定**：为流程节点绑定用户、角色或部门权限
- **动态表单**：支持根据流程状态动态显示/隐藏表单字段

### 3. 流程管理
- **版本管理**：支持流程定义的版本控制
- **部署管理**：流程部署、激活、停用操作
- **实例监控**：实时监控流程实例运行状态
- **历史追溯**：完整的流程执行历史记录

### 4. 流程执行
- **任务分配**：自动将任务分配给有权限的用户
- **任务处理**：支持审批、拒绝、转办等操作
- **流转控制**：根据条件自动流转到下一个节点
- **超时处理**：支持任务超时提醒和处理

## 技术架构

### 核心技术
- Spring Boot 2.7.x
- Spring Data JPA
- MySQL 5.7+
- FastJSON 2.x
- Swagger 2.x

### 模块结构

```
eladmin-workflow
├── src/main/java/me/zhengjie/modules/workflow
│   ├── domain          # 实体类
│   ├── repository      # 数据访问层
│   ├── service         # 业务逻辑层
│   ├── service/dto     # 数据传输对象
│   ├── service/mapstruct # 对象映射
│   └── rest           # 控制器
├── src/main/resources
│   ├── application.yml # 配置文件
│   └── sql/init.sql    # 初始化脚本
```

## 快速开始

### 1. 数据库初始化

执行 `src/main/resources/sql/init.sql` 脚本创建工作流相关表结构。

### 2. 配置

在 `application.yml` 中配置工作流参数：

```yaml
workflow:
  engine:
    enabled: true
    async-thread-count: 10
  form:
    supported-types: [input, select, radio, checkbox, textarea, date, datetime, upload]
  permission:
    supported-types: [user, role, dept]
```

### 3. 启动项目

将工作流模块添加到主项目的依赖中，启动主项目即可。

## API 文档

项目启动后，访问 `http://localhost:8000/doc.html` 查看 Swagger API 文档。

## 核心 API

### 流程定义管理

- `GET /api/wfProcessDefinition` - 查询流程定义列表
- `POST /api/wfProcessDefinition` - 创建流程定义
- `PUT /api/wfProcessDefinition` - 更新流程定义
- `DELETE /api/wfProcessDefinition` - 删除流程定义
- `POST /api/wfProcessDefinition/deploy/{id}` - 部署流程
- `POST /api/wfProcessDefinition/activate/{id}` - 激活流程
- `POST /api/wfProcessDefinition/suspend/{id}` - 停用流程

### 流程实例管理

- `GET /api/wfProcessInstance` - 查询流程实例列表
- `POST /api/wfProcessInstance` - 启动流程实例
- `PUT /api/wfProcessInstance/{id}` - 处理流程实例
- `DELETE /api/wfProcessInstance/{id}` - 终止流程实例
- `GET /api/wfProcessInstance/{id}/tasks` - 查询实例任务列表

### 任务管理

- `GET /api/wfTaskInstance` - 查询任务列表
- `PUT /api/wfTaskInstance/{id}` - 处理任务
- `POST /api/wfTaskInstance/{id}/claim` - 认领任务
- `POST /api/wfTaskInstance/{id}/complete` - 完成任务
- `POST /api/wfTaskInstance/{id}/reject` - 拒绝任务

## 流程设计规范

### 节点类型

| 类型       | 描述               |
|------------|--------------------|
| start      | 流程开始节点       |
| task       | 任务节点           |
| gateway    | 网关节点           |
| end        | 流程结束节点       |

### 网关类型

| 类型       | 描述               |
|------------|--------------------|
| exclusive  | 排他网关（条件分支）|
| parallel   | 并行网关（并行任务）|
| inclusive  | 包含网关           |

### 条件表达式

支持 Spring EL 表达式，例如：

- `${amount > 1000}` - 金额大于1000
- `${status == 'approved'}` - 状态为已批准
- `${user.role == 'admin'}` - 用户角色为管理员

## 权限控制

### 权限类型

| 类型       | 描述               |
|------------|--------------------|
| user       | 用户权限           |
| role       | 角色权限           |
| dept       | 部门权限           |

### 操作类型

| 类型       | 描述               |
|------------|--------------------|
| view       | 查看权限           |
| edit       | 编辑权限           |
| approve    | 审批权限           |

## 表单关联

支持将流程变量与表单字段双向关联：

- **输入关联**：将表单字段值映射到流程变量
- **输出关联**：将流程变量值映射到表单字段

## 版本管理

每个流程定义支持多个版本：

- 新建流程时版本号为1
- 更新流程时自动生成新版本
- 可以回滚到任意历史版本
- 只有最新版本可以部署激活

## 实例监控

提供流程实例运行状态的全景监控：

- 实时显示流程当前节点
- 完整的任务执行历史
- 流程变量变化记录
- 执行时间统计

## 常见问题

### 1. 如何设计并行流程？

使用并行网关（parallel）节点，所有输出连线将同时执行。

### 2. 如何实现条件分支？

使用排他网关（exclusive）节点，为每条连线配置条件表达式，只有满足条件的连线会被执行。

### 3. 如何为任务节点分配权限？

在流程设计时，为任务节点绑定用户、角色或部门权限，流程执行时自动将任务分配给符合条件的用户。

### 4. 如何实现表单字段的动态显示？

在表单配置中，根据流程变量或节点状态配置字段的显示/隐藏规则。

## 开发指南

### 扩展点

- `ProcessListener` - 流程监听器扩展
- `TaskListener` - 任务监听器扩展
- `ExpressionHandler` - 表达式处理扩展
- `PermissionHandler` - 权限处理扩展

### 开发流程

1. 创建实体类（domain）
2. 创建数据访问层（repository）
3. 创建业务逻辑层（service）
4. 创建控制器（rest）
5. 配置Swagger API文档
6. 编写单元测试

## 版本历史

- 1.0.0 - 初始化版本，实现基本流程引擎功能
- 1.1.0 - 新增并行网关和条件分支支持
- 1.2.0 - 新增表单关联和权限绑定功能
- 1.3.0 - 新增版本管理和实例监控功能

## 许可证

MIT License

## 作者

zhengjie - me.zhengjie@foxmail.com
