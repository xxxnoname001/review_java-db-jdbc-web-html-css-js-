/* <!-- 21번: 모달창02 js--> */
const navLogin = document.querySelector(".nav-login");
const modalBox = document.querySelector(".modal-box");
const xBox = document.querySelector(".x-box");

navLogin.addEventListener("click", function(){
  modalBox.style.display="flex";
})

xBox.addEventListener("click", function(){
  modalBox.style.display="none";
});

xBox.addEventListener("mouseover", function(){
  this.style.color="red";
});

xBox.addEventListener("mouseout", function(){
  this.style.color="black";
});