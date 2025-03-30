package com.company.leetcode

object leetcode189 {


    @JvmStatic
    fun main(args: Array<String>)
    {
        rotate(intArrayOf(-1,-100,3,99),2)
    }

    fun rotate(nums: IntArray, k: Int): Unit {

        val bufferList = mutableListOf<Int>()
        for (i in nums.indices)
            bufferList.add(0)

        for(i in nums.indices)
        {
            bufferList[(i+k)%nums.size] = nums[i]
        }

        for (i in bufferList.indices)
            nums[i] = bufferList[i]
    }

}