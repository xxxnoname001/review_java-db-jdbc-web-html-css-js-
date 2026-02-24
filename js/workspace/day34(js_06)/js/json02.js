const stu = {
  name : "홍길동",
  fn : function () {},
  age : undefined,
  score : null
};
console.log(stu);
// { name: '홍길동', fn: [Function: fn], age: undefined, score: null }

console.log(JSON.stringify(stu));
// {"name":"홍길동","score":null}

const stu1 = '{"name":"짱구", "age":5, "scores":[50, 60, 70]}';
console.log(stu1, typeof stu1);
// {"name":"짱구", "age":5, "scores":[50, 60, 70]} string

const st1 = JSON.parse(stu1);
console.log(st1, typeof st1);
// { name: '짱구', age: 5, scores: [ 50, 60, 70 ] } object

//JSON은 fetch API로 서버와 데이터를 주고받을 때 가장 많이 사용함
const user = {name : "철수", age:5};
//객체 -> json 문자열로 변환

fetch("https://api.test.com", {
  method:"POST",
  headers:{"Content-Type": "application/json"},
  body : JSON.stringify(user)
});

//서버에서 데이터 받기
fetch("https://api.test.com")
.then(response => response.json()) //JSON.parse() 자동으로 해줌
.then(data => { console.log(data.name)});