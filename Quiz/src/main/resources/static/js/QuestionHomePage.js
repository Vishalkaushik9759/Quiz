function questionForm()
{
  $('#questionDiv').show();
   $('.modal-backdrop').remove();
    $.ajax({
         url: "/question/questionForm",
         type: "Get",
         success: function (data) {
          $('#questDiv').html(data);
         },
         error: function (e) {
            alert("error");
         }
     });
}
function ResetForm(formId){
        var element = document.getElementById(formId);
         element.reset()
         document.getElementById('showMessage').innerHTML= "";
      }

function submitFormQuestion()
{
 $.ajax({
          url: "/question/addQuestion",
          type: "POST",
          data: $("#questionForm").serialize(),
          success: function (data) {
           if(data == 'Duplicate Data!')
           {
           document.getElementById('showMessage').innerHTML= data;
           }else
           {
                 ResetForm('questionForm');
                 document.getElementById('showMessage').innerHTML= data;
           }
          },
          error: function (e) {
             alert("error");
          }
      });
}
function modalView(modalView)
{
    $('#questionDiv').hide();
  beforeViewQuestion();
}
function deleteQuestion(id)
{
    $.ajax({
              url: "/question/deleteQuestion?id="+id,
              type: "POST",
              success: function (data) {
                beforeViewQuestion();
              },
              error: function (e) {
                 alert("error");
              }
          });
}