package com.github.diszexuf.spring.proxy;

import com.github.diszexuf.spring.proxy.bean.Customer;
import com.github.diszexuf.spring.proxy.bean.IWaiter;
import com.github.diszexuf.spring.proxy.config.ApplicationConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        Image image = new ProxyImage("sample.jpeg");
        image.display();
        image.display();

        ApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfig.class);
        IWaiter john = context.getBean("john", IWaiter.class);
        Customer andrew = context.getBean("andrew", Customer.class);
        Customer julia = context.getBean("julia", Customer.class);
        Customer nina = context.getBean("nina", Customer.class);

        for (int i = 0; i < 3; i++) {
            new Thread(() -> andrew.placeOrder(john)).start();
            new Thread(() -> julia.placeOrder(john)).start();
            new Thread(() -> nina.placeOrder(john)).start();
        }
    }

    interface Image {
        void display();
    }

    static class RealImage implements Image {
        private final String fileName;

        public RealImage(String fileName) {
            this.fileName = fileName;
            loadFromDisk();
        }

        private void loadFromDisk() {
            System.out.println("Loading image: " + fileName);
        }

        @Override
        public void display() {
            System.out.println("Displaying image: " + fileName);
        }
    }

    static class ProxyImage implements Image {
        private RealImage realImage;

        private final String fileName;

        public ProxyImage(String fileName) {
            this.fileName = fileName;
        }

        @Override
        public void display() {
            if (realImage == null) {
                realImage = new RealImage(fileName);
            }

            realImage.display();
        }
    }
}
