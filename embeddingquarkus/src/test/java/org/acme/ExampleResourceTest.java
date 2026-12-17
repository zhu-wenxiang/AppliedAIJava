package org.acme;

import io.quarkus.test.junit.QuarkusTest;
import org.acme.embedding.EmbeddingInternalModel;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
class ExampleResourceTest {
    @Test
    void testHelloEndpoint() {
        given()
                .when().get("/hello")
                .then()
                .statusCode(200)
                .body(is("Hello from Quarkus REST"));
    }

    @Test
    void testEmbeddingPointsConvert(){
        List<float[]> floatPoints = new ArrayList<>();
        Random random = new Random();
        floatPoints.add(new float[]{random.nextFloat(), random.nextFloat(),random.nextFloat()});
        floatPoints.add(new float[]{random.nextFloat(), random.nextFloat(),random.nextFloat()});
        floatPoints.add(new float[]{random.nextFloat(), random.nextFloat(),random.nextFloat()});
        floatPoints.add(new float[]{random.nextFloat(), random.nextFloat(),random.nextFloat()});
        System.out.println(

        Arrays.deepToString(floatPoints.toArray(new float[0][]))
        );
        //double [][] doublePoints = new double[floatPoints.size()][];
        Arrays.deepToString(EmbeddingInternalModel.toDoubleArray(floatPoints));
    }

}