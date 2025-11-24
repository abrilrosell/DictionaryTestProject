import java.util.*;

public class DictionaryImpl implements Dictionary {

    private Map<String, List<String>> data = new HashMap<>();

    @Override
    public void defineWord(String word, String definition) {
        if (!data.containsKey(word)) {
            List<String> definitions = new ArrayList<>();
            data.put(word, definitions);
        }
        List<String> definitionsForWord = data.get(word);
        definitionsForWord.add(definition);
    }


    @Override
    public List<String> getDefinitions(String word) throws NotDefinedException {
        if (!data.containsKey(word)) {
            throw new NotDefinedException("Paraula no definida: " + word);
        }
        return data.get(word);
    }
}


