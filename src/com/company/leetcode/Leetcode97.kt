package com.company.leetcode

object Leetcode97 {


    @JvmStatic
    fun main( args: Array<String>)
    {
        print(isInterleave("aabcc","dbbca","aadbbcbcac"))
    }

    fun isInterleave(s1: String, s2: String, s3: String): Boolean {
        if(s3.isEmpty())
            return  true
        else
            return false

    }

}