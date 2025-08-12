function validateForm()
{
var check=false;
         $.ajax({
        url: "/user-validate?userName="+$("#userName").val()+"&password="+$("#password").val(),
        type: "post",
         async:false,
        success: function (data) {
          if(data.Status == "Correct")
          {
           $("#fontId").empty();
            check = true;
          }else
          {
              $("#fontId").empty();
             $("#fontId").append("Please enter correct username & password.");
             check = false;
          }
        },
        error: function (e) {
            alert("error ");
               check = false;
        }
    });
    return check;
}