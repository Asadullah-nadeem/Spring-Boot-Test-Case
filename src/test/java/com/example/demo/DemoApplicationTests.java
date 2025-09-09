package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@AutoConfigureMockMvc
@SpringBootTest
class DemoApplicationTests {

	@Autowired
	private MockMvc mockMvc;

//Success

	@Test
	public void testCase1_validInput_originalTest() throws Exception {
		mockMvc.perform(get("/api/algorithm/process")
						.param("numbers", "2,3,4")
						.param("searchKey", "3"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.sum").value(9))
				.andExpect(jsonPath("$.sorted[0]").value(2))
				.andExpect(jsonPath("$.sorted[1]").value(3))
				.andExpect(jsonPath("$.sorted[2]").value(4))
				.andExpect(jsonPath("$.searchIndex").value(1))
				.andExpect(jsonPath("$.factorialOf4").value(24));
	}

	@Test
	public void testCase2_validInput_emptyNumbersList() throws Exception {
		mockMvc.perform(get("/api/algorithm/process")
						.param("numbers", "")
						.param("searchKey", "5"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.sum").value(0))
				.andExpect(jsonPath("$.sorted").isEmpty())
				.andExpect(jsonPath("$.searchIndex").value(-1))
				.andExpect(jsonPath("$.factorialOf4").value(24));
	}

	@Test
	public void testCase3_validInput_singleNumber() throws Exception {
		mockMvc.perform(get("/api/algorithm/process")
						.param("numbers", "7")
						.param("searchKey", "7"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.sum").value(7))
				.andExpect(jsonPath("$.sorted[0]").value(7))
				.andExpect(jsonPath("$.searchIndex").value(0))
				.andExpect(jsonPath("$.factorialOf4").value(24));
	}

	@Test
	public void testCase4_validInput_negativeNumbers() throws Exception {
		mockMvc.perform(get("/api/algorithm/process")
						.param("numbers", "-5,10,-2")
						.param("searchKey", "10"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.sum").value(3))
				.andExpect(jsonPath("$.sorted[0]").value(-5))
				.andExpect(jsonPath("$.sorted[1]").value(-2))
				.andExpect(jsonPath("$.sorted[2]").value(10))
				.andExpect(jsonPath("$.searchIndex").value(2))
				.andExpect(jsonPath("$.factorialOf4").value(24));
	}

	@Test
	public void testCase5_validInput_searchKeyIsFirst() throws Exception {
		mockMvc.perform(get("/api/algorithm/process")
						.param("numbers", "5,10,15")
						.param("searchKey", "5"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.sum").value(30))
				.andExpect(jsonPath("$.sorted[0]").value(5))
				.andExpect(jsonPath("$.searchIndex").value(0))
				.andExpect(jsonPath("$.factorialOf4").value(24));
	}

	@Test
	public void testCase6_validInput_searchKeyIsLast() throws Exception {
		mockMvc.perform(get("/api/algorithm/process")
						.param("numbers", "5,10,15")
						.param("searchKey", "15"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.sum").value(30))
				.andExpect(jsonPath("$.sorted[2]").value(15))
				.andExpect(jsonPath("$.searchIndex").value(2))
				.andExpect(jsonPath("$.factorialOf4").value(24));
	}

//Error
	@Test
	public void testCase7_error_missingNumbersParam() throws Exception {
		mockMvc.perform(get("/api/algorithm/process")
						.param("searchKey", "3"))
				.andExpect(status().isBadRequest())
				.andExpect(content().string("Required parameter 'numbers' is not present."));
	}

	@Test
	public void testCase8_error_missingSearchKeyParam() throws Exception {
		mockMvc.perform(get("/api/algorithm/process")
						.param("numbers", "1,2,3"))
				.andExpect(status().isBadRequest())
				.andExpect(content().string("Required parameter 'searchKey' is not present."));
	}

	@Test
	public void testCase9_error_nonNumericNumbers() throws Exception {
		mockMvc.perform(get("/api/algorithm/process")
						.param("numbers", "1,abc,3")
						.param("searchKey", "3"))
				.andExpect(status().isBadRequest())
				.andExpect(content().string("Invalid 'numbers' parameter. Please provide a comma-separated list of integers."));
	}

	@Test
	public void testCase10_error_nonNumericSearchKey() throws Exception {
		mockMvc.perform(get("/api/algorithm/process")
						.param("numbers", "1,2,3")
						.param("searchKey", "xyz"))
				.andExpect(status().isBadRequest())
				.andExpect(content().string("Invalid 'searchKey' parameter. Please provide an integer."));
	}

	@Test
	public void testCase11_error_searchKeyNotFound() throws Exception {
		mockMvc.perform(get("/api/algorithm/process")
						.param("numbers", "1,2,3")
						.param("searchKey", "99"))
				.andExpect(status().isOk()) // Assuming the API returns a searchIndex of -1 for not found
				.andExpect(jsonPath("$.searchIndex").value(-1));
	}

	@Test
	public void testCase12_error_emptyNumbersString() throws Exception {
		mockMvc.perform(get("/api/algorithm/process")
						.param("numbers", "")
						.param("searchKey", "5"))
				.andExpect(status().isOk()) // This is a success case, as the API handles an empty list gracefully
				.andExpect(jsonPath("$.sum").value(0))
				.andExpect(jsonPath("$.sorted").isEmpty());
	}

	@Test
	public void testCase13_error_emptySearchKeyValue() throws Exception {
		mockMvc.perform(get("/api/algorithm/process")
						.param("numbers", "1,2,3")
						.param("searchKey", ""))
				.andExpect(status().isBadRequest())
				.andExpect(content().string("Invalid 'searchKey' parameter. Please provide an integer."));
	}

	@Test
	public void testCase14_error_numbersEmptyString() throws Exception {
		mockMvc.perform(get("/api/algorithm/process")
						.param("numbers", "")
						.param("searchKey", "5"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.sum").value(0))
				.andExpect(jsonPath("$.sorted").isEmpty());
	}

	@Test
	public void testCase15_error_singleNonNumericNumber() throws Exception {
		mockMvc.perform(get("/api/algorithm/process")
						.param("numbers", "invalid")
						.param("searchKey", "5"))
				.andExpect(status().isBadRequest())
				.andExpect(content().string("Invalid 'numbers' parameter. Please provide a comma-separated list of integers."));
	}

	@Test
	public void testCase16_error_negativeSearchKey_notInList() throws Exception {
		mockMvc.perform(get("/api/algorithm/process")
						.param("numbers", "1,2,3")
						.param("searchKey", "-5"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.searchIndex").value(-1));
	}

	@Test
	public void testCase17_error_searchKeyIsFloat() throws Exception {
		mockMvc.perform(get("/api/algorithm/process")
						.param("numbers", "1,2,3")
						.param("searchKey", "2.5"))
				.andExpect(status().isBadRequest())
				.andExpect(content().string("Invalid 'searchKey' parameter. Please provide an integer."));
	}

	@Test
	public void testCase18_error_numbersContainsFloats() throws Exception {
		mockMvc.perform(get("/api/algorithm/process")
						.param("numbers", "1,2.5,3")
						.param("searchKey", "1"))
				.andExpect(status().isBadRequest())
				.andExpect(content().string("Invalid 'numbers' parameter. Please provide a comma-separated list of integers."));
	}

	@Test
	public void testCase19_error_numbersWithTrailingComma() throws Exception {
		mockMvc.perform(get("/api/algorithm/process")
						.param("numbers", "1,2,3,")
						.param("searchKey", "2"))
				.andExpect(status().isBadRequest())
				.andExpect(content().string("Invalid 'numbers' parameter. Please provide a comma-separated list of integers."));
	}

	@Test
	public void testCase20_error_numbersWithLeadingComma() throws Exception {
		mockMvc.perform(get("/api/algorithm/process")
						.param("numbers", ",1,2,3")
						.param("searchKey", "2"))
				.andExpect(status().isBadRequest())
				.andExpect(content().string("Invalid 'numbers' parameter. Please provide a comma-separated list of integers."));
	}
}