package com.example.task05;

public interface Send<T> {
        String getFrom();
        String getTo();
        T getContent();
}

