function generateFizzBuzz(num: number) {
    //result array
    const result: string[] = [];

    //check number diviable
    for (let i = 1; i <= num; i++) {
        if (i % 3 == 0) {
            result.push(`buzz`);
        }
        else if (i % 5 == 0) {
            result.push('fuzz');
        }
        else if (i % 3 === 0 && i % 5 === 0) {
            result.push(`FizzBuzzz`);
        }
        else {
            result.push(i.toString());
        }
    }
    return result;
}



export { generateFizzBuzz }