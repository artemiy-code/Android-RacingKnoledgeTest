package ru.artem_torpedo.myapp1

data class Word(
    val original: String,
    val translate: String,
    var learned: Boolean = false,
)

data class Question(
    val variants: List<Word>,
    val correctAnswer: Word,
)

class LearnWordsTrainer {

    private val dictionary = listOf(
        Word("Pit Stop", "Пит-стоп"),
        Word("Pole Position", "Поул-позиция"),
        Word("Safety Car", "Машина безопасности"),
        Word("DRS", "Система снижения сопротивления"),
        Word("Overtake", "Обгон"),
        Word("Downforce", "Прижимная сила"),
        Word("Chicane", "Шикана"),
        Word("Qualifying", "Квалификация"),
        Word("Grand Prix", "Гран-при"),
        Word("Circuit", "Трасса"),
        Word("Lap", "Круг"),
        Word("Constructor", "Конструкторский зачет"),
        Word("Team Principal", "Руководитель команды"),
        Word("Steward", "Стюард"),
        Word("Pit Lane", "Пит-лейн"),
        Word("Tyre Compound", "Состав резины"),
        Word("Soft Tyres", "Мягкая резина"),
        Word("Hard Tyres", "Жесткая резина"),
        Word("Medium Tyres", "Средняя резина"),
        Word("Wet Tyres", "Дождевая резина"),
        Word("Intermediate Tyres", "Промежуточная резина"),
        Word("Engine Failure", "Отказ двигателя"),
        Word("Gearbox", "Коробка передач"),
        Word("Slipstream", "Воздушный мешок"),
        Word("Grid", "Стартовая решётка"),
        Word("Fuel Load", "Запас топлива"),
        Word("Warm-up Lap", "Прогревочный круг"),
        Word("Fastest Lap", "Быстрейший круг"),
        Word("Double Stint", "Двойной отрезок"),
        Word("Undercut", "Андеркат"),
        Word("Overcut", "Оверкат"),
        Word("Track Limits", "Пределы трассы"),
        Word("Marbles", "Крошка резины вне траектории"),
        Word("Blue Flag", "Синий флаг"),
        Word("Yellow Flag", "Жёлтый флаг"),
        Word("Red Flag", "Красный флаг"),
        Word("Chequered Flag", "Клетчатый флаг"),
        Word("Pit Wall", "Пит-стенка (зона инженеров)"),
        Word("Formation Lap", "Формационный круг"),
        Word("Sprint Race", "Спринт-гонка"),
        Word("Drag Reduction", "Снижение сопротивления"),
        Word("Slip Angle", "Угол сноса"),
        Word("Dirty Air", "Грязный воздух"),
        Word("Clean Air", "Чистый воздух"),
        Word("Oversteer", "Избыточная поворачиваемость"),
        Word("Understeer", "Недостаточная поворачиваемость")
    )


    private var currentQuestion: Question? = null

    fun getNextQuestion(): Question? {

        val notLearnedList = dictionary.filter { !it.learned }
        if (notLearnedList.isEmpty()) return null

        val questionWords =
            if (notLearnedList.size < NUMBER_OF_ANSWERS) {
                val learnedList = dictionary.filter { it.learned }.shuffled()
                notLearnedList.shuffled()
                    .take(NUMBER_OF_ANSWERS) + learnedList
                    .take(NUMBER_OF_ANSWERS - notLearnedList.size)
            } else {
                notLearnedList.shuffled().take(NUMBER_OF_ANSWERS)
            }.shuffled()

        val correctAnswer: Word = questionWords.random()

        currentQuestion = Question(
            variants = questionWords,
            correctAnswer = correctAnswer,
        )
        return currentQuestion
    }

    fun checkAnswer(userAnswerIndex: Int?): Boolean {

        return currentQuestion?.let {

            val correctAnswerId = it.variants.indexOf(it.correctAnswer)
            if (correctAnswerId == userAnswerIndex) {
                it.correctAnswer.learned = true
                true
            } else {
                false
            }
        } ?: false
    }
}

const val NUMBER_OF_ANSWERS: Int = 4