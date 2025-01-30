package ar.com.dispositivos.commons.page;

public class PagePageableDTO {

	private PageSortDTO sort;
	private int pageNumber;
	private int pageSize;
	private int offset;
	private Boolean paged;
	private Boolean unpaged;

	public PageSortDTO getSort() {
		return sort;
	}

	public void setSort(PageSortDTO sort) {
		this.sort = sort;
	}

	public int getPageNumber() {
		return pageNumber;
	}

	public void setPageNumber(int pageNumber) {
		this.pageNumber = pageNumber;
	}

	public int getPageSize() {
		return pageSize;
	}

	public void setPageSize(int pageSize) {
		this.pageSize = pageSize;
	}

	public int getOffset() {
		return offset;
	}

	public void setOffset(int offset) {
		this.offset = offset;
	}

	public Boolean getPaged() {
		return paged;
	}

	public void setPaged(Boolean paged) {
		this.paged = paged;
	}

	public Boolean getUnpaged() {
		return unpaged;
	}

	public void setUnpaged(Boolean unpaged) {
		this.unpaged = unpaged;
	}

}
