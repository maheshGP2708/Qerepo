let sumAll = (...nums:number[]):number=>{
   let result = nums.reduce((total, num)=>(total+num))
   return result;

    

}

export{sumAll}