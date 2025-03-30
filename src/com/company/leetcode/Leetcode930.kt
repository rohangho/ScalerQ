package com.company.leetcode

object Leetcode930 {


    @JvmStatic
    fun main(args: Array<String>) {
        print(numSubarraysWithSum(intArrayOf(0,0,0,0,0), 0))
    }


    fun numSubarraysWithSum(nums: IntArray, goal: Int): Int {

        return subArrayLessThanx(goal,nums) - subArrayLessThanx(goal-1,nums)
    }


    /**
     * No of subarray less than x
     */
    fun subArrayLessThanx(x:Int, array: IntArray):Int
    {
        if(x<0)
            return 0

        var res  =0
        var leftPointer = 0
        var currentSume = 0

        for(i in array.indices)
        {
            currentSume+=array[i]
            while(currentSume>x)
            {
                currentSume -= array[leftPointer]
                leftPointer++
            }
            res += i-leftPointer+1

        }

        return res

    }


}
