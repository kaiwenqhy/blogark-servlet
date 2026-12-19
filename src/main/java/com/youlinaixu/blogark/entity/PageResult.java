package com.youlinaixu.blogark.entity;

import java.util.List;

public class PageResult<T> {

    /** 总记录数（全表） */
    private int total;

    /** 当前页码，从 1 开始 */
    private int page;

    /** 每页条数 */
    private int size;

    /** 总页数 */
    private int pages;

    /** 当前页的数据 */
    private List<T> list;

    /** 无参构造 */
    public PageResult() {
    }

    /** 全参构造*/
    public PageResult(int total, int page, int size, int pages, List<T> list) {
        this.total = total;
        this.page = page;
        this.size = size;
        this.pages = pages;
        this.list = list;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    public List<T> getList() {
        return list;
    }

    public void setList(List<T> list) {
        this.list = list;
    }

    @Override
    public String toString() {
        return "PageResult{" +
                "total=" + total +
                ", page=" + page +
                ", size=" + size +
                ", pages=" + pages +
                ", listSize=" + (list == null ? 0 : list.size()) +
                '}';
    }
}
