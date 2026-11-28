package com.sentura.news.service;

import com.sentura.news.model.News;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/** In-memory store. Data is lost when the backend restarts (allowed by the task). */
@Service
public class NewsService {

    private final Map<Long, News> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    public NewsService() {
        // sample data so the list is not empty on first open
        create(new News(null, "Welcome to the News App", "This is a sample post. Edit or delete it.", "Admin"));
        create(new News(null, "Spring Boot + React", "A small CRUD application built for the technical test.", null));
    }

    public List<News> findAll() {
        List<News> list = new ArrayList<>(store.values());
        list.sort((a, b) -> Long.compare(a.getId(), b.getId()));
        return list;
    }

    public Optional<News> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public News create(News news) {
        news.setId(sequence.incrementAndGet());
        store.put(news.getId(), news);
        return news;
    }

    public Optional<News> update(Long id, News updated) {
        News existing = store.get(id);
        if (existing == null) {
            return Optional.empty();
        }
        existing.setTitle(updated.getTitle());
        existing.setContent(updated.getContent());
        existing.setAuthor(updated.getAuthor());
        return Optional.of(existing);
    }

    public boolean delete(Long id) {
        return store.remove(id) != null;
    }
}
