package com.company.leetcode

import java.util.LinkedList
import java.util.Queue
import java.util.Stack

object Leetcode1286 {

    @JvmStatic
    fun main(args: Array<String>)
    {
        val s = CombinationIterator("abc",2)
        println(s.next())
        println(s.hasNext())
        println(s.next())
        println(s.hasNext())
        println(s.next())
        println(s.hasNext())

    }

}

class CombinationIterator(characters: String, combinationLength: Int) {

    var myQueue: Queue<String> = LinkedList<String>()

   init {
       val myMutableList = mutableListOf<String>()
       for(i in 0..characters.length-1)
       {
           for(j in i..characters.length-1)
               myMutableList.add(characters.substring(i,j+1))
       }

       myQueue.addAll(myMutableList.filter {
         it.length ==combinationLength
       })
   }




    fun next(): String {
        return if(myQueue.poll() == null)
            ""
        else
            myQueue.poll()
    }

    fun hasNext(): Boolean {
        return  myQueue.poll() != null
    }

}