// let nums:Array<number>=[1,2,3,4,5]
// let squared:Array<number>=[]

// for(let i=1;i<=nums.length;i++){
//     if(i%2==0){
//         squared.push(i*i);
//     }

// }
// console.log(squared)

let evenNumber = (nums:number[]):number[]=>{
    let result = nums.filter(num=>num%2==0).map((num)=>num*num);

    return result
}

export{evenNumber}