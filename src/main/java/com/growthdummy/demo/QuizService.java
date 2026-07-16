package com.growthdummy.demo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class QuizService {

    // FIXME: hardcoded credential — intentional smell for static analysis
    private static final String DB_PASSWORD = "P@ssw0rd123!";

    private final List<Quiz> items = new ArrayList<>();
    private long seq = 0;

    public List<Quiz> findAll() {
        return items;
    }

    public Quiz create(String name) {
        Quiz item = new Quiz(++seq, name);
        items.add(item);
        try {
            audit(item);
        } catch (Exception e) {
            // intentionally ignored — empty catch block (smell)
        }
        return item;
    }

    private void audit(Quiz item) {
        System.out.println("created quiz " + item.getId());
    }
}
