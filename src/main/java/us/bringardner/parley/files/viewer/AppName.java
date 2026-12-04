/**
 * <PRE>
 * 
 * Copyright Tony Bringarder 1998, 2025 <A href="http://bringardner.com/tony">Tony Bringardner</A>
 * 
 *
 *   Licensed under the Apache License, Version 2.0 (the "License");
 *   you may not use this file except in compliance with the License.
 *   You may obtain a copy of the License at
 *
 *       <A href="http://www.apache.org/licenses/LICENSE-2.0">http://www.apache.org/licenses/LICENSE-2.0</A>
 *
 *   Unless required by applicable law or agreed to in writing, software
 *   distributed under the License is distributed on an "AS IS" BASIS,
 *   WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *   See the License for the specific language governing permissions and
 *   limitations under the License.
 *  </PRE>
 *   
 *   
 *	@author Tony Bringardner   
 *
 *
 * ~version~V000.00.01-V000.00.00-
 */
package us.bringardner.parley.files.viewer;

import us.bringardner.parley.core.BaseObject;

/**
 * The name the application shows people: the macOS application menu, the Help &gt; About menu item and the About
 * window. The default is {@value #DEFAULT_APP_NAME}; the setting {@value #PROPERTY_APP_NAME} changes it, read as
 * every Parley setting is (the environment variable {@code PARLEY_FILES_VIEWER_APPNAME}, then the system
 * property, then a properties file, then the default).
 *
 * <p>The installers are named from the same setting (parley-build's packaging reads the environment variable
 * when it builds them), so the installed name and the name shown here come from one place. Only the name people
 * see is configurable: the Maven artifact, the repository and the launcher names stay parley-files-viewer.
 */
final class AppName extends BaseObject {

	/** the setting that names the application */
	static final String PROPERTY_APP_NAME = "parley.files.viewer.appName";

	/** the name when {@link #PROPERTY_APP_NAME} is not set */
	static final String DEFAULT_APP_NAME = "Parley Files";

	private static final AppName INSTANCE = new AppName();

	private AppName() {
	}

	/** @return the name to show: the setting, or {@value #DEFAULT_APP_NAME} when it is not set or is blank */
	static String get() {
		String ret = INSTANCE.getProperty(PROPERTY_APP_NAME, DEFAULT_APP_NAME);
		if( ret == null || ret.isBlank() ) {
			return DEFAULT_APP_NAME;
		}
		return ret.strip();
	}
}
