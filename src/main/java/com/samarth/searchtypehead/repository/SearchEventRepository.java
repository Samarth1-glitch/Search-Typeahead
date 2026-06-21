package com.samarth.searchtypehead.repository;

import com.samarth.searchtypehead.model.SearchEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SearchEventRepository
        extends JpaRepository<SearchEvent, Long> {
}