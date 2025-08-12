function studentRegistration()
{
    $.ajax({
         url: "/student/registration",
         type: "Get",
         success: function (data) {
         $('#HomeDiv').hide();
       //  document.getElementById("HomeDiv").style.display="none";
          $('#masterDiv').html(data);
         },
         error: function (e) {
            alert("error");
         }
     });
}
function beforeViewQuestion()
{
    $.ajax({
         url: "/question/beforeQuestion",
         type: "Get",
         success: function (data) {
         $('#HomeDiv').hide();
       //  document.getElementById("HomeDiv").style.display="none";
          $('#masterDiv').html(data);
         },
         error: function (e) {
            alert("error");
         }
     });
}
function beforeViewResultView()
{
    $.ajax({
         url: "/result/resultView",
         type: "Get",
         success: function (data) {
         $('#HomeDiv').hide();
       //  document.getElementById("HomeDiv").style.display="none";
          $('#masterDiv').html(data);
         },
         error: function (e) {
            alert("error");
         }
     });
}

function home()
{
   window.location = '/home';
}
