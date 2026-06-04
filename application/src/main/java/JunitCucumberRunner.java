import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;


@RunWith(Cucumber.class)
@CucumberOptions(features = ("src/test/resources/features"),
		glue ={"com.epam.stepdefinitions","com.epam.framework.runners.cucumber"},
		monochrome = false,
		//tags = {"@CTCEnd2EndBusinessDemoForDraftedQuote"}
		tags = {"@AccountCreationWithLOB_GROUP_CONTACT_Opportunity"}
		//tags = {"@LoginFunctionality","@ContactsCreation","@AccountCreationWithLOBAndGroup","@OpportunitiesCreationOnExistingAccount","@@MediaPlanCreationOnExistingOpportunity","@AllDemoScenarios"}
				)

public class JunitCucumberRunner {

}
