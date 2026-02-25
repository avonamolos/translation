package mk.ukim.finki.vezilka.translation.service;

import org.springframework.stereotype.Service;

@Service
public class LlmService {

    public String translate(String englishText) {
        // DUMMY translation for now
        return "MK TRANSLATION: " + englishText;
    }

}
