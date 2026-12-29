package com.ejaz.pagination;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FaqService {

   private final FaqRepository faqRepository;



    public List<Faq> getAllFaqs(Pageable pageRequest, String search) {

        if(search == null) {
            return  faqRepository.findAll(pageRequest).getContent();
        }
        else {
            return faqRepository.findByCategory(search, pageRequest).getContent();
        }

    }
}
