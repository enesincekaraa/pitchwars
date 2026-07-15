package dev.enes.pitchwars.service;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Random;

@Component
public class PromptProvider {

    private static final List<String> PROMPTS = List.of(
            "Sadece küs olduğu tabakları yıkayan akıllı sünger",
            "Sahibine her tartışmada hak veren yapay zekâlı ayna",
            "Wi-Fi çekmeyince seni teselli eden şemsiye",
            "Kendini beğenmezse çalışmayı reddeden tost makinesi",
            "Yalnız hissedince kendiliğinden ısınan terlik",
            "Trafikte senin yerine küfreden bebek arabası",
            "Pazartesileri çalmayı reddeden prensipli çalar saat",
            "Sen yalan söyleyince sıkan yüzük",
            "Gece atıştırınca suçluluk yükleyen buzdolabı",
            "Esprini beğenmezse gülmeyen robot köpek"
    );

    private final Random random = new Random();

    public String randomPrompt() {
        return PROMPTS.get(random.nextInt(PROMPTS.size()));
    }
}
