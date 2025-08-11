package demo;
import io.restassured.RestAssured;import io.restassured.path.json.JsonPath;
import static io.restassured.RestAssured.*;
import java.io.File;
public class BugTest {
	public static void main(String[] args) {		
	// TODO Auto-generated method stub
			RestAssured.baseURI="https://modirohan4.atlassian.net/";		
			String createIssueResponse 	= given()		
			.header("Content-Type","application/json")		
			.header("Authorization","Basic bW9kaXJvaGFuNEBnbWFpbC5jb206QVRBVFQzeEZmR0YwN19ZTEp4ZmtlY1RXd3BESzlFWk8zcWpKUnItekRzYmtGaUc0bVd4a0ZuUDFGR0hNY245TEpub0M2S2t0b1NMT0V3bzVLVWxGM0c3U2YxMThKQVROa251U3VlUkc3cGMxUDFfV1EzZTZlRGNEQ3NLQ3dua2s1VUNoQnZVR3NlN3NvNTd4U1hIa0RhNU1raUI1LU5CUFFFeWFORUlpbEVqR2hUQXFzNHZqVFZJPTM0MkMxN0Iy")		
			.body("{\n"	+ " \"fields\": {\n"+ "\"project\":\n"+ " {\n"+ " \"key\": \"SCRUM\"\n"+ "},\n"+ "\"summary\": \"Website items are not working- automation Rest Assured\",\n"+ "  \"issuetype\": {\n"+ " \"name\": \"Bug\"\n"+ " }\n"+ "}\n"+ "}").log().all()
			.post("rest/api/3/issue").then().log().all()
			.assertThat().statusCode(201).contentType("application/json").extract().response().asString(); 
			 JsonPath js = new JsonPath(createIssueResponse);
			 String issueId = js.getString("id");		 
			 System.out.println(issueId);		 		 
			 given()			
			.pathParam("key", issueId)			
			.header("X-Atlassian-Token","no-check")			
			.header("Authorization","Basic bW9kaXJvaGFuNEBnbWFpbC5jb206QVRBVFQzeEZmR0YwN19ZTEp4ZmtlY1RXd3BESzlFWk8zcWpKUnItekRzYmtGaUc0bVd4a0ZuUDFGR0hNY245TEpub0M2S2t0b1NMT0V3bzVLVWxGM0c3U2YxMThKQVROa251U3VlUkc3cGMxUDFfV1EzZTZlRGNEQ3NLQ3dua2s1VUNoQnZVR3NlN3NvNTd4U1hIa0RhNU1raUI1LU5CUFFFeWFORUlpbEVqR2hUQXFzNHZqVFZJPTM0MkMxN0Iy")			
			.multiPart("file",new File("/Users/modir/Downloads/Signature_Rohan1.jpg")).log().all()			
			.post("rest/api/3/issue/{key}/attachments").then().log().all().assertThat()
			.statusCode(200);			
			
			//Add attachment		 		 		 		 		 							
			
	}
}