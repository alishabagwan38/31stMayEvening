package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
@CucumberOptions

(
	//features = {"C:\\Users\\Alisha\\eclipse-workspace\\CoverfoxTest\\src\\test\\resources\\coverfoxfeature\\coverfoxHealthInsurance.feature"}
  // features = "C:\\Users\\Alisha\\eclipse-workspace\\CoverfoxTest\\src\\test\\resources\\coverfoxfeature\\Multiplescenario.feature"}
		//features = {"C:\\Users\\Alisha\\eclipse-workspace\\CoverfoxTest\\src\\test\\resources\\coverfoxfeature\\Multiplescenario.feature"}
		features = {"C:\\Users\\Alisha\\eclipse-workspace\\CoverfoxTest\\src\\test\\resources\\coverfoxfeature\\datatable.feature"}
		, glue="stepdefinition"
		, plugin = "pretty"
		, publish = true
		
		)

public class HealthInsuranceRunner extends AbstractTestNGCucumberTests{
	


}
