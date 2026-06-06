# CLAUDE.md

## 项目简介
任务管理 Web 应用，基于 Spring Boot 3.5 + Java 17 + MySQL 8.x + MyBatis-Plus 3.5.x。

## 技术栈基线（不允许擅自升级）
- JDK: 17
- Spring Boot: 3.5.x（不可降回 2.x）
- Maven: 3.6.3（由 enforcer 强制）

## 快速导航
| 你想做什么 | 去哪里看 |
|-----------|---------|
| 了解系统架构 | docs/architecture/overview.md |
| 了解编码规范 | docs/conventions/README.md |
| 了解当前任务 | docs/plans/current-sprint.md |

## 硬性规则
1. 依赖方向：domain → config → mapper → service → controller
2. 禁止 System.out / printStackTrace，统一 SLF4J 结构化日志
3. 单文件 ≤ 300 行；单方法 ≤ 50 行
4. 新功能必须有 JUnit 5 测试，覆盖率 ≥ 80%
5. HTTP 调用使用统一的 ApiClient（构造器注入）
6. 禁止字段级 @Autowired，使用 @RequiredArgsConstructor
7. DTO 用 Lombok @Data，Entity 用 MyBatis-Plus @TableName
8. 禁止使用 javax.* 包，Spring Boot 3.x 统一使用 jakarta.*

## 提交规范
- feat: 新功能
- fix: 修复
- refactor: 重构
- docs: 文档
- test: 测试