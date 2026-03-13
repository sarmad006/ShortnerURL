package com.example.URLShortnerService.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.URLShortnerService.Entity.ShortenerURL;

import java.util.Optional;

@Repository
public interface ShortURLRepository extends JpaRepository<ShortenerURL, Long> {

    Optional<ShortenerURL> findByShortCode(String shortCode);

    Optional<ShortenerURL> findByOriginalURL(String originalURL);
}