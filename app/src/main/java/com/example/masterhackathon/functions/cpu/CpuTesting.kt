package com.example.masterhackathon.functions.cpu

class CpuTesting {
    fun solveNQueens(n: Int): Int {
        var solutions = 0
        val all = (1 shl n) - 1

        fun backtrack(columns: Int, diag1: Int, diag2: Int) {
            if (columns == all) {
                solutions++
                return
            }

            var available = (columns or diag1 or diag2).inv() and all

            while (available != 0) {
                val position = available and -available
                available -= position

                backtrack(
                    columns or position,
                    (diag1 or position) shl 1,
                    (diag2 or position) shr 1
                )
            }
        }

        backtrack(0, 0, 0)
        return solutions
    }
}