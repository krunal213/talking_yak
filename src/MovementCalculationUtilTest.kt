import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class MovementCalculationUtilTest {

    var movementCalculationUtil : MovementCalculationUtil? = null

    @org.junit.jupiter.api.BeforeEach
    fun setUp() {
        movementCalculationUtil = MovementCalculationUtil()
    }

    @org.junit.jupiter.api.AfterEach
    fun tearDown() {
        movementCalculationUtil = null
    }


    /*
     * Example: 1
     *
     * Test Input:
     * 5 5
     * 1 2 N
     * LMLMLMLMM
     *
     * Expected Output:
     * 1 3 N
     */
    @Test
    fun test_when_test_input_is_example_1_then_expected_output(){
        var result = movementCalculationUtil?.getMeRobotLocation(
            Floor(5, 5),
            CoOrdinates(1, 2, 'N'),
            "LMLMLMLMM"
        )
        assertEquals(1,result?.x)
        assertEquals(3,result?.y)
        assertEquals('N',result?.news)
    }

    /*
     * Example: 2
     *
     * Test Input:
     * 5 5
     * 3 3 E
     * MMRMMRMRRM
     *
     * Expected Output:
     * 5 1 E
     */
    @Test
    fun test_when_test_input_is_example_2_then_expected_output(){
        var result = movementCalculationUtil?.getMeRobotLocation(
            Floor(5, 5),
            CoOrdinates(3, 3, 'E'),
            "MMRMMRMRRM"
        )
        assertEquals(5,result?.x)
        assertEquals(1,result?.y)
        assertEquals('E',result?.news)
    }

    @Test
    fun test_when_direction_is_west_input_coOrdinates_are_zeros_then_result_should_be_excecption(){
        try {
            movementCalculationUtil?.getMeRobotLocation(
                Floor(5, 5),
                CoOrdinates(0, 0, 'E'),
                "M"
            )
        }catch (ex : Exception){
            assertEquals(
                "Movement is not possible range is of (5 x 5)",
                ex.message
            )
        }
    }

    @Test
    fun test_when_instruction_is_invalid(){
        try {
            movementCalculationUtil?.getMeRobotLocation(
                Floor(5, 5),
                CoOrdinates(0, 0, 'E'),
                "Maddsdsadhghg"
            )
        }catch (ex : Exception){
            assertEquals(
                "Enter valid instructions eg.'L' 'M' 'R'",
                ex.message
            )
        }
    }

    @Test
    fun test_when_coOrdinates_are_invalid(){
        try {
            movementCalculationUtil?.getMeRobotLocation(
                Floor(5, 5),
                CoOrdinates(-1, -1, 'E'),
                "Maddsdsadhghg"
            )
        }catch (ex : Exception){
            assertEquals(
                "Enter valid instructions eg.'L' 'M' 'R'",
                ex.message
            )
        }
    }

    @Test
    fun test_when_floors_are_invalid(){
        try {
            movementCalculationUtil?.getMeRobotLocation(
                Floor(0, 0),
                CoOrdinates(0, 0, 'E'),
                "M"
            )
        }catch (ex : Exception){
            assertEquals(
                "Enter valid floors eg.'1 x 1'",
                ex.message
            )
        }
    }
}