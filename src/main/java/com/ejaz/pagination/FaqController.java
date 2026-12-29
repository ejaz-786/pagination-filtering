package com.ejaz.pagination;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/faqs")
public class FaqController {

   private final FaqService faqService;


//    pagination logic

    @GetMapping("/list")
    public List<Faq> getAllFaqs(
            @RequestParam(required = false , defaultValue = "1") int pageNo ,
            @RequestParam(required = false,defaultValue = "5") int pageSize,
            @RequestParam(required = false,defaultValue = "id")  String sortBy,
            @RequestParam(required = false,defaultValue = "ASC")  String sortDir,
            @RequestParam(required = false) Long id,
            @RequestParam(required = false) String question,
            @RequestParam(required = false) String answer,
            @RequestParam(required = false) String category

//            @RequestParam(required = false) String search - this is only for search
    ) {

        Sort sort = null;

        if(sortDir.equalsIgnoreCase("ASC")) {
           sort = Sort.by(sortBy).ascending();
        }
        else {
           sort = Sort.by(sortBy).descending();
        }

        Pageable pageRequest = PageRequest.of(pageNo-1, pageSize, sort);

        return faqService.getAllFaqs(pageRequest, id,question,answer,category);

    }
}
