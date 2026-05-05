// the dynamic greeting 
let calcyear = (name : string,age:number) => {
    let year100 = (2026-age)+100
    return `${name} will turn 100 on year ${year100}`
};
export{calcyear};