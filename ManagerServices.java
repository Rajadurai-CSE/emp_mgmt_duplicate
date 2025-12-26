import java.time.LocalDate;
import java.util.Arrays;

class ManagerServices{

    public void displayAllEmployees(){
            EmployeeServices.displayAllEmployees();
    }
    
    public void createProject(int projectId, String projectName, String projectDesc, int projectManager, int projectTL, LocalDate projectTimeLine, String[] reqSkills, String status)
    {
        Project p = new Project(projectId, projectName, projectDesc,projectManager, projectTL, projectTimeLine, reqSkills, status);
        int project_count = DataStore.projectCount;
        DataStore.projects[project_count] = p;
        project_count++;
        DataStore.projectCount = project_count;

    }

    public void viewProject(int projectId)
    {
        
        ProjectServices.viewProject(projectId);
    
    }

    public void vieweProjects(int mgId)
    {
        ProjectServices.viewProjects(mgId);
    }

    public void assignProject(int empId, int projectId ){
        for(Employee ele: DataStore.employees){
            if(ele.getEmpId() == empId){
                ele.setProjectId(projectId);
            }
        }

    }

    public void searchEmpbySkills(String skill){
        for(Employee ele: DataStore.employees){
            for(String skills:ele.getSkills()){
                if(skills.equals(skill)){
                    EmployeeServices.displayProfile(ele);
                }
            }
        
        }
        }

    public void projectStatus(int projectId){
        Project project = ProjectServices.searchProject(projectId);
        if(project!=null){
            System.out.println(project.getStatus());
        }
        else{
            System.out.println("Project not found");
        }
    }

    public static void updateProjectStatus(int projectId,String newStatus){
        ProjectServices.updateProjectStatus(projectId, newStatus);

    }

   public static void viewAvailableResources(){
        for(Employee ele: DataStore.employees){
            if(ele.getProjectId() == 0){
                EmployeeServices.displayProfile(ele);
            }
        }
    }

    public static LeaveRequest[] LeaveApproval(){
        LeaveRequest[] leaves = new LeaveRequest[0];
        for(LeaveRequest leave:DataStore.leaves){
            if(leave.getStatus().equalsIgnoreCase("pending")){
                leaves = Arrays.copyOf(leaves, leaves.length+1);
                leaves[leaves.length-1] = leave;
            }

        }
        return leaves;
    }
}
    

    
    
