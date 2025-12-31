package com.example.soaptest.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;




@Service
public class RequestDeduplicationService {
    private static final Logger log = LoggerFactory.getLogger(RequestDeduplicationService.class);

    private final ConcurrentHashMap<String, CompletableFuture<Object>> ongoingRequests = new ConcurrentHashMap<>();

    @SuppressWarnings("unchecked")
    public <T> CompletableFuture<T> deduplicate(String requestKey, Supplier<CompletableFuture<T>> requestSupplier) {
        log.info("Processing request with key: {} on thread: {}", requestKey, Thread.currentThread().getName());

        CompletableFuture<Object> future = ongoingRequests.compute(requestKey, (key, existingFuture) -> {
            if (existingFuture != null && !existingFuture.isDone()) {
                log.info("Duplicate request detected for key: {}. Returning existing future.", key);
                return existingFuture;
            }

            log.info("Creating new request for key: {}", key);
            CompletableFuture<T> newFuture = requestSupplier.get();

            // Remove from map when complete
            newFuture.whenComplete((result, throwable) -> {
                ongoingRequests.remove(key);
                if (throwable != null) {
                    log.error("Request failed for key: {}", key, throwable);
                } else {
                    log.info("Request completed for key: {}", key);
                }
            });

            return (CompletableFuture<Object>) (CompletableFuture<?>) newFuture;
        });

        return (CompletableFuture<T>) (CompletableFuture<?>) future;
    }

    public int getOngoingRequestCount() {
        return ongoingRequests.size();
    }

    public ConcurrentHashMap<String, CompletableFuture<Object>> getOngoingRequests() {
        return ongoingRequests;
    }

}
