<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<script type="text/javascript">
$(function(){
var arr=document.getElementByClassName("totalPrice");
var total=0;
for(var i=0;i<arr.length;i++){
	total+=parseInt(arr[i].value);
	
}
$("#totalBill").val(total);
});

function UpdateQuantity(element){
	var cartid=element.previoussibling.value;
	var quantity=element.value;
	
	if(quantity<1){
		element.value=1;
		quantity=1;
	}
	
	$.post("CartServlet".{"cartid":cartid,"quantity":quantity,"process":"updateCartQuantity"},function(data,message){
		element.nextsibling.value=data;
		var arr=document.getElementByClassName("totalPrice");
		var total=0;
		
		for(var i=0;i<arr.length){
			total+=parseInt(arr[i].value);
			
		}
		$("#totalPrice").val(total);
	});
}

</script>
</head>
<body>
<jsp:include page="Header.jsp"></jsp:include>
<form action="OrderServlet" method="post">
<input type="hidden" name ="process" value="placeorder">
<table class="table table success">
<tr>
<td>CartId</td>
<td>FoodName</td>
<td>Quantity subTotal</td>
<td>Action</td>
</tr>

<c:forEach var="cart" items="${clist }">
<tr>
<td><input type="text" readonly="readonly" value="${cart.cartid }" name="cartid" id="cartid"></td>
<td><input type="text" readonly="readonly" value="${cart.fname }" name="foodName" ></td>

<td>
<input type="hidden" value="${cart.cartid }">
<input type="number" value="${cart.fquantity }" name="quantity" id="quantity" onchange="updateQuantity(this)">
<input type="text" readonly="readonly" value="${cart.totalPrice }" id="subTotal" class="totalPrice" name="totalPrice">


</td>

<td><a class="btn btn-danger" href="CartServlet?process=deleteCartItem&cartid=${cart.cartid}" >Delete</a>
</td>
</tr>
</c:forEach>

<tr>
<td colspan="4" style="text-align: right;">Total bill: <input id="totalBill" value="" type="text" readonly="readonly" name="totalBill"></td>
</tr>

<tr>
<td colspan="2" style="text-align: right;"><a class="btn btn-outline-danger" href="CartServlet?process=clearCart">Clear</a></td>
<td colspan="2" style="text-align: left;"><input class="btn btn-outline-warning " type="submit" value="Order"></td>
</tr>

</table>
</form>
<jsp:include page="Footer.jsp"></jsp:include>
</body>
</html>