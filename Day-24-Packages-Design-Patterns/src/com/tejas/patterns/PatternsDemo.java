package com.tejas.patterns;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class PatternsDemo {

    // ================= 1. SINGLETON =================
    static class EagerSingleton {
        private static final EagerSingleton INSTANCE = new EagerSingleton();

        private EagerSingleton() {
            System.out.println("   EagerSingleton created");
        }

        static EagerSingleton getInstance() { return INSTANCE; }
    }

    static class LazySingleton {
        private static volatile LazySingleton instance;   // volatile zaroori

        private LazySingleton() {
            System.out.println("   LazySingleton created");
        }

        static LazySingleton getInstance() {
            if (instance == null) {                        // 1st check (bina lock)
                synchronized (LazySingleton.class) {
                    if (instance == null) {                // 2nd check (lock ke saath)
                        instance = new LazySingleton();
                    }
                }
            }
            return instance;
        }
    }

    enum EnumSingleton {
        INSTANCE;
        private int counter = 0;
        int next() { return ++counter; }
    }

    private static void singletonDemo() {
        System.out.println("=== 1. SINGLETON ===");
        System.out.println("Calling Eager.getInstance() twice:");
        EagerSingleton e1 = EagerSingleton.getInstance();
        EagerSingleton e2 = EagerSingleton.getInstance();
        System.out.println("   e1 == e2 : " + (e1 == e2));

        System.out.println("Calling Lazy.getInstance() twice:");
        LazySingleton l1 = LazySingleton.getInstance();
        LazySingleton l2 = LazySingleton.getInstance();
        System.out.println("   l1 == l2 : " + (l1 == l2));

        EnumSingleton.INSTANCE.next();
        EnumSingleton.INSTANCE.next();
        System.out.println("Enum singleton counter: " + EnumSingleton.INSTANCE.next());
    }

    // ================= 2. FACTORY =================
    interface Shape {
        double area();
        String name();
    }

    static class Circle implements Shape {
        private final double r;

        Circle(double r) {
            if (r <= 0) {
                throw new IllegalArgumentException("Radius must be positive");
            }
            this.r = r;
        }

        @Override
        public double area() { return Math.PI * r * r; }

        @Override
        public String name() { return "Circle"; }
    }

    static class Rectangle implements Shape {
        private final double w, h;

        Rectangle(double w, double h) {
            if (w <= 0 || h <= 0) {
                throw new IllegalArgumentException("Width and height must be positive");
            }
            this.w = w;
            this.h = h;
        }

        @Override
        public double area() { return w * h; }

        @Override
        public String name() { return "Rectangle"; }
    }

    static class Square implements Shape {
        private final double side;

        Square(double side) {
            if (side <= 0) {
                throw new IllegalArgumentException("Side must be positive");
            }
            this.side = side;
        }

        @Override
        public double area() { return side * side; }

        @Override
        public String name() { return "Square"; }
    }

    static class ShapeFactory {
        static Shape create(String type, double... dims) {
            if (type == null) {
                throw new IllegalArgumentException("Shape type cannot be null");
            }
            switch (type.toLowerCase()) {
                case "circle":
                    requireDims(type, dims, 1);
                    return new Circle(dims[0]);
                case "rectangle":
                    requireDims(type, dims, 2);
                    return new Rectangle(dims[0], dims[1]);
                case "square":
                    requireDims(type, dims, 1);
                    return new Square(dims[0]);
                default:
                    throw new IllegalArgumentException("Unknown shape: " + type);
            }
        }

        private static void requireDims(String type, double[] dims, int expected) {
            if (dims == null || dims.length < expected) {
                throw new IllegalArgumentException(
                        type + " requires at least " + expected + " dimension(s)");
            }
        }
    }

    private static void factoryDemo() {
        System.out.println("=== 2. FACTORY ===");
        Shape[] shapes = {
            ShapeFactory.create("circle", 2),
            ShapeFactory.create("rectangle", 3, 4),
            ShapeFactory.create("square", 5)
        };
        for (Shape s : shapes) {
            System.out.println("   " + s.name() + " area = " + String.format("%.2f", s.area()));
        }
        try {
            ShapeFactory.create("triangle");
        } catch (IllegalArgumentException ex) {
            System.out.println("   Error: " + ex.getMessage());
        }
    }

    // ================= 3. STRATEGY =================
    @FunctionalInterface
    interface DiscountStrategy {
        int apply(int price);
    }

    static class Checkout {
        private DiscountStrategy strategy = price -> price;   // default: no discount

        void setStrategy(DiscountStrategy strategy) {
            this.strategy = Objects.requireNonNull(strategy, "DiscountStrategy cannot be null");
        }

        int pay(int price) {
            if (price < 0) {
                throw new IllegalArgumentException("Price cannot be negative");
            }
            return strategy.apply(price);
        }
    }

    private static void strategyDemo() {
        System.out.println("=== 3. STRATEGY ===");
        Checkout checkout = new Checkout();

        Map<String, DiscountStrategy> strategies = new LinkedHashMap<>();
        strategies.put("none", price -> price);
        strategies.put("festive", price -> price - price * 10 / 100);
        strategies.put("student", price -> price - price * 20 / 100);

        for (Map.Entry<String, DiscountStrategy> e : strategies.entrySet()) {
            checkout.setStrategy(e.getValue());          // runtime par algorithm badla
            System.out.println("   " + e.getKey() + " -> " + checkout.pay(1000));
        }
    }

    // ================= 4. OBSERVER =================
    @FunctionalInterface
    interface PriceListener {
        void onPriceChange(String symbol, int oldPrice, int newPrice);
    }

    static class StockTicker {
        private final String symbol;
        private int price;
        private final List<PriceListener> listeners = new ArrayList<>();

        StockTicker(String symbol, int price) {
            this.symbol = Objects.requireNonNull(symbol, "Symbol cannot be null");
            if (price <= 0) {
                throw new IllegalArgumentException("Initial price must be positive");
            }
            this.price = price;
        }

        void subscribe(PriceListener l) {
            listeners.add(Objects.requireNonNull(l, "PriceListener cannot be null"));
        }

        void unsubscribe(PriceListener l) { listeners.remove(l); }

        void setPrice(int newPrice) {
            if (newPrice <= 0) {
                throw new IllegalArgumentException("Price must be positive");
            }
            if (newPrice == this.price) {
                return;
            }
            int old = this.price;
            this.price = newPrice;
            for (PriceListener l : new ArrayList<>(listeners)) {
                l.onPriceChange(symbol, old, newPrice);
            }
        }
    }

    private static void observerDemo() {
        System.out.println("=== 4. OBSERVER ===");
        StockTicker ticker = new StockTicker("TCS", 3500);

        PriceListener logger = (sym, oldP, newP) ->
                System.out.println("   [Logger] " + sym + ": " + oldP + " -> " + newP);
        PriceListener alert = (sym, oldP, newP) -> {
            if (oldP <= 0) return;
            long pct = Math.abs((long) newP - oldP) * 100 / oldP;
            if (pct >= 2) {
                System.out.println("   [Alert] " + sym + " moved by " + pct + "%");
            }
        };

        ticker.subscribe(logger);
        ticker.subscribe(alert);
        ticker.setPrice(3550);
        ticker.setPrice(3700);

        ticker.unsubscribe(alert);
        System.out.println("   (alert unsubscribed)");
        ticker.setPrice(3600);
    }

    public static void main(String[] args) {
        singletonDemo();
        System.out.println();
        factoryDemo();
        System.out.println();
        strategyDemo();
        System.out.println();
        observerDemo();
    }
}
