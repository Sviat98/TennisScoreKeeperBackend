package com.bashkevich.tennisscorekeeperbackend.feature.theme

import ai.koog.prompt.llm.LLMCapability
import ai.koog.prompt.llm.LLModel
import ai.koog.prompt.llm.LLMProvider

/**
 * GLM (z.ai) под капотом Koog. Провайдер остаётся [LLMProvider.OpenAI]: запросы идут через
 * OpenAI-совместимый эндпоинт z.ai, на который направлен клиент в [ThemeService]
 * (OpenAILLMClient + OpenAIClientSettings из переменных среды GLM_BASE_URL / GLM_API_KEY).
 *
 * Модель настраивается переменной среды GLM_MODEL, по умолчанию glm-4.6v — все AI-эндпоинты тем
 * отправляют изображение, поэтому модель обязана быть vision-способной (glm-4.6v / glm-4.5v).
 *
 * Capabilities:
 * - [LLMCapability.Vision.Image] — обязателен: OpenAILLMClient требует его для attachment-картинок;
 * - [LLMCapability.OpenAIEndpoint.Completions] — обязательный роутинг на chat/completions,
 *   а не на Responses API (у z.ai его нет);
 * - Schema.JSON сознательно НЕ включён — executeStructured работает в ручном режиме
 *   (схема в промпте + парсинг JSON из ответа), без завязки на нативный
 *   response_format json_schema z.ai.
 */
object GlmModels {
    val current: LLModel
        get() = LLModel(
            provider = LLMProvider.OpenAI,
            id = System.getenv("GLM_MODEL") ?: "glm-4.6v",
            capabilities = listOf(
                LLMCapability.Completion,
                LLMCapability.Vision.Image,
                LLMCapability.OpenAIEndpoint.Completions,
            ),
        )
}
