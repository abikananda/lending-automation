package abika.parsing;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MonthlyIncomeParsingTest {
    @Test
    void keepsLegacyPlainNumericIncome() {
        assertEquals(60000.0, TextParsingUtils.parseMonthlyIncome("60000"), 0.001);
    }

    @Test
    void parsesCurrencyAndCommaFormattedIncome() {
        assertEquals(60000.0, TextParsingUtils.parseMonthlyIncome("₹60,000"), 0.001);
        assertEquals(70000.0, TextParsingUtils.parseMonthlyIncome("₹70,000 - ₹80,000"), 0.001);
    }

    @Test
    void selectsLowerBoundFromKRange() {
        assertEquals(70000.0, TextParsingUtils.parseMonthlyIncome("70K - 80K"), 0.001);
        assertEquals(70000.0, TextParsingUtils.parseMonthlyIncome("70 K-80 K"), 0.001);
    }

    @Test
    void supportsLakhRanges() {
        assertEquals(70000.0, TextParsingUtils.parseMonthlyIncome("0.7L - 0.8L"), 0.001);
        assertEquals(120000.0, TextParsingUtils.parseMonthlyIncome("1.2 lakh - 1.5 lakh"), 0.001);
    }

    @Test
    void returnsZeroForMissingOrUnparseableIncome() {
        assertEquals(0.0, TextParsingUtils.parseMonthlyIncome(null), 0.001);
        assertEquals(0.0, TextParsingUtils.parseMonthlyIncome("Not disclosed"), 0.001);
    }
}
