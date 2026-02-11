package stepDefinition;

import dataReader.ExcelReader;
import io.cucumber.java.en.When;

import java.io.IOException;

public class excelTestClass {


//    @When("User completes unsecured application")
//    public void user_completes_unsecured_application() throws IOException, InterruptedException {
//    ExcelReader obj = new ExcelReader();
//    obj.excelConnectionRead();
//
//
//    }

    @When("User completes unsecured application with {int}")
    public void user_completes_unsecured_application_with(Integer int1) throws IOException {
        ExcelReader obj = new ExcelReader();
        obj.excelConnectionRead(int1);
    }

}
