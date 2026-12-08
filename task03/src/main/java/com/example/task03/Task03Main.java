package com.example.task03;

import java.util.*;
import java.util.function.BiConsumer;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Task03Main {

    public static void main(String[] args) {

        findMinMax(
                Stream.of(2, 9, 5, 4, 8, 1, 3),
                Integer::compareTo,
                (min, max) ->
                        System.out.println("min: " + min + " / max: " + max)
        );

    }

    public static <T> void findMinMax(
            Stream<? extends T> stream,
            Comparator<? super T> order,
            BiConsumer<? super T, ? super T> minMaxConsumer) {

        Objects.requireNonNull(stream);
        Objects.requireNonNull(order);
        Objects.requireNonNull(minMaxConsumer);

        List<T> sortedStream = stream.collect(Collectors.teeing(
                Collectors.minBy(order),
                Collectors.maxBy(order),
                (min, max) ->
                        Arrays.asList(min.orElse(null), max.orElse(null))
        ));

        minMaxConsumer.accept(sortedStream.getFirst(), sortedStream.getLast());
    }
}