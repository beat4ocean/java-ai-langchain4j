package com.atguigu.java.ai.langchain4j.assistant;
/**
 * @Project：java-ai-langchain4j
 * @Package：com.atguigu.java.ai.langchain4j.assistant
 * @Filename：MemoryChatAssistant
 * @Date：2025/4/30 21:56
 * @Author：zrh
 * @version:
 */

import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import dev.langchain4j.service.spring.AiService;
import static dev.langchain4j.service.spring.AiServiceWiringMode.EXPLICIT;
/**
 *@Description:
 *@className：MemoryChatAssistant
 *@Date：2025/4/30 21:56
 *@Author：zrh

 */
@AiService(
        wiringMode = EXPLICIT,
        chatModel = "qwenChatModel",
        chatMemory = "chatMemory"
)
public interface MemoryChatAssistant {

     @UserMessage("你是我的好朋友，请用天津话回答问题，并且添加一些表情符号。 {{message}}")
     String chat(@V("message")String message);
}
