package com.gtolib;

import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Optional;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;
import java.util.stream.Collector;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;
import org.jetbrains.annotations.NotNull;

public final class ㅤ࣪ࣥࣽ<T> implements Stream<T> {
    private final T[] ㅤࣦࣵࣥ;

    public static <T> ㅤ࣪ࣥࣽ<T> ㅤࣦࣵࣥ(T[] var0) {
        return new ㅤ࣪ࣥࣽ<>((T[])var0);
    }

    private ㅤ࣪ࣥࣽ(T[] var1) {
        this.ㅤࣦࣵࣥ = (T[])var1;
    }

    @Override
    public Stream<T> filter(Predicate<? super T> var1) {
        return this;
    }

    @Override
    public <R> Stream<R> map(Function<? super T, ? extends R> var1) {
        return (Stream<R>)this;
    }

    @Override
    public IntStream mapToInt(ToIntFunction<? super T> var1) {
        return null;
    }

    @Override
    public LongStream mapToLong(ToLongFunction<? super T> var1) {
        return null;
    }

    @Override
    public DoubleStream mapToDouble(ToDoubleFunction<? super T> var1) {
        return null;
    }

    @Override
    public <R> Stream<R> flatMap(Function<? super T, ? extends Stream<? extends R>> var1) {
        return null;
    }

    @Override
    public IntStream flatMapToInt(Function<? super T, ? extends IntStream> var1) {
        return null;
    }

    @Override
    public LongStream flatMapToLong(Function<? super T, ? extends LongStream> var1) {
        return null;
    }

    @Override
    public DoubleStream flatMapToDouble(Function<? super T, ? extends DoubleStream> var1) {
        return null;
    }

    @Override
    public Stream<T> distinct() {
        return this;
    }

    @Override
    public Stream<T> sorted() {
        return this;
    }

    @Override
    public Stream<T> sorted(Comparator<? super T> var1) {
        return this;
    }

    @Override
    public Stream<T> peek(Consumer<? super T> var1) {
        return this;
    }

    @Override
    public Stream<T> limit(long var1) {
        return this;
    }

    @Override
    public Stream<T> skip(long var1) {
        return this;
    }

    @Override
    public void forEach(Consumer<? super T> var1) {
    }

    @Override
    public void forEachOrdered(Consumer<? super T> var1) {
    }

    @NotNull
    @Override
    public T[] toArray() {
        return this.ㅤࣦࣵࣥ;
    }

    @NotNull
    @Override
    public <A> A[] toArray(IntFunction<A[]> var1) {
        return (A[])this.ㅤࣦࣵࣥ;
    }

    @Override
    public T reduce(T var1, BinaryOperator<T> var2) {
        return null;
    }

    @NotNull
    @Override
    public Optional<T> reduce(BinaryOperator<T> var1) {
        return Optional.empty();
    }

    @Override
    public <U> U reduce(U var1, BiFunction<U, ? super T, U> var2, BinaryOperator<U> var3) {
        return null;
    }

    @Override
    public <R> R collect(Supplier<R> var1, BiConsumer<R, ? super T> var2, BiConsumer<R, R> var3) {
        return null;
    }

    @Override
    public <R, A> R collect(Collector<? super T, A, R> var1) {
        return null;
    }

    @NotNull
    @Override
    public Optional<T> min(Comparator<? super T> var1) {
        return Optional.empty();
    }

    @NotNull
    @Override
    public Optional<T> max(Comparator<? super T> var1) {
        return Optional.empty();
    }

    @Override
    public long count() {
        return 0L;
    }

    @Override
    public boolean anyMatch(Predicate<? super T> var1) {
        return false;
    }

    @Override
    public boolean allMatch(Predicate<? super T> var1) {
        return false;
    }

    @Override
    public boolean noneMatch(Predicate<? super T> var1) {
        return false;
    }

    @NotNull
    @Override
    public Optional<T> findFirst() {
        return Optional.empty();
    }

    @NotNull
    @Override
    public Optional<T> findAny() {
        return Optional.empty();
    }

    @NotNull
    @Override
    public Iterator<T> iterator() {
        return Collections.emptyIterator();
    }

    @NotNull
    @Override
    public Spliterator<T> spliterator() {
        return Spliterators.emptySpliterator();
    }

    @Override
    public boolean isParallel() {
        return false;
    }

    @NotNull
    public Stream<T> ㅤࣦࣵࣥ() {
        return this;
    }

    @NotNull
    public Stream<T> ㅤࣺ࣬ࣾ() {
        return this;
    }

    @NotNull
    public Stream<T> ㅤ࣮࣭ࣺ() {
        return this;
    }

    @NotNull
    public Stream<T> ㅤࣦࣵࣥ(@NotNull Runnable var1) {
        return this;
    }

    @Override
    public void close() {
    }
}
