// 6번 : async / await

//async 함수는 내부에서 return 한 값을
//자동으로 Promise.reolve(value)로 변환함

async function getName() {//<<<<<<< async가 붙은 함수는 반환을 promis객체로 한다
  return "짱구"; //자동으로 Promise로 감싸짐
}

// function getName(){
//   return Promise.resolve("W짱구"); <<<<<<<<<그래서 리턴이 promiss인거
// }

async function printName(){
  const name = await getName();//<<<<<<<<<< await을 쓰면 promis가 ?resolve (실행이 끝날때까지 )상태가 될때까지 기다린다?? 그래서 문자열 자체가 나오게 되는것이다?????
  console.log(name);          //<<<<<<<<<<<<<promis가 마이크로 태스크 큐에 이어서 실행할 코드로 등록이 되고 현재 콜스택이 비면 마이크로태스크 실행된다???? 흠???
}///<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<awiat은 동기로 많이들 보고 있지만 비동기라고 하심<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<이상 3줄 내 개소리임 다시 공부하셈

printName();
//1) printName() -> async 함수니까 Promise 반환
//2) const name = await getName();
// -getName() 실행
// -Promise.resolve("짱구")반환
// -await는 Promise가 이행될 때까지 이행
//3) Promise가 바로 resolve되므로 마이크로태스크 큐에
//이어서 실행할 코드로 등록이 됨
//4) 현재 콜스택이 비면 마이크로태스크 실행
// console.log(name);

// function printName(){
//   return getName().then(name => {console.log(name); });
// }


async function test() {
  console.log("1");
  await getName();
  console.log("2"); // 마이크로태스크
}

console.log("0");
test();
console.log("3");