package com.student.assignmentplanner;

public class AssignmentEntity {
    private int assignmentId;
    private String subjectName;
    private String assignmentDesc;
    private String dueTime;
    private String studyLocationPin;
    private String category;

    public AssignmentEntity(int assignmentId, String subjectName, String assignmentDesc, String dueTime, String studyLocationPin, String category) {
        this.assignmentId = assignmentId;
        this.subjectName = subjectName;
        this.assignmentDesc = assignmentDesc;
        this.dueTime = dueTime;
        this.studyLocationPin = studyLocationPin;
        this.category = category;
    }

    public AssignmentEntity(String subjectName, String assignmentDesc, String dueTime, String studyLocationPin, String category) {
        this.subjectName = subjectName;
        this.assignmentDesc = assignmentDesc;
        this.dueTime = dueTime;
        this.studyLocationPin = studyLocationPin;
        this.category = category;
    }

    public int getAssignmentId() { return assignmentId; }
    public String getSubjectName() { return subjectName; }
    public String getAssignmentDesc() { return assignmentDesc; }
    public String getDueTime() { return dueTime; }
    public String getStudyLocationPin() { return studyLocationPin; }
    public String getCategory() { return category; }
}
