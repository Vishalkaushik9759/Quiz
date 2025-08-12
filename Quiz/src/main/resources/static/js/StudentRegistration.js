function studentForm()
{
  $('#formDiv').show();
   $('.modal-backdrop').remove();
    $.ajax({
         url: "/student/registrationForm",
         type: "Get",
         success: function (data) {
          $('#studentDiv').html(data);
         },
         error: function (e) {
            alert("error");
         }
     });
}
function modalView(modalView)
{
    $('#formDiv').hide();
  studentRegistration();
}
function ResetForm(formId){
        var element = document.getElementById(formId);
         element.reset()
         document.getElementById('showMessage').innerHTML= "";
      }

function submitForm()
{
 $.ajax({
          url: "/student/addStudent",
          type: "POST",
          data: $("#studentForm").serialize(),
          success: function (data) {
           if(data == 'Duplicate Data!')
           {
           document.getElementById('showMessage').innerHTML= data;
           }else
           {
                 ResetForm('studentForm');
                 document.getElementById('showMessage').innerHTML= data;
           }
          },
          error: function (e) {
             alert("error");
          }
      });
}
function deleteStudent(id)
{
    $.ajax({
              url: "/student/deleteStudent?id="+id,
              type: "POST",
              success: function (data) {
                studentRegistration();
              },
              error: function (e) {
                 alert("error");
              }
          });
}
function editStudent(id)
{
  $('#formDivEdit').show();
   $('.modal-backdrop').remove();
    $.ajax({
         url: "/student/registrationFormEdit?id="+id,
         type: "Get",
         success: function (data) {
          $('#studentDivEdit').html(data);
         },
         error: function (e) {
            alert("error");
         }
     });
}
function ResetEditForm(formId){
        var element = document.getElementById(formId);
         element.reset()
         document.getElementById('showMessage').innerHTML= "";
}
function submitEditForm()
{
 $.ajax({
          url: "/student/UpdateStudent",
          type: "POST",
          data: $("#studentFormEdit").serialize(),
          success: function (data) {
            ResetForm('studentFormEdit');
            document.getElementById('showMessage').innerHTML= data;
            setTimeout(modalView('formDivEdit'), 5000);
            studentForm();

          },
          error: function (e) {
             alert("error");
          }
      });
}