function loadItems() {
    $.get("/items", function (data) {
        $("#tableBody").empty();

        data.forEach(item => {
            $("#tableBody").append(`
                <tr>
                    <td>${item.id}</td>
                    <td>${item.student_name}</td>
                    <td>${item.assignment_title}</td>
                    <td>
                        <a href="${item.file_url}" target="_blank">open</a>
                    </td>
                    <td>${item.grade ?? ""}</td>
                    <td>
                        <button onclick="editItem(${item.id})">Edit</button>
                        <button onclick="deleteItem(${item.id})">Delete</button>
                    </td>
                </tr>
            `);
        });
    });
}

function editItem(id) {
    $.get(`/items/${id}`, function (item) {
        $("#id").val(item.id);
        $("#studentName").val(item.student_name);
        $("#assignmentTitle").val(item.assignment_title);
        $("#fileUrl").val(item.file_url);
        $("#grade").val(item.grade ?? "");
    });
}

function deleteItem(id) {
    $.ajax({
        url: `/items/${id}`,
        type: "DELETE",
        success: function () {
            loadItems();
        }
    });
}

$("#createBtn").click(function () {
    $.ajax({
        url: "/items",
        type: "POST",
        contentType: "application/json",
        data: JSON.stringify({
            studentName: $("#studentName").val(),
            assignmentTitle: $("#assignmentTitle").val(),
            fileUrl: $("#fileUrl").val(),
            grade: $("#grade").val() === "" ? null : Number($("#grade").val())
        }),
        success: function () {
            loadItems();
        }
    });
});

$("#updateBtn").click(function () {
    const id = $("#id").val();

    $.ajax({
        url: `/items/${id}`,
        type: "PUT",
        contentType: "application/json",
        data: JSON.stringify({
            studentName: $("#studentName").val(),
            assignmentTitle: $("#assignmentTitle").val(),
            fileUrl: $("#fileUrl").val(),
            grade: $("#grade").val() === "" ? null : Number($("#grade").val())
        }),
        success: function () {
            loadItems();
        }
    });
});

$("#refreshBtn").click(loadItems);

// Initial load
loadItems();
