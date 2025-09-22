package rajnish.bajaj_test.webhook;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import rajnish.bajaj_test.webhook.model.WebhookResponse;
import rajnish.bajaj_test.webhook.service.WebhookService;

@SpringBootApplication
public class WebhookAppApplication implements CommandLineRunner {

	@Autowired
	private WebhookService webhookService;

	public static void main(String[] args) {
		SpringApplication.run(WebhookAppApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// Step 1: Generate webhook
		WebhookResponse response = webhookService.generateWebhook();
		System.out.println("Webhook URL: " + response.getWebhook());
		System.out.println("Access Token: " + response.getAccessToken());

		// Step 2: Final SQL query for Question 2 (employees younger count per department)
		String sqlAnswer = "SELECT e1.EMP_ID, e1.FIRST_NAME, e1.LAST_NAME, d.DEPARTMENT_NAME, " +
				"COUNT(e2.EMP_ID) AS YOUNGER_EMPLOYEES_COUNT " +
				"FROM EMPLOYEE e1 " +
				"JOIN DEPARTMENT d ON e1.DEPARTMENT = d.DEPARTMENT_ID " +
				"LEFT JOIN EMPLOYEE e2 ON e1.DEPARTMENT = e2.DEPARTMENT AND e2.DOB > e1.DOB " +
				"GROUP BY e1.EMP_ID, e1.FIRST_NAME, e1.LAST_NAME, d.DEPARTMENT_NAME " +
				"ORDER BY e1.EMP_ID DESC;";

		// Step 3: Submit the SQL query automatically
		webhookService.submitQuery(sqlAnswer, response.getWebhook(), response.getAccessToken());
	}
}
