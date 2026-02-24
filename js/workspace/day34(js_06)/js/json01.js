// JSON.stringify()

const student = {
  name:"홍길동",
  age : 20,
  scores : [90, 85, 77],
  pass:true
};

console.log(student);

//기본 변환
const json1 = JSON.stringify(student);
console.log(json1);
//{"name":"홍길동","age":20,"scores":[90,85,77],"pass":true}

const json2 = JSON.stringify(student, null, 2);
//첫번째 인수 : 자바스크립트 객체
//두번째 인수 : null(필터없음)
//세번째 인수 : 2(들여쓰기 칸수)
console.log(json2);
// {
//   "name": "홍길동",
//   "age": 20,
//   "scores": [
//     90,
//     85,
//     77
//   ],
//   "pass": true
// }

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