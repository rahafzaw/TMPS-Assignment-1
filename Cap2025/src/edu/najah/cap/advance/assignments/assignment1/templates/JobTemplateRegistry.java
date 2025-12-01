package edu.najah.cap.advance.assignments.assignment1.templates;

import java.util.HashMap;
import java.util.Map;

public class JobTemplateRegistry {
    private final Map<String, JobPrototype> registry = new HashMap<>();

    public void register(String key, JobPrototype prototype) {
        registry.put(key, prototype);
    }

    public JobPrototype get(String key) {
        JobPrototype p = registry.get(key);
        if (p == null) {
            return null;
        }
        return p.clonePrototype();
    }

}