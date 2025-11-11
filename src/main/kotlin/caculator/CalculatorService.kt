package caculator

class CalculatorService {

    fun add( a : Int, b : Int) : Int {
        return a + b
    }

    fun sub( a : Int, b : Int) : Int {
        return a - b
    }

    fun multiply (a : Int, b : Int) : Int {
        return a * b
    }

    fun division (a : Int, b : Int) : Int {
        if(b==0){
            throw IllegalArgumentException("Can't divide by zero")
        }
        return a / b
    }
}