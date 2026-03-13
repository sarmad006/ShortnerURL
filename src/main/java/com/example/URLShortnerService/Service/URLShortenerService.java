package com.example.URLShortnerService.Service;

import com.example.URLShortnerService.Entity.ShortenerURL;
import com.example.URLShortnerService.Repository.ShortURLRepository;
import com.example.URLShortnerService.util.ShortCodeGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class URLShortenerService {

    @Autowired
    private ShortURLRepository repository;

    @Autowired
    private ShortCodeGenerator codeGenerator;

    @Transactional
    public String createShortURL(String originalURL) {
        // Check if URL already exists
        Optional<ShortenerURL> existing = repository.findByOriginalURL(originalURL);
        if (existing.isPresent()) {
            return existing.get().getShortCode();
        }

        // Generate unique short code, handling collisions
        String shortCode;
        do {
            shortCode = codeGenerator.generateShortCode();
        } while (repository.findByShortCode(shortCode).isPresent());

        // Save new URL
        ShortenerURL urlEntity = new ShortenerURL();
        urlEntity.setShortCode(shortCode);
        urlEntity.setOriginalURL(originalURL);
        repository.save(urlEntity);

        return shortCode;
    }

    public String getOriginalURL(String shortCode) {
        Optional<ShortenerURL> urlEntity = repository.findByShortCode(shortCode);
        return urlEntity.map(ShortenerURL::getOriginalURL).orElse(null);
    }

    public Optional<ShortenerURL> findByShortCode(String shortCode) {
        return repository.findByShortCode(shortCode);
    }
}