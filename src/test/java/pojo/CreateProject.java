package pojo;

public class CreateProject {

    private String createdBy;
    private String projectName;
    private String status;
    private int teamSize;

    public CreateProject(String createdBy, String projectName, String status, int i) {
        this.createdBy = createdBy;
        this.projectName = projectName;
        this.status = status;
        this.teamSize = i;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public String getProjectName() {
        return projectName;
    }

    public String getStatus() {
        return status;
    }

    public int getTeamSize() {
        return teamSize;
    }

	
	
}


