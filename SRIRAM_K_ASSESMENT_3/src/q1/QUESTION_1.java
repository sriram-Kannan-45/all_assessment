package q1;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;

public class QUESTION_1 {

	public static void main(String[] args) 
	{
        Map<String, Integer> wordCount = new TreeMap<>();

        try 
        
        {
            BufferedReader buffer = new BufferedReader(new FileReader("words.txt"));
            String line;

            while ((line = buffer.readLine()) != null) 
            {
                String[] words = line.split("\\s+");

                for (String word : words) 
                {
                    word = word.toLowerCase();
                    wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
                }
            }

            buffer.close();

            for (Map.Entry<String, Integer> entry : wordCount.entrySet()) 
            
            {
                System.out.println(entry.getKey() + ": " + entry.getValue());
            }

            System.out.println("Unique words: " + wordCount.size());

        }
        
        catch (FileNotFoundException e) 
        {
            System.out.println("Error: words.txt not found");
        } 
        
        catch (IOException e) 
        {
            System.out.println("Error reading file");
        }
    }

}
