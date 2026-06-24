/**
 * 
 */
package com.webmethods.caf.tasksearch;

/**
 * @author Administrator
 *
 */

import javax.portlet.PortletPreferences;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "TaskSearch")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "TaskSearch", beanType = BeanType.PORTLET)
public class TaskSearch extends com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.STEPS_UI_Search STEPS_UI_Search = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public TaskSearch() {
		super(PREFERENCES_NAMES);
	}
	
	/**
	 * Call this method in order to persist
	 * Portlet preferences
	 */
	public void storePreferences() throws Exception {
		updatePreferences();
		PortletPreferences preferences = getPreferences();
		preferences.store();
	}

	public com.webmethods.caf.STEPS_UI_Search getSTEPS_UI_Search()  {
		if (STEPS_UI_Search == null) {
		    STEPS_UI_Search = (com.webmethods.caf.STEPS_UI_Search)resolveExpression("#{STEPS_UI_Search}");
		}
		return STEPS_UI_Search;
	}
}