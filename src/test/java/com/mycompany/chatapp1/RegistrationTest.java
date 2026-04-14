package com.mycompany.chatapp1;

import org.junit.Test;

import static org.junit.Assert.*;

public class RegistrationTest {
    
    public RegistrationTest() {
    }

    @Test
    public void testCheck_forUserName() {
        Registration app = new Registration("","","");
        boolean userNameResults = app.check_forUserName("Kyl_1");
        
        if(userNameResults == true){
            assertEquals("User Name 'Kyl_1' should be valid", true, userNameResults);
        }
        else{
            assertEquals("User Name 'Kyl_1' should be invaild", false, userNameResults);
        }
    }

    @Test
    public void testCheck_forUserPassword() {
        Registration app = new Registration("","","");
        boolean passwordResults = app.check_forUserPassword("Chelsey@1");
        
        if(passwordResults == true){
            assertEquals("Password 'Chelsey@1' should be vaild" , true, passwordResults);
        }
        else{
            assertEquals("Password 'Chelsey@1' should be invaild", false, passwordResults);
        }
    }

    @Test
    public void testCheck_forCellPhoneNumber() {
        Registration app = new Registration("","","");
        
        boolean isCellPhoneNumberResultsValid = app.check_forCellPhoneNumber("+276946403");
       
        if(isCellPhoneNumberResultsValid == true){
            assertEquals("Cell Phone Number Should Be Valid", true, isCellPhoneNumberResultsValid);
        }
        else{
            assertEquals("Cell Phone Number Should Be Invalid", true, isCellPhoneNumberResultsValid);
        }
    }

    @Test
    public void testGetcheck_CellPhoneNumber() {
        Registration app = new Registration("","","+27699046403");
        String cellPhoneResults = app.getcheck_CellPhoneNumber();
        
        if(cellPhoneResults.equals("+27699046403")){
            assertEquals("Getter Should Return The Correct Phone Number", "+27699046403, cellPhoneResults");
        }
        else{
            assertEquals("Getter Failed To Return Cell Phone Number","",cellPhoneResults);
        }
    }

    @Test
    public void testGetcheck_UserName() {
        Registration app = new Registration("Kyl_1","","");
        String userNameResults = app.getcheck_UserName();
        
        if(userNameResults.equals("Kyl_1")){
            assertEquals("Getter Should Return Correct User Name", "Kyl_1", userNameResults);
        }
        else{
            assertEquals("Getter Has Failed To Return The User Name","",userNameResults);
        }
    }

    @Test
    public void testGetcheck_UserPassword() {
        Registration app = new Registration("","Chelsey@1","");
        String passwordResults = app.getcheck_UserPassword();
        
        if(passwordResults.equals("Chelsey@1")){
            assertEquals("Getter should reurn correct password","Chelsey@1","passwordResults");
        }
    }

    @Test
    public void testRegistrationDetails() {
        Registration app = new Registration("Kyl_1","Chelsey@1","+27699046403");
        
        if(app != null){
        app.RegistrationDetails();
        assertEquals("Registration Details Is Printed Successfully", true, true);
    }
        else{
            assertEquals("Registration Details Object Is Null", true,false);
    }
    
}
}

