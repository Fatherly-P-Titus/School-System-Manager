package SchoolManager;

import static java.lang.System.out;
import java.util.*;

	
public class AdminCentral {
    
    ADMIN admin;
    
    Crypter crypter;
    SystemFileOps sfo;
    Logger logger;
    
    AuthGenerator auth_generator;
    
    Validator validator;
    
    RepoManager rpm;
    StaffManager umv;
    StudentRepoManager srm;
    
    Scanner sc;
    
    
    public AdminCentral(){
        
        admin = new ADMIN();
        
        
        sc = new Scanner(System.in);
        
        this.crypter = admin.getSystemCrypter();
        this.logger = admin.getSystemLogger();

        this.sfo = admin.getSystemFileMech();
        
        this.auth_generator = admin.getSystemAuthGenerator();
        
        
        
        out.println("\n\t [ADMIN CENTRAL INITIALIZED] \n");
        
    }
    
    
    public void StudentManagement(){
        //How to list entries
        srm = new StudentRepoManager(this.crypter);
        StudentManager manager = new StudentManager(srm);
        
        StudentFeeRepoManager sfrm = new StudentFeeRepoManager(this.crypter);
        StudentFeeManager sfm = new StudentFeeManager(sfrm);
        
        SubjectRepoManager sbrm = new SubjectRepoManager(this.crypter);
        
        StudentScoreRepoManager ssrm = new StudentScoreRepoManager(this.crypter);
        StudentScoreManager stdm = new StudentScoreManager(ssrm); 
        
        while(true){
        
        out.println("1) ENROLL NEW STUDENT\n2) EDIT STUDENT SCORE\n3) EDIT STUDENT FEE");
        
        String option = sc.nextLine();
        
        switch(option){
            case "1" :
            Student s = manager.createStudent();
            //Create Student Entry
            //Create Student Fee 
            sfrm.createNewStudentFeeEntry(s,0.0);
            //Create Student Scores
            ssrm.createNewStudentScoresEntry(s,sbrm.getSubjectsMapper());
            break;
            case "2" :
            //Search / select for Student id/name
            StudentScore sc = stdm.searchStudentScore();
            //Edit Score
            sc = stdm.editStudentScore(sc);
            break;
            case "3":
            //Search // Select student id
            StudentFee sf = sfm.searchStudentFee();
            //Edit sf
            sfm.editStudentFee(sf);
            break;
            
        }
        }
        
    }
    
    public void ACCESS_CONTROL() {
    	out.print("\n\t\t [SELECT ACCESS LEVEL] \n1) ADMIN ACCESS \n2) MANAGER \n3) USER\n\t => ");
    
    	 sc = new Scanner(System.in);
    	
    	String access_option = sc.nextLine();
    	String sys_pass = "";
    	String p_auth = "";
    	
    	Staff p = null;
    	
    	switch(access_option) {
    	case "1" : 
    		out.printf("\n\t PROVIDE SYSTEM PASSCODE:\n\t => ");
    		sys_pass = sc.nextLine();
    		out.println();
    		out.printf("\t PROVIDE AUTHORIZATION CODE:\n\t => ");
    		p_auth = sc.nextLine();
    		out.println();
    		
    		p = this.validator.ValidateAdminAccess(sys_pass, p_auth);
    		break;
    	case "2" :
    		out.printf("\n\t PROVIDE AUTHORIZATION CODE:\n\t => ");
    		p_auth = sc.nextLine();
    		out.println();
    		break;
    	case "3" :
    		out.printf("\n\t PROVIDE STAFF ID:\n\t => ");
    		p_auth = sc.nextLine();
    		out.println();
    		break;
    	}
    	
    	if(p == null) {
    		out.println("\n\t\t [ADMIN ACCESS VALIDATION FAILED !] ");
    	}else {
    		this.show();
    	}
    	
    	sc = null;
    }
    
    public void show(){
        
    }
    
}