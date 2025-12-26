import java.time.LocalDate;
public class LeaveRequestServices {

  public static void applyLeave(int empId,int mgId, LocalDate dol, String reason,LocalDate applyDate){
    int count = DataStore.leaveCount;
    DataStore.leaves[count] = new LeaveRequest(empId,mgId, dol,reason,applyDate);
    count++;
    DataStore.leaveCount = count;
    System.out.println("Sucessfully Applied Leave!!");
  }
  public static void empLeaveStatus(int empId){
    for(int i=0;i<DataStore.leaveCount;i++){

      if(DataStore.leaves[i].getEmpId() == empId){
        System.out.println("--------------------------------------------------");
        System.out.println("Date of Leave: "+DataStore.leaves[i].getDol());
        System.out.println("Apply Date: "+DataStore.leaves[i].getApplyDate());
        System.out.println("Status: "+DataStore.leaves[i].getStatus());
        System.out.println("--------------------------------------------------");
      }
    }
  }
}
