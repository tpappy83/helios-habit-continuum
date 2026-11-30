package com.example

import com.example.ui.viewmodel.escapeCsvField
import org.junit.Assert.*
import org.junit.Test

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
  @Test
  fun addition_isCorrect() {
    assertEquals(4, 2 + 2)
  }

  @Test
  fun testCsvFieldEscaping() {
    assertEquals("normal text", escapeCsvField("normal text"))
    assertEquals("\"text, with comma\"", escapeCsvField("text, with comma"))
    assertEquals("\"text with \"\"quotes\"\"\"", escapeCsvField("text with \"quotes\""))
    assertEquals("\"text with\nnewline\"", escapeCsvField("text with\nnewline"))
  }

  @Test
  fun testCsvFormulaInjectionIsNeutralized() {
    assertEquals("'=SUM(A1:A2)", escapeCsvField("=SUM(A1:A2)"))
    assertEquals("'+SUM(A1:A2)", escapeCsvField("+SUM(A1:A2)"))
    assertEquals("'-SUM(A1:A2)", escapeCsvField("-SUM(A1:A2)"))
    assertEquals("'@SUM(A1:A2)", escapeCsvField("@SUM(A1:A2)"))
    assertEquals("'  =SUM(A1:A2)", escapeCsvField("  =SUM(A1:A2)"))
    assertEquals("'\\tSUM(A1:A2)", escapeCsvField("\tSUM(A1:A2)"))
  }
}
