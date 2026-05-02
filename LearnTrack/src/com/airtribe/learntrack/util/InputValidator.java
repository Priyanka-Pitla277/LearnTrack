package com.airtribe.learntrack.util;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;

public class InputValidator {
	

	public static void invalidInput() {
		try {
			throw new InvalidInputException(AppConstants.INVALID_SELECTION_TRY_AGAIN);
		} catch (InvalidInputException e) {
			System.out.println(e.getMessage());
		}
	}
	
	public static void emptyData() {
		try {
			throw new EntityNotFoundException(AppConstants.NO_DATA_FOUND);
		} catch (EntityNotFoundException e) {
			System.out.println(e.getMessage());
		}
	}

}
