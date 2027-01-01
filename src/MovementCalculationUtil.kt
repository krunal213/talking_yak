class MovementCalculationUtil {

    fun getMeRobotLocation(floor: Floor, currentCoOrdinates: CoOrdinates, instructions: String): CoOrdinates {
        if (!isFloorValid(floor)) {
            throw IllegalArgumentException("Enter valid floors eg.'1 x 1'")
        }
        if (!areInstructionsValid(instructions)) {
            throw IllegalArgumentException("Enter valid instructions eg.'L' 'M' 'R'")
        }
        if (!areCoOrdinatesValid(
                floorX = floor.x,
                floorY = floor.y,
                currentCoOrdinateX = currentCoOrdinates.x,
                currentCoOrdinateY = currentCoOrdinates.y
            )
        ) {
            throw IllegalArgumentException("Enter valid co ordinates eg.x=(0-${floor.x}) y=(0-${floor.y})")
        }
        var news = currentCoOrdinates.news
        var xCoOrdinates: Int = currentCoOrdinates.x
        var yCoOrdinates: Int = currentCoOrdinates.y
        for (instruction in instructions) {
            if (isInstructionTellAboutDirection(instruction)) {
                news = getMeLatestNews(news, instruction)
            } else {
                val newCoOrdinates =
                    updateCoOrdinatesAccordingToLatestNews(xCoOrdinates, yCoOrdinates, news, floor)
                xCoOrdinates = newCoOrdinates.first
                yCoOrdinates = newCoOrdinates.second
            }
        }
        return CoOrdinates(xCoOrdinates, yCoOrdinates, news)
    }

    private fun isFloorValid(floor: Floor): Boolean {
        return floor.x > 0 && floor.y > 0
    }

    private fun areCoOrdinatesValid(
        currentCoOrdinateX: Int,
        currentCoOrdinateY: Int,
        floorX: Int,
        floorY: Int
    ): Boolean {
        return currentCoOrdinateX in 0..floorX && currentCoOrdinateY in 0..floorY
    }

    private fun updateCoOrdinatesAccordingToLatestNews(
        currentCoOrdinateX: Int,
        currentCoOrdinateY: Int,
        currentNews: Char,
        floor: Floor
    ): Pair<Int, Int> {
        var x = currentCoOrdinateX
        var y = currentCoOrdinateY
        if (currentNews == 'N') {
            y = y.plus(1)
        } else if (currentNews == 'S') {
            y = y.minus(1)
        }

        if (currentNews == 'E') {
            x = x.plus(1)
        } else if (currentNews == 'W') {
            x = x.minus(1)
        }

        if (areCoOrdinatesValid(currentCoOrdinateX = x, currentCoOrdinateY = y, floorX = floor.x, floorY = floor.y)) {
            return Pair(x, y)
        } else throw IllegalArgumentException("Movement is not possible range is of (${floor.x} x ${floor.y})")
    }

    private fun areInstructionsValid(instructions: String): Boolean {
        return instructions.all {
            it == 'L' || it == 'M' || it == 'R'
        }
    }

    private fun isInstructionTellAboutDirection(instruction: Char): Boolean {
        return instruction == 'L' || instruction == 'R'
    }

    private fun getMeLatestNews(currentNews: Char, instruction: Char): Char {
        return if (currentNews == 'N' && instruction == 'L') {
            'W'
        } else if (currentNews == 'W' && instruction == 'L') {
            'S'
        } else if (currentNews == 'S' && instruction == 'L') {
            'E'
        } else if (currentNews == 'E' && instruction == 'L') {
            'N'
        } else if (currentNews == 'N' && instruction == 'R') {
            'E'
        } else if (currentNews == 'E' && instruction == 'R') {
            'S'
        } else if (currentNews == 'S' && instruction == 'R') {
            'W'
        } else if (currentNews == 'W' && instruction == 'R') {
            'N'
        } else {
            throw IllegalArgumentException("Share only 'N' 'E' 'W' 'S'")
        }
    }

}