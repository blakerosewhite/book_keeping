package com.bookKeeping.bookKeeping.specification;

import com.bookKeeping.bookKeeping.criteria.TransactionCriteria;
import com.bookKeeping.bookKeeping.model.Transaction;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class TransactionSpecification {


    public static Specification<Transaction> withSearchCriteria(TransactionCriteria criteria) {
        return (Root<Transaction> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            datePickerFilter( predicates, criteria.getYear(), criteria.getMonth(), criteria.getDay(),"transferDate", root, criteriaBuilder, query);

            return criteriaBuilder.and(predicates.toArray(predicates.toArray(new Predicate[0])));
        };

    }

    private static   void datePickerFilter(List<Predicate> predicates, Integer year,
                                           Short month, Short day, String fieldName, Root<Transaction> root,
                                           CriteriaBuilder criteriaBuilder, CriteriaQuery<?> query) {

        if (year != null && month != null && day != null) {
            predicates.add(  criteriaBuilder.equal(
                    criteriaBuilder.function("DATE_PART", Integer.class, criteriaBuilder.literal("day"), root.get(fieldName)),
                    day ));
            predicates.add(  criteriaBuilder.equal(
                    criteriaBuilder.function("DATE_PART", Integer.class, criteriaBuilder.literal("year"), root.get(fieldName)),
                    year ));
            predicates.add(  criteriaBuilder.equal(
                    criteriaBuilder.function("DATE_PART", Integer.class, criteriaBuilder.literal("month"), root.get(fieldName)),
                    month));
        }else if (year != null && month != null) {
            predicates.add(  criteriaBuilder.equal(
                    criteriaBuilder.function("DATE_PART", Integer.class, criteriaBuilder.literal("year"), root.get(fieldName)),
                    year ));
            predicates.add(  criteriaBuilder.equal(
                    criteriaBuilder.function("DATE_PART", Integer.class, criteriaBuilder.literal("month"), root.get(fieldName)),
                    month));
        } else if (year != null) {
            predicates.add(  criteriaBuilder.equal(
                    criteriaBuilder.function("DATE_PART", Integer.class, criteriaBuilder.literal("year"), root.get(fieldName)),
                    year ));
        }


    }
}
