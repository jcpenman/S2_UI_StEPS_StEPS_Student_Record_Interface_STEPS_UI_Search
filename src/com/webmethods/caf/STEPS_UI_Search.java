/**
 * 
 */
package com.webmethods.caf;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ApplicationScoped;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * @author Administrator
 *
 */
@ManagedBean(name = "Steps_ui_search")
@ApplicationScoped
@DTManagedBean(displayName = "STEPS_UI_Search", beanType = BeanType.APPLICATION)
public class STEPS_UI_Search extends com.webmethods.caf.faces.bean.BaseApplicationBean 
{
	public STEPS_UI_Search()
	{
		super();
		setCategoryName( "CafApplication" );
		setSubCategoryName( "STEPS_UI_Search" );
	}
}