package ambig.CucumberFramework;

import static io.restassured.RestAssured.*;

import java.util.HashMap;
import java.util.concurrent.TimeUnit;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class TestCase {
	
	public String createdUserId;
	public String createdPostId;
	public String createdCommentId;
	
	@Test(description="creating users", priority = 1)
	public void creatingUsers() {
		
		HashMap<String, String> createUserPayload=new HashMap<String, String>();
		createUserPayload.put("name", "John Doe");
		createUserPayload.put("username", "johndoe");
		createUserPayload.put("email", "john@example.com");
		
		Response res= given().baseUri("https://jsonplaceholder.typicode.com/")
		.contentType(ContentType.JSON)
		.body(createUserPayload)
		.when().post("users");
		System.out.println("Response of creating users: "+ res.asPrettyString());
		Assert.assertEquals(res.getStatusCode(), 201);
		createdUserId=res.jsonPath().getString("id");
		System.out.println(createdUserId);
	}
	
	@Test(description="creating posts", priority = 2)
	public void creatingPosts() {
		String createPostsPayload="{\r\n"
				+ "    \"userId\": "+createdUserId+",\r\n"
				+ "    \"title\": \"My First Post\",\r\n"
				+ "    \"body\": \"This is the content of the post.\"\r\n"
				+ "}";
		
		Response res= (Response) given().baseUri("https://jsonplaceholder.typicode.com/")
		.contentType(ContentType.JSON)
		.body(createPostsPayload)
		.when().post("posts")
		.then().log().all().assertThat().statusCode(200).assertThat().time(Matchers.lessThan(50L),TimeUnit.MILLISECONDS);
		System.out.println("Response of creating posts: "+ res.asPrettyString());
		Assert.assertEquals(res.getStatusCode(), 201);
		createdPostId=res.jsonPath().getString("id");
		Assert.assertEquals(createdUserId, res.jsonPath().getString("userId"));
		System.out.println(createdPostId);
	}
	
	//Pojo paylaod
	private String postId;
	private String name;
	private String email;
	private String body;
	
	public TestCase() {}
	public TestCase(String postId, String name, String email, String body) {
		super();
		this.postId = postId;
		this.name = name;
		this.email = email;
		this.body = body;
	}
	
	public String getPostId() {
		return postId;
	}
	public void setPostId(String postId) {
		this.postId = postId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getBody() {
		return body;
	}
	public void setBody(String body) {
		this.body = body;
	}
	
	
	@Test(description="creating comments", priority = 3, dataProvider = "getData")
	public void creatingComments(String name, String test) {
		TestCase restAssuredTestCase=new TestCase(createdPostId, "John", name, test);
		Response res= given().baseUri("https://jsonplaceholder.typicode.com/")
		.contentType(ContentType.JSON)
		.body(restAssuredTestCase)
		.when().post("comments");
		System.out.println("Response of creating comments: "+ res.asPrettyString());
		Assert.assertEquals(res.getStatusCode(), 201);
		createdCommentId=res.jsonPath().getString("id");
		Assert.assertEquals(createdPostId, res.jsonPath().getString("postId"));
		System.out.println(createdCommentId);
	}
	
	@DataProvider(name = "getData")
	public Object[][] getData(){
		Object[][] data=new Object[3][2];
		data[0][0]="john@example.com";
		data[0][1]="This is a comment on my own post.";
		
		data[1][0]="test 1";
		data[1][1]="test 2";
		
		data[2][0]="test 1";
		data[2][1]="test 2";
		
		return data;
		
	}
	
	
}
