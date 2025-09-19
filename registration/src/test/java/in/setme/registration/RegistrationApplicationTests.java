package in.setme.registration;

import in.setme.registration.domain.model.RegistrationModel;
import org.junit.jupiter.api.*;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class RegistrationApplicationTests {

	@LocalServerPort
	int port;

	static final String host = "http://localhost";
	final String registration = "registration";

	String hostPort;

	TestRestTemplate restTemplate;

	@BeforeAll
	public static void init(){
	}

	@BeforeEach
	public void initTest(){
		this.restTemplate = new TestRestTemplate();
		hostPort = RegistrationApplicationTests.host + ":" + port + "/";
	}

	@AfterEach
	public void destroyEach(){
		this.restTemplate.delete(getEndpoint(registration));
	}

	@Test
	@DisplayName("Test list when no registration available")
	void test0001_EmptyRegistrationList() {
		RegistrationModel[] response = restTemplate.getForEntity(getEndpoint(registration),RegistrationModel[].class).getBody();
        assert response != null;
        assertEquals(0,response.length);
	}

	@Test
	@DisplayName("Test single registration")
	void test0002_Registration() {
		RegistrationModel model = RegistrationModel.builder().brand("HRX").contact("Murlidhar").sector("Fitness").build();
		String response = restTemplate.postForObject(getEndpoint(registration),model,String.class);
		assertEquals("Registered Successfully",response);
	}

	@Test
	@DisplayName("Test list when multiple registrations are made")
	void test0003_MultipleRegistration() {
		List<RegistrationModel> list = new ArrayList<>();
		RegistrationModel model1 = RegistrationModel.builder().brand("HRX").contact("Murlidhar").sector("Fitness").build();
		RegistrationModel model2 = RegistrationModel.builder().brand("ABC").contact("Priyanka").sector("Entertainment").build();

		list.add(model1);
		list.add(model2);

		for(RegistrationModel m: list) {
			restTemplate.postForObject(getEndpoint(registration), m, String.class);
		}

		RegistrationModel[] response = restTemplate.getForEntity(getEndpoint(registration),RegistrationModel[].class).getBody();

		assertAll(
				()-> assertNotNull(response),
				()-> assertEquals(list.size(),response.length),
				()-> {
					for(int i=0; i<list.size(); i++){
						assertEquals(response[i].getBrand(),list.get(i).getBrand());
						assertEquals(response[i].getSector(),list.get(i).getSector());
						assertEquals(response[i].getContact(),list.get(i).getContact());
					}
				}
		);
	}

	String getEndpoint(String... fragments){
		return hostPort + String.join("/", fragments);
	}

}
