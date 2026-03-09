package ai;

import ai.dto.LLMResponse;

public class DefaultFailureAnalysisService implements FailureAnalysisService {

    private final LLMProvider provider;

    public DefaultFailureAnalysisService(LLMProvider provider) {
        this.provider = provider;
    }

    @Override
    public LLMResponse analyzeFailures(String payload) throws Exception {
        return provider.call(payload);
    }
}