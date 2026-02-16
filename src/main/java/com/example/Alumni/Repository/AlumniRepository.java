package com.example.Alumni.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Alumni.entity.Alumni;

@Repository
public interface AlumniRepository extends JpaRepository<Alumni, Long> {
}
