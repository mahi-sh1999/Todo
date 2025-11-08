<%@ include file="common/header.jspf" %>

<%@ include file="common/navigation.jspf" %>



	<div class="container">
		
		<h1>your Todo's</h1>
		<table class="table">
			<thead>
				<tr>
					<th>Description</th>
					<th>TargetDate</th>
					<th>isDone?</th>
					<th></th>
										<th></th>
					
				</tr>
			</thead>
			<tbody>

				<c:forEach items="${todo }" var="todos">

					<tr>
						<td>${todos.description }</td>
						<td>${todos.targetDate }</td>
						<td>${todos.done }</td>
						<td><a href="delete-todo?id=${todos.id}" class="btn btn-danger">Delete </a></td>
						<td><a href="update-todo?id=${todos.id}" class="btn btn-secondary">Update</a></td>
						
                         
					</tr>
				</c:forEach>
			</tbody>



		</table>	
		<a href="add-todo" class="btn btn-success">Add todo </a>


		<%@ include file="common/footer.jspf" %>

</body>
	</div>

</html>