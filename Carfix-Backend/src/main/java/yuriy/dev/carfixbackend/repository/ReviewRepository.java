package yuriy.dev.carfixbackend.repository;

import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import yuriy.dev.carfixbackend.model.Review;

import java.sql.Date;
import java.util.UUID;

@Repository
public interface ReviewRepository extends JpaRepository<Review, UUID> {
    long countReviewsByUser_IdAndReviewDateBetween(UUID userId, Date reviewDateAfter, Date reviewDateBefore, Limit limit);
}
