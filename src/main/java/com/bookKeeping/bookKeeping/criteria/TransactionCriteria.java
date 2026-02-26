package com.bookKeeping.bookKeeping.criteria;

import jakarta.validation.constraints.NotNull;

import java.util.Arrays;

public class TransactionCriteria {

    private String fromAccountId;
    private String toAccountId;
    private Short month;
    private Integer year;
    private Short day;
    private Integer page = 0;
    private Integer size = 5;
    private String [] sort = {"","transferDate"};

    public String getFromAccountId() {
        return fromAccountId;
    }

    public void setFromAccountId(String fromAccountId) {
        this.fromAccountId = fromAccountId;
    }

    public String getToAccountId() {
        return toAccountId;
    }

    public void setToAccountId(String toAccountId) {
        this.toAccountId = toAccountId;
    }

    public Short getMonth() {
        return month;
    }

    public void setMonth(Short month) {
        this.month = month;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public Short getDay() {
        return day;
    }

    public void setDay(Short day) {
        this.day = day;
    }

    public Integer getPage() {
        return page;
    }

    public void setPage(Integer page) {
        this.page = page;
    }

    public Integer getSize() {
        return size;
    }

    public void setSize(Integer size) {
        this.size = size;
    }

    public String[] getSort() {
        return sort;
    }

    public void setSort(String[] sort) {
        this.sort = sort;
    }

    @Override
    public String toString() {
        return "TransactionCriteria{" +
                "fromAccountId='" + fromAccountId + '\'' +
                ", toAccountId='" + toAccountId + '\'' +
                ", month=" + month +
                ", year=" + year +
                ", day=" + day +
                ", page=" + page +
                ", size=" + size +
                ", sort=" + Arrays.toString(sort) +
                '}';
    }
}
