//create the inyterfcae
// 
interface book{
    title : string;
    readonly author : string;
    year?:number;
}

//creat a object with book 

let onePiece:book={
    title:"one piece",
    author:"Eiciher",
    year:1989
}

let books:book[]=[
    {title:"atomatic habits", author:"mahesh",year:1980},

]

export{onePiece , books}