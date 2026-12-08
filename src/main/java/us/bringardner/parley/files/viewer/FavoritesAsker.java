package us.bringardner.parley.files.viewer;

import java.awt.Component;
import java.util.function.Supplier;

import javax.swing.JOptionPane;

import us.bringardner.parley.files.browse.SavedConnections.Asker;
import us.bringardner.parley.files.browse.SavedConnections.SecretChoice;

/**
 * Asks in dialogs what to do when a favorite is added whose connection holds a secret, or whose
 * name is taken. Used on the event thread.
 */
final class FavoritesAsker implements Asker {

	private final Supplier<Component> parent;

	FavoritesAsker(Supplier<Component> parent) {
		this.parent = parent;
	}

	@Override
	public boolean canAsk() {
		return true;
	}

	@Override
	public SecretChoice askSecret(String setting) {
		String keychain = "Keep in the keychain";
		String prompt = "Ask each time";
		int answer = JOptionPane.showOptionDialog(parent.get(),
				"The connection has a " + setting + " that is not saved as it is.\nKeep it in the keychain, or ask for it each time the favorite is opened?",
				"Favorites", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null,
				new Object[] {keychain, prompt, "Cancel"}, keychain);
		if( answer == 0 ) {
			return SecretChoice.REF;
		}
		if( answer == 1 ) {
			return SecretChoice.PROMPT;
		}
		return null;
	}

	@Override
	public boolean confirm(String question) {
		return JOptionPane.showConfirmDialog(parent.get(), question, "Favorites",
				JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION;
	}
}
