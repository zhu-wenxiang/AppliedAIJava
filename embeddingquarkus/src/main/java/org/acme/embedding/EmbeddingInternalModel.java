package org.acme.embedding;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.embedding.onnx.allminilml6v2.AllMiniLmL6V2EmbeddingModel;
import dev.langchain4j.model.output.Response;
import org.nd4j.linalg.factory.Nd4j;
import org.nd4j.linalg.ops.transforms.Transforms;
import smile.manifold.TSNE;
import smile.plot.swing.Canvas;
import smile.plot.swing.ScatterPlot;

import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.stream.IntStream;

public class EmbeddingInternalModel {

    public static void main(String[] args) {
        try {
            calculateEmbedding();
        } catch (InterruptedException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    public static void calculateEmbedding() throws InterruptedException, InvocationTargetException {
        EmbeddingModel embeddingModel = new AllMiniLmL6V2EmbeddingModel();

        Response<Embedding> responseCar = embeddingModel.embed("car");
        Response<Embedding> responseCat = embeddingModel.embed("cat");
        Response<Embedding> responseKitten = embeddingModel.embed("kitten");

        float[] carVector = responseCar.content().vector();
        float[] catVector = responseCat.content().vector();
        float[] kittenVector = responseKitten.content().vector();

        double catCatSim = Transforms.cosineSim(Nd4j.create(carVector),Nd4j.create(catVector));
        System.out.println("cat and car sim's "+catCatSim);

        List<float[]> points = List.of(carVector,catVector ,kittenVector );
        //need to convert the float to double
        double[][] pointsToReduce = toDoubleArray(points);

        TSNE tsne = new TSNE(pointsToReduce, 3);
        double[][] reducedData = tsne.coordinates;

        Canvas canvas = ScatterPlot.of(reducedData).canvas();
        canvas.window();
    }

    public static double[][] toDoubleArray(List<float[]> points) {
        //Nd4j.createFromArray(float[] data).castTo(DataType.DOUBLE).data().asDoubleArray();
        final double[][] doublePointsArray = new double[points.size()][];
        //List<double[]> doublePointList=new ArrayList<>(points.size());
            for (int i=0;i< points.size();i++) {
                float [] pointToDouble = points.get(i);
                double[] doublePoints = new double[pointToDouble.length];
                IntStream.range(0, pointToDouble.length).forEach(j -> doublePoints[j] = (double) pointToDouble[j]);
                doublePointsArray[i] = doublePoints;
            }
        return doublePointsArray;
    }


}
