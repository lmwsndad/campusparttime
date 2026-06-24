/*
 Navicat Premium Dump SQL

 Source Server         : local
 Source Server Type    : MySQL
 Source Server Version : 80039 (8.0.39)
 Source Host           : localhost:3306
 Source Schema         : campus_parttime

 Target Server Type    : MySQL
 Target Server Version : 80039 (8.0.39)
 File Encoding         : 65001

 Date: 02/12/2025 18:05:10
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for admin
-- ----------------------------
DROP TABLE IF EXISTS `admin`;
CREATE TABLE `admin`  (
  `id` bigint NOT NULL COMMENT '主键id',
  `username` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户名',
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '密码',
  `image` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '头像',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '新增时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_username`(`username` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '管理员表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of admin
-- ----------------------------
INSERT INTO `admin` VALUES (1, 'admin', 'e10adc3949ba59abbe56e057f20f883e', '/uploads/avatars/avatar_1_1764349176281.png', '2025-11-17 16:00:36');

-- ----------------------------
-- Table structure for admission
-- ----------------------------
DROP TABLE IF EXISTS `admission`;
CREATE TABLE `admission`  (
  `id` bigint NOT NULL COMMENT '主键id',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `jianzhimingcheng` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '兼职名称',
  `jianzhifenlei` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '兼职分类',
  `qiyezhanghao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '企业账号',
  `qiyemingcheng` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '企业名称',
  `fuzeren` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '负责人',
  `kaigongriqi` date NOT NULL COMMENT '开工日期',
  `shangbandidian` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '上班地点',
  `xuehao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '账号',
  `xingming` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '姓名',
  `mobile` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '手机号',
  `faburiqi` date NOT NULL COMMENT '发布日期',
  `admission_status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'admitted' COMMENT '录取状态：admitted-已录取, working-工作中, completed-已完成',
  `work_hours` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '工作小时数',
  `performance_rating` int NULL DEFAULT NULL COMMENT '表现评分',
  `work_content` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '工作内容',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注信息',
  `salary` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '薪资待遇',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_xuehao`(`xuehao` ASC) USING BTREE,
  INDEX `idx_qiyezhanghao`(`qiyezhanghao` ASC) USING BTREE,
  INDEX `idx_kaigongriqi`(`kaigongriqi` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '录取信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of admission
-- ----------------------------
INSERT INTO `admission` VALUES (1764609411483, '2025-12-02 01:16:51', '活动现场安保', '促销类', 'company', '创新科技有限责任公司', '王伟', '2025-12-02', '北京', 'student', 'ljj', '18856804583', '2025-12-02', 'completed', '9', 0, '测试', '测试', '100');
INSERT INTO `admission` VALUES (1764610888640, '2025-12-02 01:41:28', '咖啡店吧台助手', '实习类', 'company', '创新科技有限责任公司', '王伟', '2025-12-03', '博学楼', 'student_001', 'lmw', '16666666666', '2025-12-02', 'completed', '8', 0, '做咖啡', '', '200');
INSERT INTO `admission` VALUES (1764664445488, '2025-12-02 16:34:05', '外卖配送员', '接待类', 'company', '创新科技有限责任公司', '王伟', '2025-12-03', '201', 'student', 'ljj', '18856804583', '2025-12-02', 'completed', '9', 0, '', '', '100');

-- ----------------------------
-- Table structure for company
-- ----------------------------
DROP TABLE IF EXISTS `company`;
CREATE TABLE `company`  (
  `id` bigint NOT NULL COMMENT '主键id',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `qiyezhanghao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '企业账号',
  `mima` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '密码',
  `qiyemingcheng` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '企业名称',
  `qiyedizhi` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '企业地址',
  `fuzeren` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '负责人',
  `qiyeyouxiang` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '企业邮箱',
  `lianxishouji` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '联系手机',
  `yingyezhizhao` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '营业执照',
  `sfsh` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '否' COMMENT '是否审核',
  `shhf` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '审核回复',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_qiyezhanghao`(`qiyezhanghao` ASC) USING BTREE,
  UNIQUE INDEX `uk_lianxishouji`(`lianxishouji` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '招聘公司表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of company
-- ----------------------------
INSERT INTO `company` VALUES (1, '2023-10-10 10:00:00', 'company', 'e10adc3949ba59abbe56e057f20f883e', '创新科技有限责任公司', '北京市海淀区中关村软件园1号楼', '王伟', 'contact@innovatech.com', '13000000000', '营业执照编号-XYZ2023', '是', '请输入审核通过的回复内容，例如：企业资质齐全，审核通过');
INSERT INTO `company` VALUES (2, '2023-10-11 09:30:00', 'company2', 'e10adc3949ba59abbe56e057f20f883e', '未来智能科技有限公司', '上海市浦东新区张江高科', '李芳', 'contact@futuretech.cn', '13987654321', '营业执照编号-FUT2023', '是', '待提交审核材料');
INSERT INTO `company` VALUES (3, '2023-10-12 14:15:00', 'tech_corp', 'e10adc3949ba59abbe56e057f20f883e', '云帆数据服务有限公司', '广州市天河区科韵路', '陈志强', 'admin@cloudsail.com', '13711223344', '营业执照编号-CS2023', '否', '待提交审核材料');
INSERT INTO `company` VALUES (4, '2023-10-13 11:20:00', 'data_pro', 'e10adc3949ba59abbe56e057f20f883e', '绿能环保科技有限公司', '深圳市南山区高新园', '王丽娜', 'info@greenenergy.cn', '13866554433', '营业执照编号-GE2023', '否', '待提交审核材料');
INSERT INTO `company` VALUES (5, '2023-10-14 16:40:00', 'smart_sys', 'e10adc3949ba59abbe56e057f20f883e', '智联物流有限公司', '杭州市滨江区网商路', '赵峰', 'contact@smartlog.com', '13955667788', '营业执照编号-SL2023', '是', '待提交审核材料');
INSERT INTO `company` VALUES (6, '2023-10-15 10:05:00', 'med_innovate', 'e10adc3949ba59abbe56e057f20f883e', '康泰医疗科技有限公司', '成都市高新区天府大道', '刘洋', 'office@meditech.com', '13788990011', '营业执照编号-MT2023', '是', '123');
INSERT INTO `company` VALUES (9, '2023-10-18 15:30:00', 'bio_life', 'e10adc3949ba59abbe56e057f20f883e', '生辉生物科技有限公司', '苏州市工业园区', '郑洁', 'office@biolife.cn', '13755667799', '营业执照编号-BIO2023', '是', '不通过');
INSERT INTO `company` VALUES (10, '2023-10-19 11:15:00', 'ecom_pro', 'e10adc3949ba59abbe56e057f20f883e', '速达电商有限公司', '义乌市北苑街道', '黄明', 'info@sudae.com', '13877889900', '营业执照编号-SD2023', '是', '待提交审核材料');
INSERT INTO `company` VALUES (11, '2023-10-20 14:45:00', 'build_smart', 'e10adc3949ba59abbe56e057f20f883e', '智造建筑科技有限公司', '重庆市渝北区金开大道', '何伟', 'contact@buildsmart.cn', '13944556677', '营业执照编号-BS2023', '是', '待提交审核材料');
INSERT INTO `company` VALUES (1995787509415104513, '2025-12-02 17:29:57', 'admin_555', 'e10adc3949ba59abbe56e057f20f883e', 'tx', 'bj', 'lxz', '2895648406@qq.com', '15699996666', '', '否', '待提交审核材料');

-- ----------------------------
-- Table structure for forum_post
-- ----------------------------
DROP TABLE IF EXISTS `forum_post`;
CREATE TABLE `forum_post`  (
  `id` bigint NOT NULL COMMENT '主键id',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '帖子标题',
  `content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '帖子内容',
  `parentid` bigint NULL DEFAULT 0 COMMENT '父节点id',
  `userid` bigint NOT NULL COMMENT '用户id',
  `username` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户名',
  `avatarurl` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '头像',
  `istop` int NULL DEFAULT 0 COMMENT '是否置顶',
  `toptime` datetime NULL DEFAULT NULL COMMENT '置顶时间',
  `view_count` int NULL DEFAULT 0 COMMENT '浏览数',
  `reply_count` int NULL DEFAULT 0 COMMENT '回复数',
  `like_count` int NULL DEFAULT 0 COMMENT '点赞数',
  `post_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'normal' COMMENT '帖子类型：normal-普通, question-提问, experience-经验分享',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_parentid`(`parentid` ASC) USING BTREE,
  INDEX `idx_userid`(`userid` ASC) USING BTREE,
  INDEX `idx_istop_toptime`(`istop` ASC, `toptime` ASC) USING BTREE,
  INDEX `idx_addtime`(`addtime` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '论坛交流表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of forum_post
-- ----------------------------
INSERT INTO `forum_post` VALUES (1, '2023-10-01 09:30:00', '如何高效学习编程？', '最近开始学习Python，感觉进度很慢，有没有大佬分享下经验？', 0, 1001, '张三', 'https://example.com/avatars/user1.jpg', 0, NULL, 125, 18, 32, 'normal');
INSERT INTO `forum_post` VALUES (2, '2023-10-02 10:15:00', '【公告】论坛升级通知', '亲爱的用户：本论坛将于今晚23:00进行系统维护，预计持续2小时...', 0, 1000, '管理员', 'https://example.com/avatars/admin.jpg', 0, NULL, 860, 5, 120, 'normal');
INSERT INTO `forum_post` VALUES (3, '2023-10-03 14:20:00', 'Re: 数据库设计疑问', '关于上一篇帖子提到的多对多关系表设计，是否需要考虑分库分表？', 2, 1002, '李四', 'https://example.com/avatars/user2.jpg', 1, '2025-11-28 23:31:19', 45, 2, 8, 'normal');
INSERT INTO `forum_post` VALUES (4, '2023-10-04 11:10:00', 'AI绘画会取代插画师吗？', '随着Midjourney等工具的普及，传统插画行业是否面临危机？欢迎讨论', 0, 1003, '王五', 'https://example.com/avatars/user3.jpg', 0, NULL, 320, 45, 89, 'normal');
INSERT INTO `forum_post` VALUES (5, '2023-10-05 15:45:00', '【精华】前端性能优化指南', '整理了20种切实可行的优化方案，包含代码示例和监控工具推荐...', 0, 1004, '技术大牛', 'https://example.com/avatars/expert.jpg', 0, '2024-01-01 00:00:00', 1560, 134, 320, 'normal');
INSERT INTO `forum_post` VALUES (8, '2023-10-08 09:00:00', '【活动】编程马拉松报名开启', '48小时极限开发挑战，优胜者可获技术书籍和云服务代金券！', 0, 1000, '活动官', 'https://example.com/avatars/event.jpg', 0, '2023-11-15 18:00:00', 420, 25, 65, 'question');
INSERT INTO `forum_post` VALUES (9, '2023-10-09 14:15:00', 'Docker部署后502错误如何解决？', 'Nginx反向代理配置检查正常，容器日志无异常...', 0, 1007, '周八', 'https://example.com/avatars/user6.jpg', 0, NULL, 20, 3, 4, 'experience');
INSERT INTO `forum_post` VALUES (1764506862327, '2025-11-30 20:47:42', '回复: 【精华】前端性能优化指南', '123', 5, 1764506861429, 'ljj', '', 0, NULL, 0, 0, 0, 'normal');
INSERT INTO `forum_post` VALUES (1764506913332, '2025-11-30 20:48:33', '回复: 【精华】前端性能优化指南', '123555', 5, 1764506913004, '匿名用户', '', 0, NULL, 0, 0, 0, 'normal');
INSERT INTO `forum_post` VALUES (1764506986393, '2025-11-30 20:49:46', '回复: 【精华】前端性能优化指南', '99999', 5, 1764506986381, '匿名用户', '', 0, NULL, 0, 0, 0, 'normal');
INSERT INTO `forum_post` VALUES (1764506998383, '2025-11-30 20:49:58', '回复: 【精华】前端性能优化指南', '999999', 5, 1764506998370, 'ljj', '', 0, NULL, 0, 0, 0, 'normal');
INSERT INTO `forum_post` VALUES (1764507206720, '2025-11-30 20:53:26', '回复: 【精华】前端性能优化指南', '66666', 5, 1764507206403, 'lmw', '', 0, NULL, 0, 0, 0, 'normal');
INSERT INTO `forum_post` VALUES (1764507578700, '2025-11-30 20:59:38', '测试1111', '1234561111', 0, 1764507578633, 'ljj', '', 0, NULL, 0, 1, 0, 'normal');
INSERT INTO `forum_post` VALUES (1764520832200, '2025-12-01 00:40:32', '回复: 【精华】前端性能优化指南', '00000', 5, 1764520832188, 'ljj', '', 0, NULL, 0, 0, 0, 'normal');
INSERT INTO `forum_post` VALUES (1764664853090, '2025-12-02 16:40:53', '回复: 测试1111', '313131131', 1764507578700, 1764664853081, '黄丽', '<null>', 0, NULL, 0, 0, 0, 'normal');
INSERT INTO `forum_post` VALUES (1764664911583, '2025-12-02 16:41:51', 'woshihuangli', '213131311111111', 0, 1764664911275, '黄丽', '<null>', 0, NULL, 0, 0, 0, 'normal');

-- ----------------------------
-- Table structure for interview
-- ----------------------------
DROP TABLE IF EXISTS `interview`;
CREATE TABLE `interview`  (
  `id` bigint NOT NULL COMMENT '主键id',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `jianzhimingcheng` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '兼职名称',
  `jianzhifengmian` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '兼职封面',
  `jianzhifenlei` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '兼职分类',
  `qiyezhanghao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '企业账号',
  `qiyemingcheng` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '企业名称',
  `fuzeren` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '负责人',
  `mianshiriqi` date NOT NULL COMMENT '面试日期',
  `mianshishijian` time NOT NULL COMMENT '面试时间',
  `leixing` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '线下' COMMENT '类型',
  `mianshididian` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '面试地点',
  `xuehao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '账号',
  `xingming` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '姓名',
  `mobile` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '手机号',
  `mianshibeizhu` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '面试备注',
  `caozuoriqi` date NOT NULL COMMENT '操作日期',
  `shhf` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '回复内容',
  `interview_status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'scheduled' COMMENT '面试状态：scheduled-已安排, completed-已完成, cancelled-已取消',
  `student_feedback` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '学生反馈',
  `application_id` bigint NULL DEFAULT NULL COMMENT '申请记录ID',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_xuehao`(`xuehao` ASC) USING BTREE,
  INDEX `idx_qiyezhanghao`(`qiyezhanghao` ASC) USING BTREE,
  INDEX `idx_mianshiriqi`(`mianshiriqi` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '面试通知表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of interview
-- ----------------------------
INSERT INTO `interview` VALUES (1764607743853477, '2025-12-02 00:49:04', '活动现场安保', NULL, '促销类', 'company', '创新科技有限责任公司', '王伟', '2025-12-02', '00:49:04', '线下', '慎思楼', 'student', 'ljj', '18856804583', '准备好材料', '2025-12-02', NULL, 'scheduled', NULL, NULL);
INSERT INTO `interview` VALUES (1764610086700775, '2025-12-02 01:28:07', '咖啡店吧台助手', NULL, '实习类', 'company', '创新科技有限责任公司', '王伟', '2025-12-02', '01:28:07', '线下', 'shanghia', 'student_001', 'lmw', '16666666666', '', '2025-12-02', NULL, 'completed', NULL, NULL);
INSERT INTO `interview` VALUES (1764610962746087, '2025-12-02 01:42:43', '咖啡店吧台助手', NULL, '实习类', 'company', '创新科技有限责任公司', '王伟', '2025-12-02', '01:42:43', '线下', '111', 'student_001', 'lmw', '16666666666', '', '2025-12-02', NULL, 'completed', NULL, NULL);
INSERT INTO `interview` VALUES (1764614023107049, '2025-12-02 02:33:43', '活动现场安保', NULL, '促销类', 'company', '创新科技有限责任公司', '王伟', '2025-12-03', '02:33:43', '线下', '1', 'student', 'ljj', '18856804583', '1', '2025-12-02', NULL, 'scheduled', NULL, 1764607659483);
INSERT INTO `interview` VALUES (1764664385771681, '2025-12-02 16:33:06', '外卖配送员', NULL, '接待类', 'company', '创新科技有限责任公司', '王伟', '2025-12-03', '16:33:06', '线下', '201', 'student', 'ljj', '18856804583', 'zidaidianpingche', '2025-12-02', NULL, 'completed', NULL, 1764664296718);

-- ----------------------------
-- Table structure for job
-- ----------------------------
DROP TABLE IF EXISTS `job`;
CREATE TABLE `job`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `jianzhimingcheng` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '兼职名称',
  `jianzhifengmian` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '兼职封面',
  `jianzhifenlei` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '兼职分类',
  `xueliyaoqiu` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '学历要求',
  `zhaopinrenshu` int NULL DEFAULT 1 COMMENT '招聘人数',
  `zhize` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '职责',
  `jianzhidizhi` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '兼职地址',
  `xinchoudaiyu` double NULL DEFAULT 0 COMMENT '薪酬待遇',
  `zhiweiyaoqiu` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '职位要求',
  `qiyezhanghao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '企业账号',
  `faburiqi` date NOT NULL COMMENT '发布日期',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'active' COMMENT '状态：active-活跃, closed-已关闭',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_jianzhifenlei`(`jianzhifenlei` ASC) USING BTREE,
  INDEX `idx_qiyezhanghao`(`qiyezhanghao` ASC) USING BTREE,
  INDEX `idx_faburiqi`(`faburiqi` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 12 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '兼职招聘信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of job
-- ----------------------------
INSERT INTO `job` VALUES (1, '小学数学家教', '暂无封面', '家教类', '本科', 2, '负责小学生数学辅导，培养解题思维', '北京市海淀区', 200, '数学相关专业，有教学经验', 'company', '2023-10-01', '2025-11-28 16:42:53', 'closed');
INSERT INTO `job` VALUES (2, '商场促销员', '促销活动图.jpg', '接待类', '高中', 3, '商品介绍、试吃活动组织、客户接待', '上海市浦东新区', 150, '性格开朗，沟通能力强', 'company', '2023-10-02', '2025-11-28 16:42:53', 'closed');
INSERT INTO `job` VALUES (3, '外卖配送员', '电动车配送图.png', '接待类', '无要求', 5, '负责区域内外卖订单配送', '广州市天河区', 300, '自备电动车，熟悉道路', 'company', '2023-10-03', '2025-11-28 16:42:53', 'active');
INSERT INTO `job` VALUES (4, '展会翻译助手', '展会现场.jpg', '实习类', '硕士', 1, '协助外商沟通与资料翻译', '深圳市福田区', 500, '英语专业八级', 'company', '2023-10-05', '2025-11-28 16:42:53', 'closed');
INSERT INTO `job` VALUES (5, '短视频拍摄演员', '拍摄花絮.mp4', '设计类', '研究生', 2, '参与短视频剧情拍摄与剪辑', '杭州市西湖区', 300, '形象气质佳，有表演欲', 'company', '2023-10-06', '2025-11-28 16:42:53', 'active');
INSERT INTO `job` VALUES (7, '网页设计实习生', '设计案例.png', '实习类', '本科', 1, '协助完成网页界面设计与切图', '武汉市洪山区', 120, '精通PS/AI，了解前端开发', 'company', '2023-10-08', '2025-11-28 16:42:53', 'active');
INSERT INTO `job` VALUES (8, '活动现场安保', '安保工作图.jpg', '促销类', '无要求', 6, '维持活动现场秩序与安全', '重庆市渝中区', 180, '责任心强，退伍军人优先', 'company', '2023-10-10', '2025-11-28 16:42:53', 'active');
INSERT INTO `job` VALUES (9, '咖啡店吧台助手', '咖啡制作.jpg', '实习类', '高中', 2, '饮品制作、订单处理、卫生维护', '西安市雁塔区', 100, '热爱咖啡文化，学习能力强', 'company', '2023-10-12', '2025-11-28 16:42:53', 'active');
INSERT INTO `job` VALUES (11, '1111', '', '市场类', '专科', 3, '1111111111111111111', '111', 111, '111111111111111111111', 'company', '2025-12-01', '2025-12-02 02:48:20', 'active');

-- ----------------------------
-- Table structure for job_application
-- ----------------------------
DROP TABLE IF EXISTS `job_application`;
CREATE TABLE `job_application`  (
  `id` bigint NOT NULL COMMENT '主键id',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `jianzhimingcheng` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '兼职名称',
  `jianzhifengmian` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '兼职封面',
  `jianzhifenlei` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '兼职分类',
  `qiyezhanghao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '企业账号',
  `xuehao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '学生账号',
  `jianlifujian` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '简历附件',
  `toudibeizhu` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '投递备注',
  `toudiriqi` date NOT NULL COMMENT '投递日期',
  `sfsh` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '审核回复',
  `application_status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'pending' COMMENT '申请状态：pending-待处理, reviewed-已查看, rejected-已拒绝, accepted-已接受',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_job_student`(`jianzhimingcheng` ASC, `xuehao` ASC) USING BTREE COMMENT '同一职位同一学生只能投递一次',
  INDEX `idx_xuehao`(`xuehao` ASC) USING BTREE,
  INDEX `idx_qiyezhanghao`(`qiyezhanghao` ASC) USING BTREE,
  INDEX `idx_toudiriqi`(`toudiriqi` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '投递信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of job_application
-- ----------------------------
INSERT INTO `job_application` VALUES (1764607507048, '2025-12-02 00:45:07', '咖啡店吧台助手', '咖啡制作.jpg', '实习类', 'company', 'student', NULL, NULL, '2025-12-02', '否', NULL, 'rejected');
INSERT INTO `job_application` VALUES (1764607659483, '2025-12-02 00:47:39', '活动现场安保', '安保工作图.jpg', '促销类', 'company', 'student', NULL, NULL, '2025-12-02', '是', NULL, 'reviewed');
INSERT INTO `job_application` VALUES (1764607662988, '2025-12-02 00:47:42', '网页设计实习生', '设计案例.png', '实习类', 'company', 'student', NULL, NULL, '2025-12-02', '是', NULL, 'reviewed');
INSERT INTO `job_application` VALUES (1764610045901, '2025-12-02 01:27:25', '咖啡店吧台助手', '咖啡制作.jpg', '实习类', 'company', 'student_001', NULL, NULL, '2025-12-02', '是', NULL, 'accepted');
INSERT INTO `job_application` VALUES (1764664296718, '2025-12-02 16:31:36', '外卖配送员', '电动车配送图.png', '接待类', 'company', 'student', NULL, NULL, '2025-12-02', '是', NULL, 'accepted');
INSERT INTO `job_application` VALUES (1764664870217, '2025-12-02 16:41:10', '1111', '', '市场类', 'company', 'student_001', NULL, NULL, '2025-12-02', '待审核', NULL, 'pending');

-- ----------------------------
-- Table structure for job_category
-- ----------------------------
DROP TABLE IF EXISTS `job_category`;
CREATE TABLE `job_category`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `addtime` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  `jianzhifenlei` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '兼职分类',
  `image` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '图片',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_jianzhifenlei`(`jianzhifenlei` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '兼职分类表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of job_category
-- ----------------------------
INSERT INTO `job_category` VALUES (2, '2025-11-17 16:00:36', '设计类', NULL);
INSERT INTO `job_category` VALUES (3, '2025-11-17 16:00:36', '接待类', NULL);
INSERT INTO `job_category` VALUES (4, '2025-11-17 16:00:36', '家教类', NULL);
INSERT INTO `job_category` VALUES (5, '2025-11-17 16:00:36', '促销类', NULL);
INSERT INTO `job_category` VALUES (6, '2025-11-17 16:00:36', '实习类', NULL);

-- ----------------------------
-- Table structure for message_board
-- ----------------------------
DROP TABLE IF EXISTS `message_board`;
CREATE TABLE `message_board`  (
  `id` bigint NOT NULL COMMENT '主键id',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `userid` bigint NOT NULL COMMENT '留言人id',
  `username` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户名',
  `content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '留言内容',
  `reply` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '回复内容',
  `reply_time` datetime NULL DEFAULT NULL COMMENT '回复时间',
  `message_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'suggestion' COMMENT '留言类型：suggestion-建议, question-问题, complaint-投诉',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'pending' COMMENT '状态：pending-待回复, replied-已回复',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_userid`(`userid` ASC) USING BTREE,
  INDEX `idx_status`(`status` ASC) USING BTREE,
  INDEX `idx_addtime`(`addtime` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '留言板表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of message_board
-- ----------------------------
INSERT INTO `message_board` VALUES (2, '2025-11-30 00:32:17', 1, 'admin', 'Hello, this is the second message.', 'Reply to the second message.', NULL, 'question', 'pending');
INSERT INTO `message_board` VALUES (10, '2025-11-30 00:32:17', 10, 'user10', 'Tenth and final message for now.', 'Reply to tenth message.', NULL, 'complaint', 'replied');
INSERT INTO `message_board` VALUES (1764520517917, '2025-12-01 00:39:57', 13, 'ljj', '00000000000', '管理员:00000', '2025-12-01 09:09:01', 'suggestion', 'replied');
INSERT INTO `message_board` VALUES (1764664194792, '2025-12-02 16:37:39', 13, 'ljj', '我是李学智111111', '管理员:haode ', '2025-12-02 16:38:42', 'suggestion', 'replied');

-- ----------------------------
-- Table structure for news
-- ----------------------------
DROP TABLE IF EXISTS `news`;
CREATE TABLE `news`  (
  `id` bigint NOT NULL COMMENT '主键id',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '标题',
  `introduction` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '简介',
  `typename` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '分类名称',
  `name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '发布人',
  `headportrait` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '头像',
  `clicknum` int NULL DEFAULT 0 COMMENT '点击次数',
  `clicktime` datetime NULL DEFAULT NULL COMMENT '最近点击时间',
  `thumbsupnum` int NULL DEFAULT 0 COMMENT '赞',
  `crazilynum` int NULL DEFAULT 0 COMMENT '踩',
  `storeupnum` int NULL DEFAULT 0 COMMENT '收藏数',
  `picture` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '图片',
  `content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '内容',
  `news_status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'published' COMMENT '状态：draft-草稿, published-已发布',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_typename`(`typename` ASC) USING BTREE,
  INDEX `idx_addtime`(`addtime` ASC) USING BTREE,
  INDEX `idx_clicknum`(`clicknum` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '招聘资讯表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of news
-- ----------------------------
INSERT INTO `news` VALUES (1, '2023-10-01 08:00:00', 'AI技术取得重大突破', '研究人员在深度学习模型优化领域实现关键进展，推理效率提升50%', '行业动态', '张伟', 'https://example.com/avatars/ai_researcher.jpg', 158, '2025-12-01 00:57:23', 48, 20, 33, 'https://example.com/news/ai_breakthrough.jpg', '近日，某实验室研发的新型AI模型在自然语言处理任务中表现出色...', 'published');
INSERT INTO `news` VALUES (2, '2023-10-02 09:15:00', '世界杯预选赛中国队3-1胜韩国', '武磊梅开二度，韦世豪世界波锁定胜局', '就业政策', '李娜', 'https://example.com/avatars/sports_reporter.jpg', 89, '2025-12-01 01:36:53', 30, 15, 10, 'https://example.com/news/china_vs_korea.jpg', '在昨晚的世预赛关键战中，中国队主场展现强大攻势...', 'published');
INSERT INTO `news` VALUES (3, '2023-10-03 14:30:00', '新晋导演《幻城》斩获国际大奖', '首部作品即获戛纳电影节最佳编剧奖', '娱乐', '王芳', 'https://example.com/avatars/film_director.jpg', 210, '2023-10-03 16:45:00', 120, 45, 60, 'https://example.com/news/fantasy_city.jpg', '青年导演陈陌凭借处女作《幻城》在国际影坛引发关注...', 'published');
INSERT INTO `news` VALUES (4, '2023-10-04 10:00:00', '央行宣布降准0.25个百分点', '释放长期资金约5000亿元支持实体经济', '财经', '刘洋', 'https://example.com/avatars/finance_expert.jpg', 60, NULL, 25, 8, 12, 'https://example.com/news/pbc_policy.jpg', '中国人民银行今日上午发布消息，决定于2023年10月15日下调...', 'published');
INSERT INTO `news` VALUES (5, '2023-10-05 11:20:00', '新型抗癌药物进入临床三期', '针对肺癌的靶向药展现显著疗效', '健康', '赵静', 'https://example.com/avatars/medical_researcher.jpg', 96, '2025-12-01 01:02:44', 40, 18, 22, 'https://example.com/news/cancer_drug.jpg', '某生物制药公司研发的EGFR抑制剂在中期试验中取得突破性进展...', 'published');
INSERT INTO `news` VALUES (6, '2023-10-06 13:00:00', '教育部推出“智慧课堂”新标准', '要求2025年前所有学校完成数字化改造', '教育', '陈磊', 'https://example.com/avatars/education_official.jpg', 33, '2025-12-01 01:36:48', 5, 2, 8, 'https://example.com/news/smart_classroom.jpg', '教育部近日发布《数字化教学环境建设指南》...', 'published');
INSERT INTO `news` VALUES (7, '2023-10-07 15:30:00', '新能源车企发布固态电池技术', '续航突破1000公里，10分钟充满电', '汽车', '黄鹏', 'https://example.com/avatars/auto_engineer.jpg', 181, '2025-12-01 01:02:38', 75, 32, 40, 'https://example.com/news/solid_battery.jpg', '某新能源车企在技术发布会上展示了新一代固态电池方案...', 'published');
INSERT INTO `news` VALUES (8, '2023-10-08 16:45:00', '《幻世启示录》全球同步上线', '开放世界RPG首日下载量破500万', '游戏', '周杰', 'https://example.com/avatars/game_developer.jpg', 321, '2025-12-01 01:02:34', 210, 89, 150, 'https://example.com/news/fantasy_world.jpg', '由国内工作室研发的跨平台游戏《幻世启示录》今日全球同步发售...', 'published');
INSERT INTO `news` VALUES (9, '2023-10-09 09:45:00', '敦煌莫高窟推出VR游览项目', '数字技术还原壁画历史场景', '旅游', '吴婷', 'https://example.com/avatars/tour_guide.jpg', 59, '2025-12-01 01:04:20', 15, 6, 9, 'https://example.com/news/dunhuang_vr.jpg', '敦煌研究院联合科技公司打造的虚拟现实游览系统正式上线...', 'published');
INSERT INTO `news` VALUES (10, '2023-10-10 12:00:00', '米其林发布新版餐饮指南', '上海新增3家二星餐厅', '美食', '郑浩', 'https://example.com/avatars/food_critic.jpg', 109, '2025-12-02 16:40:22', 41, 12, 18, 'https://example.com/news/michelin_guide.jpg', '2024版《米其林指南上海版》今日发布，本地餐饮再获国际认可...', 'published');

-- ----------------------------
-- Table structure for news_category
-- ----------------------------
DROP TABLE IF EXISTS `news_category`;
CREATE TABLE `news_category`  (
  `id` bigint NOT NULL COMMENT '主键id',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `typename` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '分类名称',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_typename`(`typename` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '招聘资讯分类表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of news_category
-- ----------------------------
INSERT INTO `news_category` VALUES (2024010100000000008, '2025-11-17 16:00:36', '行业动态');
INSERT INTO `news_category` VALUES (2024010100000000009, '2025-11-17 16:00:36', '求职技巧');
INSERT INTO `news_category` VALUES (2024010100000000010, '2025-11-17 16:00:36', '就业政策');
INSERT INTO `news_category` VALUES (2024010100000000011, '2025-11-17 16:00:36', '校园招聘');

-- ----------------------------
-- Table structure for student
-- ----------------------------
DROP TABLE IF EXISTS `student`;
CREATE TABLE `student`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `xuehao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '账号',
  `mima` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '密码',
  `xingming` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '姓名',
  `xingbie` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '性别',
  `xueli` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '学历',
  `xuexiao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '巢湖学院' COMMENT '学校',
  `touxiang` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '头像',
  `mobile` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '手机号',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_xuehao`(`xuehao` ASC) USING BTREE,
  UNIQUE INDEX `uk_mobile`(`mobile` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 25 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '学生信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of student
-- ----------------------------
INSERT INTO `student` VALUES (7, '2025-11-28 09:10:00', 'student_008', 'e10adc3949ba59abbe56e057f20f883e', '刘洋', '男', '本科', '巢湖学院', '<null>', '13855555555');
INSERT INTO `student` VALUES (9, '2025-11-28 14:25:30', 'student_010', 'e10adc3949ba59abbe56e057f20f883e', '周杰', '男', '硕士', '巢湖学院', '<null>', '13522222222');
INSERT INTO `student` VALUES (10, '2025-11-28 16:00:20', 'student_011', 'e10adc3949ba59abbe56e057f20f883e', '吴婷', '女', '本科', '巢湖学院', '<null>', '14788888888');
INSERT INTO `student` VALUES (11, '2025-11-28 17:35:50', 'student_012', 'e10adc3949ba59abbe56e057f20f883e', '徐磊', '男', '博士', '巢湖学院', '<null>', '16588888888');
INSERT INTO `student` VALUES (12, '2025-11-28 00:06:40', 'student_001', 'e10adc3949ba59abbe56e057f20f883e', 'lmw', '', '本科', '巢湖学院', NULL, '16666666666');
INSERT INTO `student` VALUES (13, '2025-11-28 00:32:44', 'student', 'e10adc3949ba59abbe56e057f20f883e', 'ljj', '', '本科', '巢湖学院', NULL, '18856804583');

-- ----------------------------
-- Table structure for user_operation
-- ----------------------------
DROP TABLE IF EXISTS `user_operation`;
CREATE TABLE `user_operation`  (
  `id` bigint NOT NULL COMMENT '主键id',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `user_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户类型：student-学生, company-企业, admin-管理员',
  `target_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '目标类型：news-资讯, post-帖子',
  `target_id` bigint NOT NULL COMMENT '目标ID',
  `operation_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '操作类型：like-点赞, collect-收藏',
  `operation_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '操作时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_user_operation`(`user_id` ASC, `target_type` ASC, `target_id` ASC, `operation_type` ASC) USING BTREE,
  INDEX `idx_target`(`target_type` ASC, `target_id` ASC) USING BTREE,
  INDEX `idx_user`(`user_id` ASC, `user_type` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户操作记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_operation
-- ----------------------------
INSERT INTO `user_operation` VALUES (1764664773382461, 13, 'student', 'news', 10, 'like', '2025-12-02 16:39:33');
INSERT INTO `user_operation` VALUES (1764664798793353, 12, 'student', 'news', 10, 'like', '2025-12-02 16:39:59');
INSERT INTO `user_operation` VALUES (1764664825078047, 8, 'student', 'news', 10, 'like', '2025-12-02 16:40:25');

SET FOREIGN_KEY_CHECKS = 1;
