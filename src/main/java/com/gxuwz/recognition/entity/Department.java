package com.gxuwz.recognition.entity;

/**
 * 部门实体：对应试卷表 3-1 学校机构编码列表。
 */
public class Department {

    private Long deptId;
    /** 部门编号（机构编码），如 23800 */
    private String deptCode;
    private String deptName;
    /** 1 党政部门，2 教学部门 */
    private Integer deptType;
    private String remark;

    public Long getDeptId() {
        return deptId;
    }

    public void setDeptId(Long deptId) {
        this.deptId = deptId;
    }

    public String getDeptCode() {
        return deptCode;
    }

    public void setDeptCode(String deptCode) {
        this.deptCode = deptCode;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public Integer getDeptType() {
        return deptType;
    }

    public void setDeptType(Integer deptType) {
        this.deptType = deptType;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
}
