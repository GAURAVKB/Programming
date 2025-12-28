package dsa.test_lambda;


import java.io.Serializable;

public class ObjectiveSettingDetailDto implements Serializable {

    private long objSettingId;

    private long objId;

    private ObjCategoryDto category;

    private String supervisorComment;

    private EmpObjectiveDto empObjectiveDto;


    public long getObjSettingId() {
        return objSettingId;
    }

    public void setObjSettingId(long objSettingId) {
        this.objSettingId = objSettingId;
    }

    public long getObjId() {
        return objId;
    }

    public void setObjId(long objId) {
        this.objId = objId;
    }

    public ObjCategoryDto getCategoryId() {
        return category;
    }

    public void setCategoryId(ObjCategoryDto categoryId) {
        this.category = categoryId;
    }

    public String getSupervisorComment() {
        return supervisorComment;
    }

    public void setSupervisorComment(String supervisorComment) {
        this.supervisorComment = supervisorComment;
    }

    public EmpObjectiveDto getUpdatedEmpObjective() {
        return empObjectiveDto;
    }

    public void setUpdatedEmpObjective(EmpObjectiveDto updatedEmpObjective) {
        this.empObjectiveDto = updatedEmpObjective;
    }

    @Override
    public String toString() {
        return "ObjectiveSettingDetailDto{" +
                "objSettingId=" + objSettingId +
                ", objId=" + objId +
                ", category=" + category +
                ", supervisorComment='" + supervisorComment + '\'' +
                ", empObjectiveDto=" + empObjectiveDto +
                '}';
    }
}
