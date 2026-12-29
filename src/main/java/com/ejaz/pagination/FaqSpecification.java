package com.ejaz.pagination;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.jspecify.annotations.Nullable;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class FaqSpecification {

    public static Specification<Faq> getSpecification(Long id ,String question ,String answer,String category) {
       return new Specification<Faq>() {
           @Override
           public @Nullable Predicate toPredicate(Root<Faq> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) {
//               if(search == null || search.isEmpty()) {
//                   criteriaBuilder.conjunction();
//               }

               List<Predicate> list = new ArrayList<>();

//               list.add(criteriaBuilder.equal(root.get("category"),search)); // this is exact match

//               list.add(criteriaBuilder.like(root.get("category"),"%"+search+"%"));
//               list.add(criteriaBuilder.like(root.get("question"),"%"+search+"%"));

               if(question!= null && !question.isEmpty()) {
                   list.add(criteriaBuilder.equal(root.get("question"),question));
               }
               if(answer!= null && !answer.isEmpty()) {
                   list.add(criteriaBuilder.equal(root.get("answer"),answer));
               }
               if(category!= null && !category.isEmpty()) {
                   list.add(criteriaBuilder.equal(root.get("category"),category));
               }
               if(id!= null ) {
                   list.add(criteriaBuilder.equal(root.get("id"),id));
               }

//               select * from faqs where category=:search or question=:search
               return criteriaBuilder.or(list.toArray(new Predicate[0]));
           }
       };
    }
}
