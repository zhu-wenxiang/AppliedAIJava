package org.acme.langchain4java.langchain4japis;

import dev.langchain4j.data.message.ImageContent;
import dev.langchain4j.data.message.TextContent;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.openai.OpenAiChatModel;

import java.io.IOException;
import java.io.InputStream;
import java.util.Base64;

public class ImageDescribing {
    public static void main(String[] args) throws IOException {

        ChatModel model = OpenAiChatModel.builder().baseUrl("http://127.0.0.1:11434/v1")
                //.apiKey("ollama")
                .modelName("lfm3-omni")
                .build();

        try(InputStream is = ImageDescribing.class.getResourceAsStream("/png/capybara.png")) {


            final String base64Img = readImageInBase64(is);
            final ImageContent imageContent = ImageContent.from(base64Img, "image/png");

            final TextContent question = TextContent.from(
                    "What do you see in the image?");

            final UserMessage userMessage = UserMessage.from(question, imageContent);

            final ChatResponse chatResponse = model.chat(userMessage);

            System.out.println(chatResponse.aiMessage().text());
        }
    }

    private static String readImageInBase64(InputStream is) throws IOException {
        final byte[] imageBytes = is.readAllBytes();
        String base64Image= Base64.getEncoder().encodeToString(imageBytes);
        return base64Image;
    }
}
