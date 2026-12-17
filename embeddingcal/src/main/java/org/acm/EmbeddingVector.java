package org.acm;

import ai.djl.MalformedModelException;
import ai.djl.huggingface.translator.TextEmbeddingTranslatorFactory;
import ai.djl.inference.Predictor;
import ai.djl.repository.zoo.Criteria;
import ai.djl.repository.zoo.ModelNotFoundException;
import ai.djl.repository.zoo.ZooModel;
import ai.djl.training.util.ProgressBar;
import ai.djl.translate.TranslateException;

import java.io.IOException;

public class EmbeddingVector {


    public static void main(String[] args) {
        try {
            EmbeddingVector.embeddingCreation();
        } catch (ModelNotFoundException | MalformedModelException | IOException | TranslateException e) {
            throw new RuntimeException(e);
        }

    }

    public static void embeddingCreation() throws ModelNotFoundException, MalformedModelException, IOException, TranslateException {
        String MODEL_URL = "djl://ai.djl.huggingface.pytorch/sentence-transformers/paraphrase-albert-small-v2";

        Criteria<String, float[]> criteria = Criteria.builder()
                .setTypes(String.class, float[].class)
                .optModelUrls(MODEL_URL)
                .optEngine("PyTorch")
                .optTranslatorFactory(new TextEmbeddingTranslatorFactory())
                .optProgress(new ProgressBar())
                .build();

        ZooModel<String, float[]> zooModel = criteria.loadModel();
        Predictor<String, float[]> predictor = zooModel.newPredictor();

        float[] carVector = predictor.predict("car");
        float[] catVector = predictor.predict("cat");
        float[] kittenVector = predictor.predict("kitten");
        System.out.println(carVector);

        predictor.close();

    }
}
