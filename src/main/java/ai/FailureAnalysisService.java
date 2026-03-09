package ai;

import ai.dto.LLMResponse;

public interface FailureAnalysisService{
     LLMResponse analyzeFailures(String payload) throws Exception;
}
