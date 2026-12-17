package com.gxuwz.recognition.entity;

/**
 * 用户实体：系统管理员与辅导员共用一张表，靠 role 字段区分角色。
 */
public class User {

    /** 主键 */
    private Long userId;
    /** 登录账号（管理员 admin，辅导员用工号） */
    private String account;
    /** 姓名 */
    private String userName;
    /** 密码散列值，不对外展示 */
    private String password;
    /** 角色：ADMIN / COUNSELOR */
    private String role;
    /** 所属部门编号 */
    private Long deptId;
    /** 所属部门名称（联表查询得到，方便页面展示） */
    private String deptName;
    /** 手机号 */
    private String phone;
    /** 状态：1 启用，0 停用 */
    private Integer status;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Long getDeptId() {
        return deptId;
    }

    public void setDeptId(Long deptId) {
        this.deptId = deptId;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    /** 角色中文名，页面上直接调用 */
    public String getRoleName() {
        return "ADMIN".equals(role) ? "系统管理员" : ("COUNSELOR".equals(role) ? "辅导员" : "未知角色");
    }
}
