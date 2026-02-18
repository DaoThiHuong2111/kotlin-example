package org.example.app.flow

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

fun runFlowExercises() = runBlocking {
    println("=".repeat(60))
    println("FLOW OPERATORS EXERCISES - KOTLIN INTERVIEW PREP")
    println("=".repeat(60))

    println("\n--- PHẦN 1: FLOW BUILDERS ---")
    print("1.1 flowOf: "); FlowBuildersAnswers.answer1_1().toList().also(::println)
    print("1.2 asFlow: "); FlowBuildersAnswers.answer1_2().toList().also(::println)
    print("1.3 flow builder: "); FlowBuildersAnswers.answer1_3().toList().also(::println)
    print("1.4 channelFlow: "); FlowBuildersAnswers.answer1_4().toList().also(::println)
    print("1.5 emptyFlow: "); FlowBuildersAnswers.answer1_5().toList().also(::println)

    println("\n--- PHẦN 2: TRANSFORMATION OPERATORS ---")
    print("2.1 map: "); TransformationAnswers.answer2_1().toList().also(::println)
    print("2.2 mapNotNull: "); TransformationAnswers.answer2_2().toList().also(::println)
    print("2.3 transform: "); TransformationAnswers.answer2_3().toList().also(::println)
    print("2.4 filter: "); TransformationAnswers.answer2_4().toList().also(::println)
    print("2.5 filterIsInstance: "); TransformationAnswers.answer2_5().toList().also(::println)
    print("2.6 takeWhile: "); TransformationAnswers.answer2_6().toList().also(::println)
    print("2.7 dropWhile: "); TransformationAnswers.answer2_7().toList().also(::println)
    print("2.8 scan: "); TransformationAnswers.answer2_8().toList().also(::println)
    print("2.9 runningReduce: "); TransformationAnswers.answer2_9().toList().also(::println)

    println("\n--- PHẦN 3: COMBINING OPERATORS ---")
    print("3.1 zip: "); CombiningAnswers.answer3_1().toList().also(::println)
    print("3.2 combine: "); CombiningAnswers.answer3_2().toList().also(::println)
    print("3.3 merge: "); CombiningAnswers.answer3_3().toList().also(::println)
    print("3.4 flattenConcat: "); CombiningAnswers.answer3_4().toList().also(::println)
    print("3.5 flattenMerge: "); CombiningAnswers.answer3_5().toList().also(::println)

    println("\n--- PHẦN 4: FLATTENING OPERATORS ---")
    print("4.1 flatMapConcat: "); FlatteningAnswers.answer4_1().toList().also(::println)
    print("4.2 flatMapMerge: "); FlatteningAnswers.answer4_2().toList().also(::println)
    print("4.3 flatMapLatest: "); FlatteningAnswers.answer4_3().toList().also(::println)

    println("\n--- PHẦN 5: TERMINAL OPERATORS ---")
    print("5.1 toList & toSet: "); TerminalAnswers.answer5_1().also(::println)
    print("5.2 first & firstOrNull: "); TerminalAnswers.answer5_2().also(::println)
    print("5.3 reduce: "); TerminalAnswers.answer5_3().also(::println)
    print("5.4 fold: "); TerminalAnswers.answer5_4().also(::println)
    print("5.5 count: "); TerminalAnswers.answer5_5().also(::println)

    println("\n--- PHẦN 7: ERROR HANDLING ---")
    print("7.1 catch: "); ErrorHandlingAnswers.answer7_1().toList().also(::println)
    print("7.2 retry: "); ErrorHandlingAnswers.answer7_2().toList().also(::println)
    print("7.3 retryWhen: "); ErrorHandlingAnswers.answer7_3().toList().also(::println)
    print("7.4 catch+completion: "); ErrorHandlingAnswers.answer7_4().toList().also(::println)

    println("\n--- PHẦN 8: LIFECYCLE OPERATORS ---")
    print("8.1 onStart: "); LifecycleAnswers.answer8_1().toList().also(::println)
    print("8.3 onCompletion: "); LifecycleAnswers.answer8_3().toList().also(::println)
    print("8.4 onEmpty: "); LifecycleAnswers.answer8_4().toList().also(::println)

    println("\n--- PHẦN 9: STATE & SHARING ---")
    print("9.1 stateFlow: "); StateAndSharingAnswers.answer9_1().also(::println)
    print("9.2 sharedFlow: "); StateAndSharingAnswers.answer9_2().also(::println)

    println("\n--- PHẦN 10: DEBOUNCE & THROTTLE ---")
    print("10.1 debounce: "); DebounceAnswers.answer10_1().toList().also(::println)
    print("10.2 sample: "); DebounceAnswers.answer10_2().toList().also(::println)
    print("10.3 distinctUntilChanged: "); DebounceAnswers.answer10_3().toList().also(::println)
    print("10.4 distinctUntilChangedBy: "); DebounceAnswers.answer10_4().toList().also(::println)

    println("\n--- BONUS ---")
    print("Bonus 2 pagination: "); BonusAnswers.answerBonus2().toList().also(::println)
    print("Bonus 3 combine sources: "); BonusAnswers.answerBonus3().toList().also(::println)

    println("\n" + "=".repeat(60))
    println("HOÀN THÀNH!")
    println("=".repeat(60))
}
