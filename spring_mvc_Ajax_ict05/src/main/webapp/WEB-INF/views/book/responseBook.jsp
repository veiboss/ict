<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %> <!-- lib 추가 -->
    <c:set var = "path" value="${pageContext.request.contextPath}"/> <!-- path는 플젝명 -->
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<script src="${path}/resources/js/request.js"></script>
<script type="text/javascript">
//3.
	function load() {
		alert("load!!");
		
		//4.
		sendRequest(loadBooks_callback, "bookInfo.do", "post" ,""); //컨트롤러 - bookInfo.do 결과페이지로 이동
	}
	
	//6. 콜백함수 - 결과처리
function loadBooks_callback() {
	let result = document.getElementById("book_result");
	if(httpRequest.readyState == 4){ //4 : completed => 전체 데이터 취득 완료
		if(httpRequest.status == 200){ //200 : 정상종료
//6-1 응답 결과가 html이면 
			let data = httpRequest.responseText;
			
			
		 	// 책 한권별로 쪼개기("|") 10권의 정보 books에 담기
			let books = data.split('|');
		 	let bookList = "";
			
			//배열 생성
			let array = new Array();
			
			//배열의 길이만큼 콤마를 기준으로 자른 후 
			for(let i = 0; i<books.length;i++){
				 array = books[i].split(',');
				 
				// bookList에 제목, 저자, 가격을 누적해서  result에 출력
				
				bookList += "도서명 : " +array[0] + "<br>"
									 + "저자 : " +array[1] + "<br>"
				 				     +"가격 : " +array[2] + "<br>"
			}
			// bookList에 제목, 저자, 가격을 누적해서  result에 출력
			
			result.innerHTML = bookList;
			
		}
		else{
			result.innerHTML = "status 상태 : " + httpRequest.status;
		}
	}
	else{
		result.innerHTML = "readyState 상태 : " + httpRequest.readyState;
	}
}	
</script>
</head>
<body>
 	
 	<!-- 2.  -->
 	<h3>베스트 셀러</h3>
 	<input type="button" value="확인" onclick="load()">
	<hr>
	
	<div id="book_result">
		<!-- 결과 출력 위치 -->
		
	</div>	 
</body>
</html>