import java.time.LocalDate;
import java.util.*;

class EmployeeServices{

  public static void update(Employee ele, int choice,String val) {
        if (choice == 1)        ele.setEmpName(val);
        if (choice == 2) {    
           String[] skills = ele.getSkills();
           skills = Arrays.copyOf(skills, skills.length+1);
           skills[skills.length - 1] = val;
           ele.setSkills(skills);
          };
        if (choice == 3)    ele.setPassword(val);;
        if (choice == 4) ele.setAccntNumber(val);
    }

    
  
    public static void displayProfile(Employee ele) {
      
        System.out.println("--------------------------------------------------");
        System.out.println("Employee ID  : " + ele.getEmpId());
        System.out.println("Name         : " + ele.getEmpName());

        if(ele.getProjectId()==0){
           System.out.println("You are currently not assigned to any Projects");
        }
        else{
          System.out.println("Project ID   : " + ele.getProjectId());
        }
        
        System.out.println("Skills : ");
        String[] skills = ele.getSkills();
        for(int i=0;i<skills.length;i++){
          System.out.println(skills[i]);
        }
        System.out.println("DOB          : " + ele.getDob());
        System.out.println("Account #  : " + ele.getAccntNumber() );
        System.out.println("--------------------------------------------------");
    }

    public static void displayAllEmployees(){
        for(Employee ele: DataStore.employees){
            EmployeeServices.displayProfile(ele);
        }
    }
    
    

    public static void viewProject(int pid)
    {
      if(pid==0){
        System.out.println("--------------------------------------------------");
           System.out.println("You are currently not assigned to any Projects");
           System.out.println("--------------------------------------------------");
        }
        else{
          System.out.println("--------------------------------------------------");
         System.out.println("Project Details:");
          Project res = ProjectServices.searchProject(pid);
          if(res!=null){
            ProjectServices.display(res);
          }
        }
    
    }

    public static void viewTeamStructure(int pid)
    {
      if(pid==0){
           System.out.println("You are currently not assigned to any Projects");
        }
        else{
         System.out.println("Team Details:");
         ProjectServices.viewProjectTeamStructure(pid);
        }
    
    }


    public static void applyLeave(int empId,int mgId, LocalDate dol, String reason,LocalDate applyDate){
      LeaveRequestServices.applyLeave(empId, mgId, dol, reason, applyDate);
    }

    public static void viewLeaveStatus(int empId,int mgId, LocalDate dol, String reason,LocalDate applyDate){
      LeaveRequestServices.empLeaveStatus(empId);
    }

    public static void timeSheetEntry(int empId,LocalDate date,int workingHours){
      AttendanceService.addWorkingHours(empId,date,workingHours);
    }

    public static void viewTimeSheetEntry(int empId,LocalDate fromDate){
      AttendanceService.viewTimeSheet(empId,fromDate);
    }

   


}
    

    
    
