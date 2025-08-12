function submitQuizQuestion()
{
 $.ajax({
          url: "/quiz/addQuiz",
          type: "POST",
          data: $("#questionQuizForm").serialize(),
          success: function (data) {
          $('#QuestionDiv').hide();
           $('#ThankuDiv').html(data);
          },
          error: function (e) {
             alert("error");
          }
      });
}
function ResultView(id)
{
  $('#resultViewDiv').show();
   $('.modal-backdrop').remove();
    $.ajax({
         url: "/result/viewResult?id="+id,
         type: "Get",
         success: function (data) {
          $('#resultDiv').html(data);
         },
         error: function (e) {
            alert("error");
         }
     });
}

function modalView(modalView)
{
    $('#resultViewDiv').hide();
  beforeViewResultView();
}