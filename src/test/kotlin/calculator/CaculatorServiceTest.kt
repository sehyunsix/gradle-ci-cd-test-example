package calculator

import caculator.CalculatorService
import org.assertj.core.api.AssertionsForInterfaceTypes.assertThat
import org.junit.jupiter.api.BeforeEach
import kotlin.test.Test

class CaculatorServiceTest {

    private  lateinit var  caculatorService : CalculatorService

    @BeforeEach
    fun setUp() {

        caculatorService = CalculatorService()
    }

    @Test
    fun test_add_sucess() {

        assertThat(caculatorService.add(2,0)).isEqualTo(2)
    }

    @Test
    fun test_minus_sucess() {

        assertThat(caculatorService.sub(2,0)).isEqualTo(2)
    }

    @Test
    fun test_multiply_sucess() {

        assertThat(caculatorService.multiply(2,0)).isEqualTo(0)
    }

}