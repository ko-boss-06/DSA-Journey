/**
 * @param {number[]} numbers
 * @param {number} target
 * @return {number[]}
 */
var twoSum = function(num, target) {
    
    let left = 0;
    let right = num.length - 1;

    while(left < right){

        let sum = num[left] + num[right];

        if(sum === target){
            return [left + 1, right + 1];
        }

        else if(sum < target){
            left++;
        }
        else{
            right--;
        }
    }
    return [-1, -1];
};