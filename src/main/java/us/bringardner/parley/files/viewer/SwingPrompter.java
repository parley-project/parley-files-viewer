package us.bringardner.parley.files.viewer;

import java.awt.Component;
import java.awt.EventQueue;
import java.lang.reflect.InvocationTargetException;

import javax.swing.JOptionPane;
import javax.swing.JPasswordField;

import us.bringardner.parley.files.credentials.CredentialRequest;
import us.bringardner.parley.files.credentials.Credentials;

/**
 * Asks for a secret in a dialog, for a connection that holds {@code @prompt:} (a favorite saved
 * to ask for its password each time) or a keychain that needs unlocking. Installed once with
 * {@link #install()}; it can be asked from any thread.
 */
final class SwingPrompter implements Credentials.Prompter {

	/** Makes this the one that asks, unless another is already set. */
	static void install() {
		if( Credentials.getPrompter() == null ) {
			Credentials.setPrompter(new SwingPrompter());
		}
	}

	@Override
	public char[] ask(String label, CredentialRequest request) {
		char[][] answer = new char[1][];
		Runnable ask = ()->{
			JPasswordField field = new JPasswordField(24);
			Component parent = java.awt.KeyboardFocusManager.getCurrentKeyboardFocusManager().getActiveWindow();
			int ok = JOptionPane.showConfirmDialog(parent, new Object[] {label, field}, "Parley Files",
					JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);
			answer[0] = ok == JOptionPane.OK_OPTION ? field.getPassword() : null;
		};
		if( EventQueue.isDispatchThread() ) {
			ask.run();
		} else {
			try {
				EventQueue.invokeAndWait(ask);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				return null;
			} catch (InvocationTargetException e) {
				return null;
			}
		}
		return answer[0];
	}
}
