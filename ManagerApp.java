import java.time.LocalDate;
import java.util.Scanner;

public class ManagerApp {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    RandomSeed.genRandom();
    System.out.println("Manager Services");
    char ch ='y';
    while(ch=='y'){
      System.out.println("1. Login with your credentials");
      int input_ = sc.nextInt();
      if(input_ == 1){
        Manager curr_mg = null;
        System.out.println("Enter ManagerID:");
        int mgId = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Password:");
        String passwd = sc.nextLine();
        boolean login = false;
        for(int i=0;i<DataStore.empCount;i++){
          if(DataStore.managers[i].getMgId() == mgId && DataStore.managers[i].getPasswd().equals(passwd)){
            curr_mg = DataStore.managers[i];
            login = true;
          }
        }
        if(login == false){
          System.out.println("Invalid Credentials. Try Again!!");
          break;
        }
        else{
          System.out.println("Welcome "+mgId);
          System.out.println("Services:");
          int option = 0;
          sc.nextLine();
          while(option!=8){
            System.out.println("1.Create New Project  2.View Managed Projects 3. View Project Status 4.Update Project Status 5.View All Employees 6.View Available Resources 7.Search Emp by Skill 8.Assign Emp to Project 9. Manage Leaves 10.Logout");

            System.out.println("Enter option");
            
            option = sc.nextInt();
            sc.nextLine();

            if(option == 10){
              System.out.println("Logging out!!");
              break;
            }
            else if(option == 1){
              System.out.println("--------------------------------------------------");
              EmployeeServices.displayProfile(curr_emp);
              System.out.println("Enter 1.Change Name 2.Add Skills 3.Change Password 4.Change Bank Account Number");
              int choice = sc.nextInt();
              sc.nextLine();
              System.out.println("Enter Value:");
              String val = sc.nextLine();
              EmployeeServices.update(curr_emp, choice, val);
              System.out.println("Updated Successfully");
              EmployeeServices.displayProfile(curr_emp);
              System.out.println("--------------------------------------------------");
              System.out.println("Returning to main menu.");
            }

            else if(option == 2){
              System.out.println("--------------------------------------------------");
              System.out.println("Enter of date of leave");
              System.out.println("Enter day of month");
              int day = sc.nextInt();
              System.out.println("Enter Month");
              int mon = sc.nextInt();
              System.out.println("Enter Year");
              int year = sc.nextInt();
              sc.nextLine();
              System.out.println("Enter Reason");
              String reason = sc.nextLine();
              EmployeeServices.applyLeave(empId, curr_emp.getMgId(), LocalDate.of(year,mon,day), reason, LocalDate.now());
              System.out.println("--------------------------------------------------");
            }

            else if(option == 3){
              LeaveRequestServices.empLeaveStatus(empId);
            }
            else if(option ==4){
              EmployeeServices.viewProject(curr_emp.getProjectId());
            }

            else if(option ==5){
              System.out.println("Enter Working Hours");
              int workingHours = sc.nextInt();
              EmployeeServices.timeSheetEntry(empId, LocalDate.now(), workingHours);
            }

            else if(option == 6){
              EmployeeServices.viewTeamStructure(curr_emp.getProjectId());
            }
            else if(option == 7){
              System.out.println("Enter From Date:");
              System.out.println("Enter day of month");
              int day = sc.nextInt();
              System.out.println("Enter month");
              int month = sc.nextInt();
              System.out.println("Enter year");
              int year = sc.nextInt();
              sc.nextLine();
              EmployeeServices.viewTimeSheetEntry(empId, LocalDate.of(year, month, day));
            }
            else{
              System.out.println("Invalid Option");
              System.out.println("Try Again!!");
            }
          }
        }

      } 
      else if(input_ == 2){
        System.out.println("Enter your Employee Id");
        int empId = sc.nextInt();
        boolean empIdFound = false;
        sc.nextLine();
        for(int i=0;i<DataStore.empCount;i++){
          if(DataStore.employees[i].getEmpId() == empId){
            empIdFound = true;
            Employee emp = DataStore.employees[i];
            if(emp.getAccntRegistered() == false){
              System.out.println("Enter your secret");
              String secret = sc.nextLine();
              if(secret.equals(emp.getSecret())){
                System.out.println("Enter new password");
                String passwd = sc.nextLine();
                emp.setPassword(passwd);
                emp.setAccntRegistered(true);
                System.out.println("Success!! You have been successfully registered");
              }
              else{
                System.out.println("Incorrect Secret!!");
                System.out.println("Try Again");
              }
            }
            else{
                System.out.println("Account already registered.");
              }
          }
        }

        if(empIdFound == false){
          System.out.println("User not found!!");
        }
        
      }
      else{
        break;
      }
    }

  }
}
