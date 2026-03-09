package ai;

import ai.dto.LLMResponse;

public interface LLMProvider {
    LLMResponse call(String prompt) throws Exception;
}
