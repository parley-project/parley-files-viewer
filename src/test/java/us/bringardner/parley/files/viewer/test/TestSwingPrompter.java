package us.bringardner.parley.files.viewer.test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import us.bringardner.parley.files.credentials.Credentials;

/** That the viewer sets who asks for a secret, so a favorite saved with @prompt: can be opened. */
public class TestSwingPrompter {

	private Credentials.Prompter saved;

	@BeforeEach
	public void setUp() {
		saved = Credentials.getPrompter();
		Credentials.setPrompter(null);
	}

	@AfterEach
	public void tearDown() {
		Credentials.setPrompter(saved);
	}

	@Test
	public void installSetsAPrompterOnlyWhenThereIsNone() throws Exception {
		Class<?> c = Class.forName("us.bringardner.parley.files.viewer.SwingPrompter");
		java.lang.reflect.Method install = c.getDeclaredMethod("install");
		install.setAccessible(true);
		install.invoke(null);
		Credentials.Prompter first = Credentials.getPrompter();
		assertNotNull(first);
		install.invoke(null);
		assertSame(first, Credentials.getPrompter(), "one already set is left");
	}
}
