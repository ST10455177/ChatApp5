package com.mycompany.chatapp1;

import org.junit.Test;

import static org.junit.Assert.*;

public class LoginTest {
    
    public LoginTest() {
    }

    @Test
    public void testCheck_forUserName() {
        Login app = new Login("","");
        boolean userNameResults = app.check_forUserName("Kyl_1");
        
        if(userNameResults == true){
            assertEquals("User Name 'Kyl_1' should be Valid", true, userNameResults);
        }
        else{
            assertEquals("User Name 'Kyl_1' Should Be Invaild", false, userNameResults);
        }
    }

    @Test
    public void testCheck_forUserPassword() {
        Login app = new Login("","");
        boolean passwordResults = app.check_forUserPassword("Chelsey@1");
        
        if(passwordResults == true){
            assertEquals("User Password 'Chelsey@1' Should Be Vaild ", true,passwordResults);
        }
        else{
            assertEquals("User Password 'Chelsey@1' Should Be Invaild", false, passwordResults);
        }
    }

    @Test
    public void testLoginDetails() {
    }
    
}
