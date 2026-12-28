package com.example.calculator.ui

import com.example.calculator.Constants
import com.example.calculator.R

object Operations {
    fun tryResolve(
        operation: String,
        isFromResolve: Boolean,
        onShowResolve: (result: Double) -> Unit,
        onShowMessage: (message: Int) -> Unit
    ) {
        val operator = getOperator(operation)
        val values = divideOperation(operator, operation)
        if (values.size > 1) {
            try {
                val numberOne = values[0]?.toDouble() ?: 0.0
                val numberTwo = values[1]?.toDouble() ?: 0.0
                onShowResolve(
                    getResult(numberOne, operator, numberTwo)
                )
            } catch (e: Exception) {
                if (isFromResolve) onShowMessage(R.string.msg_num_incorrect)
            }
        } else if (isFromResolve && operator != Constants.OPERATOR_NULL) {
            onShowMessage(R.string.msg_exp_incorrect)
        }
    }

    private fun getResult(
        numberOne: Double,
        operator: String,
        numberTwo: Double
    ): Double {
        return when(operator) {
            Constants.OPERATOR_MULTI -> numberOne * numberTwo
            Constants.OPERATOR_DIV -> numberOne / numberTwo
            Constants.OPERATOR_SUM -> numberOne + numberTwo
            else -> numberOne - numberTwo
        }
    }

    fun divideOperation(operator: String, operation: String): Array<String?> {
        if (operator == Constants.OPERATOR_NULL) {
            return emptyArray()
        }

        return if (operator == Constants.OPERATOR_SUB) {
            val index = operation.lastIndexOf(Constants.OPERATOR_SUB)

            if (index < operation.length - 1) {
                arrayOf(operation.substring(0, index), operation.substring(index+1))
            } else {
                arrayOf(operation.substring(0, index))
            }
        } else {
            operation.split(operator).dropLastWhile { it.isEmpty() }.toTypedArray()
        }
    }

    fun getOperator(operation: String): String {
        val operator = when {
            operation.contains(Constants.OPERATOR_MULTI) -> Constants.OPERATOR_MULTI
            operation.contains(Constants.OPERATOR_DIV) -> Constants.OPERATOR_DIV
            operation.contains(Constants.OPERATOR_SUM) -> Constants.OPERATOR_SUM
            else -> Constants.OPERATOR_NULL
        }

        if(operator == Constants.OPERATOR_NULL && operation.lastIndexOf(Constants.OPERATOR_SUB) > 0) {
            return Constants.OPERATOR_SUB
        }

        return operator
    }

    fun canReplaceOperator(operation: String): Boolean {
        if (operation.length < 2) return false

        val lastElement = operation[operation.length - 1].toString()
        val penultimateElement = operation[operation.length - 2].toString()

        val isLastReplaceable = isMultiDivSum(lastElement)

        val isPenultimateOperator = penultimateElement == Constants.OPERATOR_MULTI ||
                penultimateElement == Constants.OPERATOR_DIV ||
                penultimateElement == Constants.OPERATOR_SUM ||
                penultimateElement == Constants.OPERATOR_SUB

        return isLastReplaceable && isPenultimateOperator
    }

    fun isMultiDivSum(element: String): Boolean {
        return element == Constants.OPERATOR_MULTI ||
                element== Constants.OPERATOR_DIV ||
                element == Constants.OPERATOR_SUM
    }
}