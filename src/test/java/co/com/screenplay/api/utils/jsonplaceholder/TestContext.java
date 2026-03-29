/**
 * @author Hernan J
 * @created 03/28/2026 8:30 p. m.
 */
package co.com.screenplay.api.utils.jsonplaceholder;

import java.util.HashMap;
import java.util.Map;

public class TestContext {

    private static final Map<String, Object> data = new HashMap<>();

    public static void set(String key, Object value) {
        data.put(key, value);
    }

    public static <T> T get(String key) {
        return (T) data.get(key);
    }
    public static void clear(){
        data.clear();
    }
}
