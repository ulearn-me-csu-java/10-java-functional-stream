package com.example.task05;

import java.util.*;
import java.util.function.Consumer;

public class MailService<T> implements Consumer<Send<T>> {

    private final Map<String, List<T>> mailBox = new HashMap<String, List<T>>() {
        @Override
        public List<T> get(Object key) {
            return super.getOrDefault(key, Collections.emptyList());
        }
    };

    @Override
    public void accept(Send<T> send) {
        mailBox.computeIfAbsent(send.getTo(), k -> new ArrayList<>())
                .add(send.getContent());
    }

    public Map<String, List<T>> getMailBox() {
        return mailBox;
    }
}
