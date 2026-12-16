# 数据库脚本目录

v0.1.0 只搭框架，不建库、不访问数据库，所以本目录暂时没有 `.sql` 文件，也不影响启动。

v0.2.0 会在这里加入 `init.sql`，规划的表：

- `sys_department` 部门（机构编码 20700 学生工作处、23100 宝石与艺术设计学院……23800 电子信息与人工智能学院）
- `sys_user` 用户（ADMIN 系统管理员 / COUNSELOR 辅导员）
- `student` 学生库（学号、姓名、照片、班级 + 家庭特殊情况、学业预警、心理关注等级、资助情况）
- `exam_scope` 考核范围
- `exam_task` 考核任务（抽取学生数量、考核时间、参与辅导员）
- `exam_task_counselor` 任务与辅导员关联
- `exam_question` 题目（看图识人：一张照片四个姓名选项）
- `exam_record` 答题记录（含成绩、用时、状态）
- `exam_answer` 答题明细

数据库连接参数见 `src/main/resources/jdbc.properties`（默认 `recognition_db`，root / 123456）。
