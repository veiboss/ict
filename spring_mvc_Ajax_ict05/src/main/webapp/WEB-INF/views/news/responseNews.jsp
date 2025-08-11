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
	function load(url) {
		alert("load!!");
		
		//4.
		sendRequest(loadnews_callback, url, "post" ,"");
	}
	
	//6. 콜백함수 - 결과처리
function loadnews_callback() {
	let result = document.getElementById("news_result");
	if(httpRequest.readyState == 4){ //4 : completed => 전체 데이터 취득 완료
		if(httpRequest.status == 200){ //200 : 정상종료
//6-1 응답 결과가 html이면 
			result.innerHTML = httpRequest.responseText;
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
 	<h3>오늘의 뉴우스</h3>
 	
 	<a onclick="load('${path}/news1.do')">T1, 홈그라운드서 젠지 '무패행진' 끝낼까 </a><br>
 	<a onclick="load('${path}/news2.do')">류현진도 '흔들' → 폰세X와이스 언제까지? '1위' 한화 방심은 금물 → 현실로 드러난 불안요소</a><br>
 	<a onclick="load('${path}/news3.do')">'성적 너머의 존재감' 두산 케이브…'허슬두' 계보 잇는다</a><br>
	
	<hr>
	
	<div id="news_result">
		<!-- 결과 출력 위치 -->
		
	</div>	 
</body>
</html>