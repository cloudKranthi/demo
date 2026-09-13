package com.college.wallet.service;

public class VectorMath {
    public static double cosineSimilarity(float[] vectorA, float[] vectorB) {
        if (vectorA == null || vectorB == null) {
            throw new IllegalArgumentException("Vectors cannot be null");
        }
        if (vectorA.length == 0 || vectorB.length == 0) {
            throw new IllegalArgumentException("Vectors cannot be empty");
        }
        if (vectorA.length != vectorB.length) {
            throw new IllegalArgumentException(
                String.format("Vector dimension mismatch: %d != %d", vectorA.length, vectorB.length)
            );
        }
        double n=0.0,d=0.0,answer=0.0,d1=0.0,d2=0.0;
        for(int i=0;i<vectorA.length;i++){
            n+=vectorA[i]*vectorB[i];
             d1+=vectorA[i]*vectorA[i];
             d2+=vectorB[i]*vectorB[i];
        }
        
        d=Math.sqrt(d1)*Math.sqrt(d2);
        if(d==0.0)return 0.0;
        answer=n/d;
        return answer;
    }
}
