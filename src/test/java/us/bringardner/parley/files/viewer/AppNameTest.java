package us.bringardner.parley.files.viewer;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AppNameTest {

	private String saved;

	@BeforeEach
	void save() {
		saved = System.getProperty(AppName.PROPERTY_APP_NAME);
		System.clearProperty(AppName.PROPERTY_APP_NAME);
	}

	@AfterEach
	void restore() {
		if( saved == null ) {
			System.clearProperty(AppName.PROPERTY_APP_NAME);
		} else {
			System.setProperty(AppName.PROPERTY_APP_NAME, saved);
		}
	}

	@Test
	void defaultName() {
		assertEquals("Parley Files", AppName.DEFAULT_APP_NAME);
		assertEquals(AppName.DEFAULT_APP_NAME, AppName.get());
	}

	@Test
	void settingChangesTheName() {
		System.setProperty(AppName.PROPERTY_APP_NAME, "  My Files ");
		assertEquals("My Files", AppName.get());
	}

	@Test
	void blankSettingKeepsTheDefault() {
		System.setProperty(AppName.PROPERTY_APP_NAME, "   ");
		assertEquals(AppName.DEFAULT_APP_NAME, AppName.get());
	}

	@Test
	void settingIsReadEachTime() {
		System.setProperty(AppName.PROPERTY_APP_NAME, "One");
		assertEquals("One", AppName.get());
		System.setProperty(AppName.PROPERTY_APP_NAME, "Two");
		assertEquals("Two", AppName.get());
	}
}
