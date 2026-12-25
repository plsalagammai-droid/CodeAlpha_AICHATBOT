
import java.util.LinkedHashMap;
import java.util.Map;

public class FAQManager {

    private Map<String, String> faqData;

    public FAQManager() {

        faqData = new LinkedHashMap<>();

        faqData.put("hello",
                "Hello! Welcome to AI Chatbot. How can I help you?");

        faqData.put("hi",
                "Hi! Nice to meet you. How can I assist you?");

        faqData.put("name",
                "I am Java AI Chatbot, your virtual assistant.");

        faqData.put("course",
                "We provide information about Java, Python, C, C++ and other programming courses.");

        faqData.put("java",
                "Java is an object-oriented programming language used to develop applications.");

        faqData.put("python",
                "Python is a popular programming language used in AI, data science and web development.");

        faqData.put("fee",
                "For fee-related information, please contact the administration department.");

        faqData.put("timing",
                "Our general working hours are 9 AM to 5 PM.");

        faqData.put("contact",
                "You can contact the support team for further assistance.");

        faqData.put("admission",
                "For admission details, please contact the admission department.");

        faqData.put("thanks",
                "You are welcome! Happy to help you.");

        faqData.put("bye",
                "Goodbye! Have a great day!");
    }

    public Map<String, String> getFAQData() {

        return faqData;
    }

    public String getAnswer(String keyword) {

        return faqData.get(keyword);
    }
}
