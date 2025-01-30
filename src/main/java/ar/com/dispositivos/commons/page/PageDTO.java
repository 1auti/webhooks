package ar.com.dispositivos.commons.page;

import java.util.List;

public class PageDTO<T> {

	public static final String SORT_ASC = "ASC";
	public static final String SORT_DESC = "DESC";

	private List<T> content;

	private PagePageableDTO pageable;

	private long totalElements;

	private long totalPages;
	private Boolean last;

	private PageSortDTO sort;

	private Boolean first;
	private int numberOfElements;
	private int size;
	private int number;
	private Boolean empty;

	public List<T> getContent() {
		return content;
	}

	public void setContent(List<T> content) {
		this.content = content;
	}

	public PagePageableDTO getPageable() {
		return pageable;
	}

	public void setPageable(PagePageableDTO pageable) {
		this.pageable = pageable;
	}

	public long getTotalElements() {
		return totalElements;
	}

	public void setTotalElements(long totalElements) {
		this.totalElements = totalElements;
	}

	public long getTotalPages() {
		return totalPages;
	}

	public void setTotalPages(long totalPages) {
		this.totalPages = totalPages;
	}

	public Boolean getLast() {
		return last;
	}

	public void setLast(Boolean last) {
		this.last = last;
	}

	public PageSortDTO getSort() {
		return sort;
	}

	public void setSort(PageSortDTO sort) {
		this.sort = sort;
	}

	public Boolean getFirst() {
		return first;
	}

	public void setFirst(Boolean first) {
		this.first = first;
	}

	public int getNumberOfElements() {
		return numberOfElements;
	}

	public void setNumberOfElements(int numberOfElements) {
		this.numberOfElements = numberOfElements;
	}

	public int getSize() {
		return size;
	}

	public void setSize(int size) {
		this.size = size;
	}

	public int getNumber() {
		return number;
	}

	public void setNumber(int number) {
		this.number = number;
	}

	public Boolean getEmpty() {
		return empty;
	}

	public void setEmpty(Boolean empty) {
		this.empty = empty;
	}

	public static String getSortAsc() {
		return SORT_ASC;
	}

	public static String getSortDesc() {
		return SORT_DESC;
	}

	public PageDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

}
