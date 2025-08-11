package spring.mvc.spring_pj_ict05.page;

public class Paging {
	
	private int pageSize = 10;	// 1page?‹¹ ê²Œì‹œê¸??˜ ê°??ˆ˜ë¥? ì§?? •
	private int count = 0;		// ? „ì²´ê??˜ ê°??ˆ˜ë¥? ???¥?•˜?Š” ë³??ˆ˜
	private int number = 0;		// ?˜?´ì§?ë²ˆí˜¸
	private String pageNum;     
	
	private int startRow;		// ?˜?´ì§?ë³? ?‹œ?‘ë²ˆí˜¸
	private int endRow;			// ?˜?´ì§?ë³? ?ë²ˆí˜¸
	
	private int currentPage;	// ?˜„?¬?˜?´ì§?
	private int pageCount;
	private int startPage;
	private int pageBlock;
	private int endPage;
	
	private int prev;			// ?´? „
	private int next;			// ?‹¤?Œ
	
	// ?ƒ?„±?
	public Paging() {}
	
	public Paging(String pageNum) {
		
		// pageNum?´ ?—†?Š” ê²½ìš°(ë§¨ì²˜?Œ board_list.jspë¥? ?´ë¦??•˜ê±°ë‚˜, ?ˆ˜? • ?‚­? œ ?“± ?‹¤ë¥? ê²Œì‹œê¸??—?„œ ?˜?´ì§?ë¥? ?´ë¦??•  ?•Œ) nullì²˜ë¦¬?˜ë¯?ë¡? 1ë¡? ?„¤? • 
		if(pageNum == null) {
			pageNum = "1";
		}
		
		this.pageNum = pageNum;
		
		currentPage = Integer.parseInt(pageNum);  // ?˜„?¬?˜?´ì§?
		
		System.out.println("=====================");
		System.out.println("pageNum => " + pageNum);
		System.out.println("currentPage => " + currentPage);
	}

	// getter setter ---------------
	public int getPageSize() {
		return pageSize;
	}

	public void setPageSize(int pageSize) {
		this.pageSize = pageSize;
	}

	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}

	public int getNumber() {
		return number;
	}

	public void setNumber(int number) {
		this.number = number;
	}

	public String getPageNum() {
		return pageNum;
	}

	public void setPageNum(String pageNum) {
		this.pageNum = pageNum;
	}

	public int getStartRow() {
		return startRow;
	}

	public void setStartRow(int startRow) {
		this.startRow = startRow;
	}

	public int getEndRow() {
		return endRow;
	}

	public void setEndRow(int endRow) {
		this.endRow = endRow;
	}

	public int getCurrentPage() {
		return currentPage;
	}

	public void setCurrentPage(int currentPage) {
		this.currentPage = currentPage;
	}

	public int getPageCount() {
		return pageCount;
	}

	public void setPageCount(int pageCount) {
		this.pageCount = pageCount;
	}

	public int getStartPage() {
		return startPage;
	}

	public void setStartPage(int startPage) {
		this.startPage = startPage;
	}

	public int getPageBlock() {
		return pageBlock;
	}

	public void setPageBlock(int pageBlock) {
		this.pageBlock = pageBlock;
	}

	public int getEndPage() {
		return endPage;
	}

	public void setEndPage(int endPage) {
		this.endPage = endPage;
	}

	public int getPrev() {
		return prev;
	}

	public void setPrev(int prev) {
		this.prev = prev;
	}

	public int getNext() {
		return next;
	}

	public void setNext(int next) {
		this.next = next;
	}
	
	// getter setter E ---------------
	
	public void setTotalCount(int count) {  
		this.count = count;  // ? „ì²? ê²Œì‹œê¸? ê±´ìˆ˜
		
		startRow = (currentPage - 1) * pageSize + 1;   // ?˜?´ì§?ë³? ?‹œ?‘ë²ˆí˜¸ => start?— ?•´?‹¹ (1)
		endRow =  currentPage * pageSize;    // ?˜?´ì§?ë³? ?ë²ˆí˜¸ => end?— ?•´?‹¹(10)
		
		System.out.println("startRow => " + startRow);
		System.out.println("endRow => " + endRow);
		
		this.number = count - (currentPage - 1) * pageSize;  // ?˜?´ì§?ë²ˆí˜¸(1)
		
		// ?˜?´ì§? ê³„ì‚°
		pageCalculator();
	}

	// ?˜?´ì§? ê³„ì‚°
	public void pageCalculator() {
		if(count > 0) {
			pageCount = count / pageSize + (count % pageSize == 0 ? 0 : 1);
			System.out.println("pageCount : " + pageCount);
			
			startPage = 1;
			
			if(currentPage % 10 != 0) {
				startPage = (int)(currentPage / 10) * 10 + 1;
			}
			else {
				startPage = ((int)(currentPage / 10) - 1) * 10 + 1;
			}
			
			// System.out.println("startPage : " + startPage);
			
			pageBlock = 10;
			endPage = startPage + pageBlock - 1;
			
			if(endPage > pageCount) endPage = pageCount;
			// System.out.println("endPage : " + endPage);
			
			// ?´? „
			if(startPage > pageSize) prev = startPage - 10;
			
			// ?‹¤?Œ
			if(startPage < pageCount) next = startPage + 10;
			
			// System.out.println("prev : " + prev);
			// System.out.println("next : " + next);
				
		}
	}
}
