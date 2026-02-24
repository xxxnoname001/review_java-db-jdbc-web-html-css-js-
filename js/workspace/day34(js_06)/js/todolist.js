//재할당이 필요하면 let, 재할당 없이 참조만 하면 const
document.getElementById("add-button").addEventListener("click", function(){
  const taskText = prompt("추가할 할일을 입력하세요 : ");

  if(taskText.trim() === ""){
    alert("할일을 추가하세요.");
    return;
  }

  const taskList = document.getElementById('task-list');
  const li = document.createElement("li");
  const span = document.createElement("span");
  const checkbox = document.createElement("input");
  checkbox.type="checkbox";

  span.appendChild(checkbox); // <span>안에 <input>요소 추가
  span.appendChild(document.createTextNode(taskText)); //<span> 안에 텍스트 추가

  //체크박스 클릭시 색상 변경
  checkbox.addEventListener("change", function(){
    if(checkbox.checked){
      li.style.backgroundColor = "lightpink";
    }else{
      li.style.backgroundColor = "white";
    }
  });

  //삭제 버튼 추가
  const deleteBtn = document.createElement("button");
  deleteBtn.textContent = "삭제";
  deleteBtn.addEventListener("click", function(){
    //삭제 하기 전에 확인 대화상자를 표시
    const result = confirm("할 일을 삭제하시겠습니까?");
    if(result){
      li.remove();
    }
  });

  li.appendChild(span);
  li.appendChild(deleteBtn);
  taskList.appendChild(li);
});