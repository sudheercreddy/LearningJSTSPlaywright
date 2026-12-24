let input = 99.9999;
if (input > 100 || input < 0) {
    console.log("Invalid score");
} else {
    if (input >= 95) {
        console.log("Grade A - Excellent");
    } else if (input < 95 && input > 75) {
        console.log("Grade B - Very Good");
    } else if (input <= 75 && input > 65) {
        console.log("Grade C - Good");
    } else if (input <= 65 && input > 55) {
        console.log("Grade D - Average");
    } else if (input <= 55 && input > 35) {
        console.log("Grade E - Needs Improvement");
    } else if (input <= 35) {
        console.log("Grade F - Fail");
    } 
}