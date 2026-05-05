package LyThuyet;
import java.util.*;
import java.util.stream.*;

public class Lythuyet {
    /**
     * Từ collection (List, set)
     *Arrays.asList("a", "b").stream();
     * Từ Mảng (Array)
     *Arrays.stream(new Integer[]{1,2,3};);
     * Từ Giá trị tính
     *Stream.of("A", "B", "C"};
     * Máy phát vô hạn (Infinite Gennerators)
     *Stream.iterate(0, n -> n + 1);
     *Stream.generate(Math::random);
     *
     * ===== Inrermediate Operations (toan tu trung gian) ======
     * filter(Predicate<T>) -> loc phan tu thoa man
     * map(Function<T,R> -> bien doi tung phan tu)
     * flatMap(Function<T, Stream<R>>) -> phẳng hóa
     * distinct() -> loại trùng lặp
     * limit(long n) -> lấy tối đa n phần tử
     * skip(long n) -> bỏ qua n phần tử đầu
     * sorted() / sorted(Comparator) -> sắp xếp
     */



    /**
     * ===== NGUỒN TẠO STREAM (Stream Sources) =====
     *
     * Từ Collection (List, Set, Queue,...)
     *   list.stream();
     *   list.parallelStream();
     *
     * Từ Mảng (Array)
     *   Arrays.stream(new Integer[]{1, 2, 3});
     *   Arrays.stream(arr, fromIndex, toIndex);   // stream từ đoạn mảng
     *
     * Từ Giá Trị Tĩnh
     *   Stream.of("A", "B", "C");
     *   Stream.ofNullable(value);                 // Java 9 - tránh NPE
     *   Stream.empty();                           // stream rỗng
     *
     * Máy Phát Vô Hạn (Infinite Generators)
     *   Stream.iterate(0, n -> n + 1);            // 0, 1, 2, 3, ...
     *   Stream.iterate(0, n -> n < 10, n -> n+1); // Java 9 - có điều kiện dừng
     *   Stream.generate(Math::random);            // random liên tục
     *
     * Từ String / CharSequence
     *   "hello world".chars();                    // IntStream của từng char
     *   Pattern.compile(",").splitAsStream("a,b,c");
     *
     * Từ File / I/O
     *   Files.lines(Path.of("file.txt"));         // mỗi dòng là 1 phần tử
     *   Files.walk(path);                         // duyệt thư mục đệ quy
     *   Files.list(path);                         // liệt kê thư mục
     *   BufferedReader.lines();
     *
     * Stream Số Nguyên / Số Thực (Primitive Streams)
     *   IntStream.range(0, 10);                   // [0, 10)
     *   IntStream.rangeClosed(1, 10);             // [1, 10]
     *   IntStream.of(1, 2, 3);
     *   LongStream.range(0L, 100L);
     *   DoubleStream.of(1.1, 2.2, 3.3);
     *
     *
     * ===== INTERMEDIATE OPERATIONS (Toán Tử Trung Gian) =====
     * → Lazy (lười biếng): chỉ chạy khi có Terminal Operation
     *
     * LỌC & CẮT
     *   filter(Predicate<T>)            → giữ phần tử thỏa điều kiện
     *   distinct()                      → loại bỏ trùng lặp (dùng equals)
     *   limit(long n)                   → lấy tối đa n phần tử đầu
     *   skip(long n)                    → bỏ qua n phần tử đầu
     *   takeWhile(Predicate<T>)         → Java 9: lấy khi còn thỏa, dừng ngay khi sai
     *   dropWhile(Predicate<T>)         → Java 9: bỏ khi còn thỏa, lấy từ khi sai
     *
     * BIẾN ĐỔI (Mapping)
     *   map(Function<T, R>)             → biến đổi từng phần tử T → R
     *   mapToInt(ToIntFunction<T>)      → chuyển sang IntStream
     *   mapToLong(ToLongFunction<T>)    → chuyển sang LongStream
     *   mapToDouble(ToDoubleFunction<T>)→ chuyển sang DoubleStream
     *   mapToObj(IntFunction<R>)        → từ primitive stream → Object stream
     *   flatMap(Function<T, Stream<R>>) → biến đổi rồi làm phẳng 1 cấp
     *   flatMapToInt(...)               → flatMap → IntStream
     *   flatMapToLong(...)              → flatMap → LongStream
     *   flatMapToDouble(...)            → flatMap → DoubleStream
     *   peek(Consumer<T>)               → xem/debug từng phần tử, không thay đổi stream
     *
     * SẮP XẾP
     *   sorted()                        → sắp xếp tự nhiên (Comparable)
     *   sorted(Comparator<T>)           → sắp xếp theo Comparator tùy chỉnh
     *
     * SONG SONG
     *   parallel()                      → chuyển stream thành parallel stream
     *   sequential()                    → chuyển lại thành sequential stream
     *   unordered()                     → bỏ ràng buộc thứ tự (tăng hiệu năng parallel)
     *
     *
     * ===== TERMINAL OPERATIONS (Toán Tử Kết Thúc) =====
     * → Eager: kích hoạt toàn bộ pipeline, stream bị đóng sau khi gọi
     *
     * THU THẬP KẾT QUẢ (Collecting)
     *   collect(Collector<T, A, R>)     → gom vào Collection, Map, String,...
     *     └─ Collectors.toList()
     *     └─ Collectors.toSet()
     *     └─ Collectors.toUnmodifiableList()        // Java 10
     *     └─ Collectors.toCollection(TreeSet::new)
     *     └─ Collectors.toMap(keyFn, valueFn)
     *     └─ Collectors.toMap(keyFn, valueFn, mergeFn)
     *     └─ Collectors.groupingBy(classifier)
     *     └─ Collectors.groupingBy(classifier, downstream)
     *     └─ Collectors.partitioningBy(predicate)
     *     └─ Collectors.partitioningBy(predicate, downstream)
     *     └─ Collectors.joining()
     *     └─ Collectors.joining(delimiter)
     *     └─ Collectors.joining(delimiter, prefix, suffix)
     *     └─ Collectors.counting()
     *     └─ Collectors.summingInt/Long/Double(fn)
     *     └─ Collectors.averagingInt/Long/Double(fn)
     *     └─ Collectors.summarizingInt/Long/Double(fn) // trả IntSummaryStatistics
     *     └─ Collectors.minBy(comparator)
     *     └─ Collectors.maxBy(comparator)
     *     └─ Collectors.mapping(fn, downstream)
     *     └─ Collectors.flatMapping(fn, downstream)   // Java 9
     *     └─ Collectors.filtering(pred, downstream)   // Java 9
     *     └─ Collectors.teeing(c1, c2, mergeFn)       // Java 12: gom vào 2 collector
     *     └─ Collectors.toMap(...) / toConcurrentMap(...)
     *
     * LẶP & TIÊU THỤ
     *   forEach(Consumer<T>)            → lặp qua từng phần tử (không đảm bảo thứ tự với parallel)
     *   forEachOrdered(Consumer<T>)     → lặp đúng thứ tự (an toàn với parallel)
     *
     * TÌM KIẾM
     *   findFirst()                     → Optional<T>: phần tử đầu tiên
     *   findAny()                       → Optional<T>: bất kỳ phần tử nào (nhanh hơn với parallel)
     *
     * KIỂM TRA ĐIỀU KIỆN
     *   anyMatch(Predicate<T>)          → true nếu có ít nhất 1 phần tử thỏa
     *   allMatch(Predicate<T>)          → true nếu TẤT CẢ phần tử thỏa
     *   noneMatch(Predicate<T>)         → true nếu KHÔNG CÓ phần tử nào thỏa
     *
     * ĐẾM & THỐNG KÊ
     *   count()                         → long: tổng số phần tử
     *   min(Comparator<T>)              → Optional<T>: phần tử nhỏ nhất
     *   max(Comparator<T>)              → Optional<T>: phần tử lớn nhất
     *
     * (Chỉ dùng trên IntStream / LongStream / DoubleStream)
     *   sum()                           → tổng
     *   average()                       → OptionalDouble: trung bình
     *   summaryStatistics()             → count, sum, min, max, average cùng lúc
     *   asLongStream() / asDoubleStream()
     *   boxed()                         → chuyển int/long/double → Integer/Long/Double stream
     *
     * RÚT GỌN (Reduction)
     *   reduce(BinaryOperator<T>)               → Optional<T>
     *   reduce(T identity, BinaryOperator<T>)   → T
     *   reduce(U identity, BiFunction<U,T,U>, BinaryOperator<U>) → U (cho parallel)
     *
     * CHUYỂN SANG MẢNG
     *   toArray()                       → Object[]
     *   toArray(IntFunction<T[]>)       → T[]  ví dụ: toArray(String[]::new)
     *
     * CHUYỂN SANG LIST (Java 16+)
     *   toList()                        → List<T> bất biến (immutable), ngắn hơn collect(toList())
     *
     * ITERATOR / SPLITERATOR (nâng cao)
     *   iterator()                      → Iterator<T>: duyệt thủ công
     *   spliterator()                   → Spliterator<T>: dùng cho parallel / custom
     *
     * THÔNG TIN STREAM
     *   isParallel()                    → kiểm tra stream đang là parallel hay không
     *   close()                         → đóng stream (dùng trong try-with-resources với I/O stream)
     */
}
