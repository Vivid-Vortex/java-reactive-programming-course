package com.vinsguru.sec01.publisher;

import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

public class PublisherImpl implements Publisher<String> {
    SubscriptionImpl subscription = null;
    @Override
    public void subscribe(Subscriber<? super String> subscriber) {
        subscription = new SubscriptionImpl(subscriber);
        // subscription is the handle for the subscriber to interact with the publisher
        subscriber.onSubscribe(subscription);
    }

    public SubscriptionImpl getSubscription() {
        return subscription;
    }
}
