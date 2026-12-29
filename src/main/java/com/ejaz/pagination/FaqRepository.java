package com.ejaz.pagination;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;


@Repository
public interface FaqRepository extends JpaRepository<Faq,Long> , JpaSpecificationExecutor<Faq> {
    Page<Faq> findByCategory(String category , Pageable pageable);

}
