
import java.util.List;
import java.util.Map;

public class ChatbotEngine {

    private NLPProcessor nlp;
    private FAQManager faq;

    public ChatbotEngine() {

        nlp = new NLPProcessor();
        faq = new FAQManager();
    }

    public String generateResponse(String userInput) {

        String normalized = nlp.normalizeText(userInput);

        List<String> tokens = nlp.tokenize(userInput);

        if (normalized.isEmpty()) {
            return "Please enter a message.";
        }

        Map<String, String> faqData = faq.getFAQData();

        // Check for exact FAQ keyword matches

        for (String keyword : faqData.keySet()) {

            if (tokens.contains(keyword)) {

                return faq.getAnswer(keyword);
            }
        }

        // Check for partial phrase matches

        for (String keyword : faqData.keySet()) {

            if (normalized.contains(keyword)) {

                return faq.getAnswer(keyword);
            }
        }

        return "Sorry, I couldn't understand your question. "
                + "Please try asking about Java, courses, fees, "
                + "admission or contact information.";
    }
}
