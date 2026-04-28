package org.example.kiem_tra_java_001.repository;

import org.example.kiem_tra_java_001.model.Artwork;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IArtworkRepository extends JpaRepository<Artwork,Long> {
}
