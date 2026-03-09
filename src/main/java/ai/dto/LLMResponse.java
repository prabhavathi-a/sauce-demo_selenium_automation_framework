package ai.dto;

public class LLMResponse {

    private String summary;
    private double confidence;
    private long latencyMs;

    public LLMResponse(String summary, double confidence, long latencyMs) {
        this.summary = summary;
        this.confidence = confidence;
        this.latencyMs = latencyMs;
    }

    public String getSummary() { return summary; }
    public double getConfidence() { return confidence; }
    public long getLatencyMs() { return latencyMs; }

}
