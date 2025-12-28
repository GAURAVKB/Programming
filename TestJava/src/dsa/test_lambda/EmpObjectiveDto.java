package dsa.test_lambda;


import java.io.Serializable;
import java.util.Date;

public class EmpObjectiveDto implements Serializable {

    private Date startDate;

    private String description;

    private String performanceMeasure;

    private String scoreCardArea;

    private String department;

    private String keyObjective;

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPerformanceMeasure() {
        return performanceMeasure;
    }

    public void setPerformanceMeasure(String performanceMeasure) {
        this.performanceMeasure = performanceMeasure;
    }

    public String getScoreCardArea() {
        return scoreCardArea;
    }

    public void setScoreCardArea(String scoreCardArea) {
        this.scoreCardArea = scoreCardArea;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getKeyObjective() {
        return keyObjective;
    }

    public void setKeyObjective(String keyObjective) {
        this.keyObjective = keyObjective;
    }

    @Override
    public String toString() {
        return "EmpObjectiveDto{" +
                "startDate=" + startDate +
                ", description='" + description + '\'' +
                ", performanceMeasure='" + performanceMeasure + '\'' +
                ", scoreCardArea='" + scoreCardArea + '\'' +
                ", department='" + department + '\'' +
                ", keyObjective='" + keyObjective + '\'' +
                '}';
    }
}
