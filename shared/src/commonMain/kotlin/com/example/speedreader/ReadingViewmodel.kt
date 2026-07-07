package com.example.speedreader

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.touchlab.kermit.Logger
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.isActive
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

class ReadingViewmodel: ViewModel() {

    private var _currentWordIndex = 0


    private var displayWord = ""

    private val _displayText = MutableStateFlow("")
    val displayText = _displayText.asStateFlow()

    private val _userEnteredText = MutableStateFlow("")
    val userEnteredText = _userEnteredText.asStateFlow()

    private val _wordsPerMin = MutableStateFlow(200f)
    val wordsPerMin = _wordsPerMin.asStateFlow()

    private val _play = MutableStateFlow(false)
    val playState = _play.asStateFlow()

    fun changeUserEnteredText(newText: String){
        _userEnteredText.value = newText
    }

    fun changeWordsPerMin(wpm: Float){
        _wordsPerMin.value = wpm
    }

    fun pauseWordStream(){
        _play.value = false
    }

    fun playWordStream(){
        _play.value = true
    }

    fun resetWordIndex(atStart: Boolean){
        _currentWordIndex = 0
        val words = _userEnteredText.value.trim().split(" ")
        if(_userEnteredText.value != "" && atStart) _displayText.value = words[0]
    }


    init {
        viewModelScope.launch {
            while(isActive){
                val words = _userEnteredText.value.trim().split(" ")
                if(_userEnteredText.value == "") _displayText.value = " "
                if(_play.value && _currentWordIndex < words.size){
                    displayWord = words[_currentWordIndex]
                    if(displayWord.contains('.')) {
                        _displayText.value = displayWord
                        delay((((60 * 1000) / _wordsPerMin.value) * 4).toInt().milliseconds)
                    } else if(displayWord.contains(',')){
                        _displayText.value = displayWord
                        delay((((60 * 1000)/_wordsPerMin.value) * 2).toInt().milliseconds)
                    } else {
                        _displayText.value = displayWord
                        delay(((60 * 1000)/_wordsPerMin.value).toInt().milliseconds)
                    }
                    _currentWordIndex++
                } else {
                    delay(1000.milliseconds)
                }

                if(_currentWordIndex == _userEnteredText.value.trim().split(" ").size){
                    _play.value = false
                    resetWordIndex(false)
                }
            }
        }
    }
}