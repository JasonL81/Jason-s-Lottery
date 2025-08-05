package com.example.lottery3
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import kotlin.random.Random

class LotteryViewModel : ViewModel() {

    //Winning Numbers
    var winButton1 by (mutableIntStateOf(0))
    var winButton2 by (mutableIntStateOf(0))
    var winButton3 by (mutableIntStateOf(0))
    var winButton4 by (mutableIntStateOf(0))

    //Your Numbers
    var yourButton1 by (mutableIntStateOf(0))
    var yourButton2 by (mutableIntStateOf(0))
    var yourButton3 by (mutableIntStateOf(0))
    var yourButton4 by (mutableIntStateOf(0))
    var yourButton5 by (mutableIntStateOf(0))
    var yourButton6 by (mutableIntStateOf(0))
    var yourButton7 by (mutableIntStateOf(0))
    var yourButton8 by (mutableIntStateOf(0))
    var yourButton9 by (mutableIntStateOf(0))
    var yourButton10 by (mutableIntStateOf(0))
    var yourButton11 by (mutableIntStateOf(0))
    var yourButton12 by (mutableIntStateOf(0))
    var yourButton13 by (mutableIntStateOf(0))
    var yourButton14 by (mutableIntStateOf(0))
    var yourButton15 by (mutableIntStateOf(0))

    //Win button changing colors
    var winButton1Color by (mutableStateOf(false))
    var winButton2Color by (mutableStateOf(false))
    var winButton3Color by (mutableStateOf(false))
    var winButton4Color by (mutableStateOf(false))

    //Your Button Wins for changing colors
    var yourButton1Wins by (mutableIntStateOf(1))
    var yourButton2Wins by (mutableIntStateOf(1))
    var yourButton3Wins by (mutableIntStateOf(1))
    var yourButton4Wins by (mutableIntStateOf(1))
    var yourButton5Wins by (mutableIntStateOf(1))
    var yourButton6Wins by (mutableIntStateOf(1))
    var yourButton7Wins by (mutableIntStateOf(1))
    var yourButton8Wins by (mutableIntStateOf(1))
    var yourButton9Wins by (mutableIntStateOf(1))
    var yourButton10Wins by (mutableIntStateOf(1))
    var yourButton11Wins by (mutableIntStateOf(1))
    var yourButton12Wins by (mutableIntStateOf(1))
    var yourButton13Wins by (mutableIntStateOf(1))
    var yourButton14Wins by (mutableIntStateOf(1))
    var yourButton15Wins by (mutableIntStateOf(1))

    //Prize Variables
    var yourButton1Prize by (mutableStateOf(" "))
    var yourButton2Prize by (mutableStateOf(" "))
    var yourButton3Prize by (mutableStateOf(" "))
    var yourButton4Prize by (mutableStateOf(" "))
    var yourButton5Prize by (mutableStateOf(" "))
    var yourButton6Prize by (mutableStateOf(" "))
    var yourButton7Prize by (mutableStateOf(" "))
    var yourButton8Prize by (mutableStateOf(" "))
    var yourButton9Prize by (mutableStateOf(" "))
    var yourButton10Prize by (mutableStateOf(" "))
    var yourButton11Prize by (mutableStateOf(" "))
    var yourButton12Prize by (mutableStateOf(" "))
    var yourButton13Prize by (mutableStateOf(" "))
    var yourButton14Prize by (mutableStateOf(" "))
    var yourButton15Prize by (mutableStateOf(" "))

    //Experimental
    var experimental by (mutableStateOf(" "))

    //Duplicate Wins
    var duplicateWins by (mutableStateOf(" "))

    //Textfield buttons
    var results by (mutableStateOf(" "))
    var win by (mutableStateOf(" "))
    var numbersThatWon by (mutableStateOf(" "))
    var prizesThatWon by (mutableStateOf(" "))
    var moneyWon by (mutableStateOf(" "))

    //Flashing Colors for Duplicate Wins
    var state by (mutableStateOf(false))

    fun clearGame() {
        winButton1 = 0
        winButton2 = 0
        winButton3 = 0
        winButton4 = 0

        //Your Numbers
        yourButton1 = 0
        yourButton2 = 0
        yourButton3 = 0
        yourButton4 = 0
        yourButton5 = 0
        yourButton6 = 0
        yourButton7 = 0
        yourButton8 = 0
        yourButton9 = 0
        yourButton10 = 0
        yourButton11 = 0
        yourButton12 = 0
        yourButton13 = 0
        yourButton14 = 0
        yourButton15 = 0

        //WIn Button Colors
        winButton1Color = false
        winButton2Color = false
        winButton3Color = false
        winButton4Color = false

        //Your Numbers Colors
        yourButton1Wins = 1
        yourButton2Wins = 1
        yourButton3Wins = 1
        yourButton4Wins = 1
        yourButton5Wins = 1
        yourButton6Wins = 1
        yourButton7Wins = 1
        yourButton8Wins = 1
        yourButton9Wins = 1
        yourButton10Wins = 1
        yourButton11Wins = 1
        yourButton12Wins = 1
        yourButton13Wins = 1
        yourButton14Wins = 1
        yourButton15Wins = 1

        //Prizes
        yourButton1Prize = " "
        yourButton2Prize = " "
        yourButton3Prize = " "
        yourButton4Prize = " "
        yourButton5Prize = " "
        yourButton6Prize = " "
        yourButton7Prize = " "
        yourButton8Prize = " "
        yourButton9Prize = " "
        yourButton10Prize = " "
        yourButton11Prize = " "
        yourButton12Prize = " "
        yourButton13Prize = " "
        yourButton14Prize = " "
        yourButton15Prize = " "

        //Textfield buttons
        results = " "
        win = " "
        numbersThatWon = " "
        prizesThatWon = " "
        moneyWon = " "
        duplicateWins = " "

        //Experimmental
        experimental = " "
    }

    private var winNumbers = arrayOf<Int>()
    private var yourNumbers = arrayOf<Int>()
    private var prizes = mutableListOf<Int>()
    private var yourNumbersWon = intArrayOf()
    private var yourNumbersWonDuplicates: MutableMap<Int, Int> = HashMap()

    private var winButtonOne = 0
    private var winButtonTwo = 0
    private var winButtonThree = 0
    private var winButtonFour = 0

    private var buttonOne = 0
    private var buttonTwo = 0
    private var buttonThree = 0
    private var buttonFour = 0
    private var buttonFive = 0
    private var buttonSix = 0
    private var buttonSeven = 0
    private var buttonEight = 0
    private var buttonNine = 0
    private var buttonTen = 0
    private var buttonEleven = 0
    private var buttonTweleve = 0
    private var buttonThirteen = 0
    private var buttonFourteen = 0
    private var buttonFifteen = 0

    //Wins for changing button colors
    private var win1 = false
    private var win2 = false
    private var win3 = false
    private var win4 = false
    private var win5 = false
    private var win6 = false
    private var win7 = false
    private var win8 = false
    private var win9 = false
    private var win10 = false
    private var win11 = false
    private var win12 = false
    private var win13 = false
    private var win14 = false
    private var win15 = false

    //Prizes
    private var youWon1 = 0
    private var youWon2 = 0
    private var youWon3 = 0
    private var youWon4 = 0
    private var youWon5 = 0
    private var youWon6 = 0
    private var youWon7 = 0
    private var youWon8 = 0
    private var youWon9 = 0
    private var youWon10 = 0
    private var youWon11 = 0
    private var youWon12 = 0
    private var youWon13 = 0
    private var youWon14 = 0
    private var youWon15 = 0

    //Duplicate Wins
    private var duplicatesFunction = false

    private var duplicate1 = false
    private var duplicate2 = false
    private var duplicate3 = false
    private var duplicate4 = false
    private var duplicate5 = false
    private var duplicate6 = false
    private var duplicate7 = false
    private var duplicate8 = false
    private var duplicate9 = false
    private var duplicate10 = false
    private var duplicate11 = false
    private var duplicate12 = false
    private var duplicate13 = false
    private var duplicate14 = false
    private var duplicate15 = false

    //Winning Number Button
    fun winButtonFunction(buttonNumber: Int): Int {
        var button = 0
        when (buttonNumber) {
            1 -> button = winButton1
            2 -> button = winButton2
            3 -> button = winButton3
            4 -> button = winButton4
        }
        if (button == 0) {
            button = Random.nextInt(1, 21)
            var checkDuplicate = winNumbers.contains(button)
            if (!checkDuplicate) {
                when (buttonNumber) {
                    1 -> winButton1 = button
                    2 -> winButton2 = button
                    3 -> winButton3 = button
                    4 -> winButton4 = button
                }
                winNumbers += button
            }
            while (checkDuplicate) {
                button = Random.nextInt(1, 21)
                when (buttonNumber) {
                    1 -> winButton1 = button
                    2 -> winButton2 = button
                    3 -> winButton3 = button
                    4 -> winButton4 = button
                }
                checkDuplicate = winNumbers.contains(button)
                if (!checkDuplicate) {
                    winNumbers += button
                }
            }
        }
        return button
    }

    //Your Number Button
    fun yourButton(buttonNumber: Int): Int {
        var button = 0
        when (buttonNumber) {
            1 -> button = buttonOne
            2 -> button = buttonTwo
            3 -> button = buttonThree
            4 -> button = buttonFour
            5 -> button = buttonFive
            6 -> button = buttonSix
            7 -> button = buttonSeven
            8 -> button = buttonEight
            9 -> button = buttonNine
            10 -> button = buttonTen
            11 -> button = buttonEleven
            12 -> button = buttonTweleve
            13 -> button = buttonThirteen
            14 -> button = buttonFourteen
            15 -> button = buttonFifteen
        }
        if ((button == 0) && (winNumbers.size == 4)) {
            button = Random.nextInt(1, 21)
            when (buttonNumber) {
                1 -> buttonOne = button
                2 -> buttonTwo = button
                3 -> buttonThree = button
                4 -> buttonFour = button
                5 -> buttonFive = button
                6 -> buttonSix = button
                7 -> buttonSeven = button
                8 -> buttonEight = button
                9 -> buttonNine = button
                10 -> buttonTen = button
                11 -> buttonEleven = button
                12 -> buttonTweleve = button
                13 -> buttonThirteen = button
                14 -> buttonFourteen = button
                15 -> buttonFifteen = button
            }
            yourNumbers += button
            val buttonCheck = winNumbers.contains(button)
            when (buttonNumber) {
                1 -> win1 = buttonCheck
                2 -> win2 = buttonCheck
                3 -> win3 = buttonCheck
                4 -> win4 = buttonCheck
                5 -> win5 = buttonCheck
                6 -> win6 = buttonCheck
                7 -> win7 = buttonCheck
                8 -> win8 = buttonCheck
                9 -> win9 = buttonCheck
                10 -> win10 = buttonCheck
                11 -> win11 = buttonCheck
                12 -> win12 = buttonCheck
                13 -> win13 = buttonCheck
                14 -> win14 = buttonCheck
                15 -> win15 = buttonCheck
            }
            if (buttonCheck) {
                val youWon = Random.nextInt(1, 100)
                when (buttonNumber) {
                    1 -> youWon1 = youWon
                    2 -> youWon2 = youWon
                    3 -> youWon3 = youWon
                    4 -> youWon4 = youWon
                    5 -> youWon5 = youWon
                    6 -> youWon6 = youWon
                    7 -> youWon7 = youWon
                    8 -> youWon8 = youWon
                    9 -> youWon9 = youWon
                    10 -> youWon10 = youWon
                    11 -> youWon11 = youWon
                    12 -> youWon12 = youWon
                    13 -> youWon13 = youWon
                    14 -> youWon14 = youWon
                    15 -> youWon15 = youWon
                }
                prizes += youWon
                yourNumbersWon += button
            }
        }
        return button
    }

    private fun buttonPrize(buttonNumber: Int, youWon: Int, duplicate: Boolean, button: Int): Int {
        var duplicateValue = 0
        var prize = youWon
        if ((yourNumbers.size == 15) && (winNumbers.size == 4) && !duplicate && duplicatesFunction) {
            when (buttonNumber) {
                1 -> duplicate1 = true
                2 -> duplicate2 = true
                3 -> duplicate3 = true
                4 -> duplicate4 = true
                5 -> duplicate5 = true
                6 -> duplicate6 = true
                7 -> duplicate7 = true
                8 -> duplicate8 = true
                9 -> duplicate9 = true
                10 -> duplicate10 = true
                11 -> duplicate11 = true
                12 -> duplicate12 = true
                13 -> duplicate13 = true
                14 -> duplicate14 = true
                15 -> duplicate15 = true
            }
            if (yourNumbersWonDuplicates.isEmpty()) {
                duplicateValue = prize
            } else if (yourNumbersWonDuplicates.size >= 1) {
                for ((key, value) in yourNumbersWonDuplicates) {
                    if (button == key) {
                        duplicateValue = value * prize
                        prizes.remove(prize)
                        prize = duplicateValue
                        prizes += prize
                        when (buttonNumber) {
                            1 -> youWon1 = prize
                            2 -> youWon2 = prize
                            3 -> youWon3 = prize
                            4 -> youWon4 = prize
                            5 -> youWon5 = prize
                            6 -> youWon6 = prize
                            7 -> youWon7 = prize
                            8 -> youWon8 = prize
                            9 -> youWon9 = prize
                            10 -> youWon10 = prize
                            11 -> youWon11 = prize
                            12 -> youWon12 = prize
                            13 -> youWon13 = prize
                            14 -> youWon14 = prize
                            15 -> youWon15 = prize
                        }
                    } else if (button != key) {
                        duplicateValue = prize
                    }
                }
            }
        }
        else if ((yourNumbers.size < 15) || (winNumbers.size < 4) || duplicate || !duplicatesFunction) {
            duplicateValue = prize
        }
        return duplicateValue
    }

    fun prizeSend(buttonNumber: Int): String {
        var prize = 0
        when (buttonNumber) {
            1 -> prize = buttonPrize(1, youWon1, duplicate1, buttonOne)
            2 -> prize = buttonPrize(2, youWon2, duplicate2, buttonTwo)
            3 -> prize = buttonPrize(3, youWon3, duplicate3, buttonThree)
            4 -> prize = buttonPrize(4, youWon4, duplicate4, buttonFour)
            5 -> prize = buttonPrize(5, youWon5, duplicate5, buttonFive)
            6 -> prize = buttonPrize(6, youWon6, duplicate6, buttonSix)
            7 -> prize = buttonPrize(7, youWon7, duplicate7, buttonSeven)
            8 -> prize = buttonPrize(8, youWon8, duplicate8, buttonEight)
            9 -> prize = buttonPrize(9, youWon9, duplicate9, buttonNine)
            10 -> prize = buttonPrize(10, youWon10, duplicate10, buttonTen)
            11 -> prize = buttonPrize(11, youWon11, duplicate11, buttonEleven)
            12 -> prize = buttonPrize(12, youWon12, duplicate12, buttonTweleve)
            13 -> prize = buttonPrize(13, youWon13, duplicate13, buttonThirteen)
            14 -> prize = buttonPrize(14, youWon14, duplicate14, buttonFourteen)
            15 -> prize = buttonPrize(15, youWon15, duplicate15, buttonFifteen)
        }
        var prizeSend = " "
        prizeSend = when (winNumbers.size) {
            0 -> " "
            1 -> " "
            2 -> " "
            3 -> " "
            else -> "$$prize"
        }
        return prizeSend
    }

    fun yourNumbersArray(): String {
        var jason = " "
        if ((yourNumbers.size == 15) && (winNumbers.size == 4)) {
            yourNumbers.sort()
            jason = yourNumbers.joinToString()
        }
        return jason
    }

    fun winNumbersArray(): String {
        var jason = " "
        if ((yourNumbers.size == 15) && (winNumbers.size == 4)) {
            winNumbers.sort()
            jason = winNumbers.joinToString()
        }
        return jason
    }

    fun wonFunction(): String {
        var jason = " "
        if  ((yourNumbers.size == 15) && (winNumbers.size == 4)) {
            yourNumbersWon.sort()
            jason = yourNumbersWon.joinToString()
        }
        return jason
    }

    fun prizesWon(): String {
        var jason = " "
        if ((yourNumbers.size == 15) && (winNumbers.size == 4)) {
            prizes.sort()
            for (i in prizes) {
                jason += "$$i.00  "
            }
        }
        return jason
    }

    fun money(): String {
        var jason = " "
        var sum = 0
        if ((yourNumbers.size == 15) && (winNumbers.size == 4)) {
            for (i in prizes) {
                sum += i
            }
            jason += "You won $$sum.00"
        }
        return jason
    }

    //Functions for changing button colors

    fun winner(buttonNumber: Int, yourButton: Int): Int {
        var win = false
        when (buttonNumber) {
            1 -> win = win1
            2 -> win = win2
            3 -> win = win3
            4 -> win = win4
            5 -> win = win5
            6 -> win = win6
            7 -> win = win7
            8 -> win = win8
            9 -> win = win9
            10 -> win = win10
            11 -> win = win11
            12 -> win = win12
            13 -> win = win13
            14 -> win = win14
            15 -> win = win15
        }
        var potentialWin = 0
        if (win && (winNumbers.size == 4)){
            potentialWin = 2
        }
        else if (!win && (winNumbers.size == 4)){
            potentialWin = 3
        }
        else if (!win && (winNumbers.size < 4)) {
            potentialWin = 1
        }
        else if (winNumbers.size < 4) {
            potentialWin = 4
        }
        if (duplicatesFunction) {
            for ((key) in yourNumbersWonDuplicates) {
                if (yourButton == key) {
                    potentialWin = 5
                }
            }
        }
        return potentialWin
    }

    fun winningNumbersDuplicates(): String {
        val frequencyMap: MutableMap<Int, Int> = HashMap()
        val duplicatesOnly: MutableMap<Int, Int> = HashMap()
        var display = " "
        if ((yourNumbers.size == 15) && (winNumbers.size == 4)) {
            duplicatesFunction = true
            for (s in yourNumbersWon) {
                var count = frequencyMap[s]
                if (count == null) count = 0
                frequencyMap[s] = count + 1
            }
            for ((key, value) in frequencyMap) {
                if (value > 1) {
                    duplicatesOnly[key] = value
                }
            }
            for ((key, value) in duplicatesOnly) {
                display += "$key x$value  "
            }
            yourNumbersWonDuplicates = duplicatesOnly
        }
        return display
    }

    //Reset variables to 0 and arrays to empty
    fun reset() {
        winNumbers = arrayOf<Int>()
        yourNumbers = arrayOf<Int>()
        prizes = mutableListOf<Int>()
        yourNumbersWon = intArrayOf()
        yourNumbersWonDuplicates = HashMap()

        winButtonOne = 0
        winButtonTwo = 0
        winButtonThree = 0
        winButtonFour = 0

        buttonOne = 0
        buttonTwo = 0
        buttonThree = 0
        buttonFour = 0
        buttonFive = 0
        buttonSix = 0
        buttonSeven = 0
        buttonEight = 0
        buttonNine = 0
        buttonTen = 0
        buttonEleven = 0
        buttonTweleve = 0
        buttonThirteen = 0
        buttonFourteen = 0
        buttonFifteen = 0

        youWon1 = 0
        youWon2 = 0
        youWon3 = 0
        youWon4 = 0
        youWon5 = 0
        youWon6 = 0
        youWon7 = 0
        youWon8 = 0
        youWon9 = 0
        youWon10 = 0
        youWon11 = 0
        youWon12 = 0
        youWon13 = 0
        youWon14 = 0
        youWon15 = 0

        win1 = false
        win2 = false
        win3 = false
        win4 = false
        win5 = false
        win6 = false
        win7 = false
        win8 = false
        win9 = false
        win10 = false
        win11 = false
        win12 = false
        win13 = false
        win14 = false
        win15 = false

        duplicatesFunction = false

        duplicate1 = false
        duplicate2 = false
        duplicate3 = false
        duplicate4 = false
        duplicate5 = false
        duplicate6 = false
        duplicate7 = false
        duplicate8 = false
        duplicate9 = false
        duplicate10 = false
        duplicate11 = false
        duplicate12 = false
        duplicate13 = false
        duplicate14 = false
        duplicate15 = false
    }
}



