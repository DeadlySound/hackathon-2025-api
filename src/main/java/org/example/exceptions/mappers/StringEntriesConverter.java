package org.example.exceptions.mappers;

import javax.persistence.AttributeConverter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.StringTokenizer;

/**
 * Handles collection of non-empty String entries, result is new-line separated.
 * Can be used for Collection&lt;String&gt; fields. Produces ArrayList&lt;String&gt; implementation.
 * Use for non-empty entries with all characters.
 */
public class StringEntriesConverter implements AttributeConverter<Collection<String>, String> {

    private final String separator;

    public StringEntriesConverter() {
        this.separator = "\n";
    }

    @Override
    public String convertToDatabaseColumn(Collection<String> values) {
        if (values != null) {
            StringBuilder builder = new StringBuilder();
            for (String value : values) {
                builder.append(value).append(separator);
            }
            return builder.toString();
        }
        return null;
    }

    @Override
    public Collection<String> convertToEntityAttribute(String value) {
        ArrayList<String> values = null;
        if (value != null) {
            values = new ArrayList<>();
            StringTokenizer tokenizer = new StringTokenizer(value, separator);
            while (tokenizer.hasMoreTokens()) {
                values.add(tokenizer.nextToken());
            }
        }
        return values;
    }
}