import {calcyear} from "./activites/activity1.js";
import { generateFizzBuzz } from "./activites/activity2.js";
import { onePiece ,books } from "./activites/activity3.js";
import { evenNumber } from "./activites/activity4.js";
import { getRoleDesc, UserRole } from "./activites/activity8.js";
import { sumAll } from "./activites/activity9.js";
import { sanitizeInput  } from "./activites/activity10.js";
//activity1 
//  console.log(calcyear("mahesh",22));
// //activity2
// console.log(generateFizzBuzz(20));
// //activty3
// console.log(onePiece)
// console.log(books);
 
// //activity4 filter and maps
// console.log(evenNumber([1,2,3,4,5]));

//activity8
// console.log(UserRole.Admin)
// console.log(UserRole.Editor)
// console.log(UserRole.Subscriber)

//activity9
//console.log(sumAll(1,2,3,4,5))

// Test with malicious inputs
const maliciousInput = "   <script>alert('Hacked!');</script> & buy some \"cheap\" stuff!   ";
const safeOutput = sanitizeInput(maliciousInput);
// Print strings
console.log("Original:", maliciousInput);
console.log("Sanitized:", safeOutput);