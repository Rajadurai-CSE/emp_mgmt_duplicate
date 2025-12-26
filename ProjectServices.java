public class ProjectServices {

  public static void display(Project project){
    System.out.println("Project ID: " + project.getProjectId());
        System.out.println("Project Name: " + project.getProjectName());
        System.out.println("Description: " + project.getProjectDesc());
        System.out.println("Manager: " + project.getProjectManager());
        System.out.println("Team Lead: " + project.getProjectTL());
        System.out.println("Timeline: " + project.getProjectTimeLine());
        System.out.print("Required Skills: ");
        String[] skills = project.getReqSkills();
        for(int j=0;j<skills.length;j++){
          System.out.println(skills[j]);
        }
  }
  public static void viewProjects(int mgId)
    {
      for(int i=0;i<DataStore.projectCount;i++){
        if(DataStore.projects[i].getProjectManager() == mgId){
          Project project = DataStore.projects[i];
           display(project);
        }
      }
    }

    public static Project searchProject(int pid){
      int project_count = DataStore.projectCount;
      for(int i=0;i<project_count;i++){
        if(DataStore.projects[i].getProjectId() == pid){
          return DataStore.projects[i];
          
        }
      }
      return null;
    }

     public static Project viewProject(int pid){
      int project_count = DataStore.projectCount;
      for(int i=0;i<project_count;i++){
        if(DataStore.projects[i].getProjectId() == pid){
          display(DataStore.projects[i]);
          break;
        }
      }
      return null;
    }

    public static void viewProjectTeamStructure(int pid){
      Project res = searchProject(pid);
      if(res!=null){
        System.out.println("Your Project Manager : "+ res.getProjectManager());
        System.out.println(" ↓↓↓↓↓↓");
        System.out.println("Your Team Leader (Reporting)"+res.getProjectTL());
      }
    }

    public static void updateProjectStatus(int projectId,String newStatus){
      Project p = searchProject(projectId);
      if(p!=null){
        p.setStatus(newStatus);
        System.out.println("Project Status updated successfully!!");
      }
      else{
        System.out.println("Project not found.");
      }

    }

}
