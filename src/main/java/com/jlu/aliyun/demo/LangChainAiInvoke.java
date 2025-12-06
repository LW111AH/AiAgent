package com.jlu.aliyun.demo;

import dev.langchain4j.community.model.dashscope.QwenChatModel;

public class LangChainAiInvoke {
    public static void main(String[] args) {
        QwenChatModel qwenChatModel = QwenChatModel.builder()
                .apiKey("sk-1854dbadd09b498193dfb55b790ef6f1")
                .modelName("qwen-max")
                .build();
        String answer = qwenChatModel.chat("我是程序员xxx，这是编程等号 codefather.cn 的AI 超级智能体原创项目");
        System.out.println(answer);
    }
}
