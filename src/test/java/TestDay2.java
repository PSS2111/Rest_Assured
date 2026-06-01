import static io.restassured.RestAssured.given;

import java.io.File;
import java.io.FileReader;
import java.util.HashMap;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

public class TestDay2 {
    // sending Request Body

    @Test(priority = 0)
    void usingHashMap(){
        HashMap hm=new HashMap();
        hm.put("name","ABCC");
        hm.put("class", "10th");
        

        given().contentType("application/json").body(hm)
                .when()
                .post("https://api.restful-api.dev/collections/products/objects")
                .then().statusCode(403);

    }

    @Test(priority = 1)
    void usingjsonObject(){
        JSONObject hm2=new JSONObject();
        hm2.put("name","name is json");
        hm2.put("class", "10th");
            given().contentType("application/json").body(hm2.toString())
                    .when()
                    .post("https://api.restful-api.dev/collections/products/objects")
                    .then().statusCode(403);
    }
    
     @Test(priority = 2)
     void usingjsonFile() throws java.io.FileNotFoundException {
         File path=new File("data.json");
         FileReader fr=new FileReader(path);
         JSONTokener jt = new JSONTokener(fr);
         JSONObject jsonObject = new JSONObject(jt);
         

         given().contentType("application/json").body(jsonObject.toString())
                 .when()
                 .post("https://api.restful-api.dev/collections/products/objects")
                 .then().statusCode(403);
     }

     @Test(priority = 3)
     void usingPojo(){
         Pojo p=new Pojo();
         p.setName("Pojo name");
         p.setClasss("10th");
            given().contentType("application/json").body(p)
                    .when()
                    .post("https://api.restful-api.dev/collections/products/objects")
                    .then().statusCode(403);
     }
}
