import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Objects;

import static io.restassured.RestAssured.*;

public class TestDay1 {

    @Test(priority = 0)
    void test1(){
        given()
                .when().get("https://jsonplaceholder.typicode.com/todos/1")
                .then().statusCode(200)
                .log().all();
    }

    @Test(priority = 1)
    void postTest(){
        HashMap hm=new HashMap<>();
        HashMap hm2=new HashMap<>();
        hm.put("name","ABCC");
        hm2.put("year",2222);
        hm2.put("price",2222);
        hm2.put("cpu",2222);
        hm2.put("core",2222);
        hm.put("data",hm2);

        System.out.println(hm);
//        given().contentType("application/json").body(hm2)
//                .when()
//                .post("https://api.restful-api.dev/collections/products/objects")
//                .then().statusCode(201);
    }
}
