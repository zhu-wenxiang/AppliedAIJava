package org.acme.ch05;

import org.nd4j.linalg.api.ndarray.INDArray;
import org.nd4j.linalg.factory.Nd4j;
import org.nd4j.linalg.ops.transforms.Transforms;

class CosineSimilarity {

    public static double calculateCosineSimilarity(INDArray vectorA,
            INDArray vectorB) {
        // Check if vectors have the same dimensions
        if (vectorA.length() != vectorB.length()) {
            throw new IllegalArgumentException("Vectors must have the same dimensions.");
        }

        // Calculate dot product
        // double dotProduct = vectorA.dot(vectorB).getDouble(0);
        // double dotProduct=vectorA.mul(vectorB).sumNumber().doubleValue();

        // Calculate magnitudes (Euclidean norms)
        // double magnitudeA = Transforms.norm2(vectorA);
        // double magnitudeB = Transforms.norm2(vectorB);

        // Handle edge case where one or both vectors have a magnitude of 0
        // if (magnitudeA == 0 || magnitudeB == 0) {
        // return 0;
        // }

        // // Calculate cosine similarity
        // return dotProduct / (magnitudeA * magnitudeB);
        return Transforms.cosineSim(vectorA, vectorB);
    }

    public static void main(String[] args) {

        INDArray vectorA = Nd4j.create(new double[] { 0.12, -0.89, 0.56 }); // "dog"
        INDArray vectorB = Nd4j.create(new double[] { 0.14, -0.85, 0.53 }); // "cat"
        INDArray vectorC = Nd4j.create(new double[] { 0.98, 0.25, -0.12 }); // "car"

        double similarityAB = calculateCosineSimilarity(vectorA, vectorB);
        double similarityAC = calculateCosineSimilarity(vectorA, vectorC);

        System.out.println("Cosine Similarity (dog, cat): " + similarityAB);
        System.out.println("Cosine Similarity (dog, car): " + similarityAC);

        byte[] byteArrayA = new byte[] { (byte) 0b11001010, (byte) 0b10101100, (byte) 0b11110000 };
        byte[] byteArrayB = new byte[] { (byte) 0b11001100, (byte) 0b10101010, (byte) 0b11110000 };
        int[] distances = hammingDistance(byteArrayA, byteArrayB);
        System.out.println("Hamming Distance: " + distances[0]);
        System.out.println("Alternative Distance: " + distances[1]);
    }

    static int[] hammingDistance(byte[] a, byte[] b) {
        if (a.length != b.length) {
            throw new IllegalArgumentException("Arrays must have the same length.");
        }

        int distance = 0;
        int distance2 = 0;
        for (int i = 0; i < a.length; i++) {
            distance += Integer.bitCount(a[i] ^ b[i]);
            distance2 += Integer.bitCount((byte) (a[i] - b[i]));
            // System.out.println();
        }
        return new int[] { distance, distance2 };
    }
}
