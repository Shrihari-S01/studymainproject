package healer;

import com.google.genai.Client;
import com.google.genai.types.Content;
import com.google.genai.types.GenerateContentConfig;
import com.google.genai.types.GenerateContentResponse;
import com.google.genai.types.Part;
import org.openqa.selenium.By;
import utils.ConfigReader;
import utils.XPathUtils;

public class GeminiHealer {

    private Client client;
    private final String modelId = "gemini-2.5-flash";

    private Client client() {
        if (client != null) return client;
        String key = ConfigReader.getGeminiKey();
        if (key == null || key.isBlank()) {
            throw new IllegalStateException("Gemini API key is missing. Set gemini.api.key in config.properties");
        }
        client = Client.builder().apiKey(key).build();
        return client;
    }

    public By heal(String brokenXpath, String pageSource, String intentDescription) {
        String dom = pageSource.substring(0, Math.min(pageSource.length(), 20000));

        String intent = (intentDescription != null && !intentDescription.isEmpty())
                ? intentDescription
                : "Find the intended element based on the broken XPath.";

        String prompt = "Broken XPath: " + brokenXpath + " " + "Developer Intent: " + intent + " " + "HTML Snippet: " + dom + " " +
                "Task: - Return ONLY a valid, stable XPath string to fix this. - No explanation.";

        Content systemInstructionContent = Content.fromParts(
                Part.fromText("You are a senior Test Automation expert. Output ONLY valid XPath strings. Prioritize relational locators over indexes.")
        );

        GenerateContentConfig config = GenerateContentConfig.builder()
                .systemInstruction(systemInstructionContent)
                .temperature(0.0F)
                .build();

        GenerateContentResponse response = client().models.generateContent(modelId, prompt, config);
        String sanitizedXpath = XPathUtils.sanitizeXPath(response.text());
        System.out.println("✨ Gemini Healed XPath for intent ['" + intent + "']: " + sanitizedXpath);
        return By.xpath(sanitizedXpath);
    }
}
