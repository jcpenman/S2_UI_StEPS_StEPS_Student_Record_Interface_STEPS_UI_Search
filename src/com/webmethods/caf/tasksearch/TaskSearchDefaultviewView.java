package com.webmethods.caf.tasksearch;

import com.webmethods.caf.faces.data.task.impl.TaskContentProviderExtended;
import com.webmethods.caf.portlet.IPortletURL;
import com.webmethods.portal.PortalException;
import com.webmethods.portal.bizPolicy.IContext;
import com.webmethods.portal.bizPolicy.impl.ContextFactory;
import com.webmethods.portal.framework.impl.PortalServlet;
/**
 * @author Administrator
 *
 */
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * @author BSU-User
 *
 */
@ManagedBean(name = "TaskSearchDefaultviewView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "TaskSearch/default", beanType = BeanType.PAGE)
public class TaskSearchDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.tasksearch.TaskSearch taskSearch = null;
	private java.lang.Boolean markForSearch;
	private java.lang.Boolean isClientSideMessageRequested;
	private com.webmethods.caf.tasksearch.ClientSideError clientSideError = null;
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.is.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd.RequestLock_WSC requestLock = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.search.wsd.createstudsearchqueryincltasks_wsd.QueryInclTasks_WSC createStudSearchqueryInclTasks = null;
	private com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider treeResultProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] SEARCH_PROPERTY_BINDINGS = new String[][] {
		{"#{TaskSearchDefaultviewView.markForSearch}", "false"},
		{"#{TaskSearchDefaultviewView.createStudSearchqueryInclTasks.refresh}", null},
	};
	private static final String[][] TREERESULTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{treeResultProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_student.search.wsd.createstudsearchqueryincltasks_wsd.StudSearchTS"},
		{"#{treeResultProvider.rowVariable}", "result"},
		{"#{treeResultProvider.rowIdBinding}", "#{result.rowID}"},
		{"#{treeResultProvider.list}", "#{TaskSearchDefaultviewView.createStudSearchqueryInclTasks.result.studsearchts}"},
		{"#{treeResultProvider.parentIdBinding}", "#{result.parentRowID}"},
	};
	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] {
		{"#{createErrorTag.authCredentials.requiresAuth}", "true"},
		{"#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD"},
		{"#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] REQUESTLOCK_PROPERTY_BINDINGS = new String[][] {
		{"#{requestLock.authCredentials.requiresAuth}", "true"},
		{"#{requestLock.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Core.RecordLocking.WSD:requestLock_WSD"},
		{"#{requestLock.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{requestLock.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] CREATESTUDSEARCHQUERYINCLTASKS_PROPERTY_BINDINGS = new String[][] {
		{"#{createStudSearchqueryInclTasks.authCredentials.requiresAuth}", "true"},
		{"#{createStudSearchqueryInclTasks.autoRefresh}", "false"},
		{"#{createStudSearchqueryInclTasks.parameters.createStudSearchqueryInput.userID}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{createStudSearchqueryInclTasks.socketTimeout}", "60000"},
		{"#{createStudSearchqueryInclTasks.reuseSession}", "false"},
		{"#{createStudSearchqueryInclTasks.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Search.WSD:createStudSearchqueryInclTasks_WSD"},
		{"#{createStudSearchqueryInclTasks.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{createStudSearchqueryInclTasks.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	public String initialize() {
	    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, this, "initialize", true, false);
	    this.resetSearchService();
	    
		return null;
	}

	public com.webmethods.caf.tasksearch.TaskSearch getTaskSearch()  {
		if (taskSearch == null) {
		    taskSearch = (com.webmethods.caf.tasksearch.TaskSearch)resolveExpression("#{TaskSearch}");
		}
		return taskSearch;
	}

	public com.webmethods.caf.tasksearch.ClientSideError getClientSideError()  {
		if (clientSideError == null) {
			clientSideError = new com.webmethods.caf.tasksearch.ClientSideError();
		}
	
	    resolveDataBinding(CLIENTSIDEERROR_PROPERTY_BINDINGS, clientSideError, "clientSideError", false, false);
		return clientSideError;
	}

	public java.lang.Boolean getIsClientSideMessageRequested()  {
		
		return isClientSideMessageRequested;
	}

	public void setIsClientSideMessageRequested(java.lang.Boolean isClientSideMessageRequested)  {
		this.isClientSideMessageRequested = isClientSideMessageRequested;
	}

	public java.lang.Boolean getMarkForSearch()  {
		
		return markForSearch;
	}

	public void setMarkForSearch(java.lang.Boolean markForSearch)  {
		this.markForSearch = markForSearch;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag()  {
		if (createErrorTag == null) {
		    createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC)resolveExpression("#{CreateErrorTag}");
		}
	
	    resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd.RequestLock_WSC getRequestLock()  {
		if (requestLock == null) {
		    requestLock = (com.webmethods.caf.is.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd.RequestLock_WSC)resolveExpression("#{RequestLock}");
		}
	
	    resolveDataBinding(REQUESTLOCK_PROPERTY_BINDINGS, requestLock, "requestLock", false, false);
		return requestLock;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.search.wsd.createstudsearchqueryincltasks_wsd.QueryInclTasks_WSC getCreateStudSearchqueryInclTasks()  {
		if (createStudSearchqueryInclTasks == null) {
		    createStudSearchqueryInclTasks = (com.webmethods.caf.is.wsclient.steps_ui_student.search.wsd.createstudsearchqueryincltasks_wsd.QueryInclTasks_WSC)resolveExpression("#{CreateStudSearchqueryInclTasks}");
		}
	
	    resolveDataBinding(CREATESTUDSEARCHQUERYINCLTASKS_PROPERTY_BINDINGS, createStudSearchqueryInclTasks, "createStudSearchqueryInclTasks", false, false);
		return createStudSearchqueryInclTasks;
	}

	public com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider getTreeResultProvider()  {
		if (treeResultProvider == null) {
		    treeResultProvider = (com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider)resolveExpression("#{TreeResultProvider}");
		}
	
	    resolveDataBinding(TREERESULTPROVIDER_PROPERTY_BINDINGS, treeResultProvider, "treeResultProvider", false, false);
	    return treeResultProvider;
	}

	public void setTreeResultProvider(com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider treeResultProvider)  {
		this.treeResultProvider = treeResultProvider;
	}
	
	
	
	public String createClientSideError() {
		this.createMessage(this.getClientSideError().getTitle(), this.getClientSideError().getStyle(), this.getClientSideError().getMessage());
	    this.setIsClientSideMessageRequested(true);
		
		return null;
	}

	public String search() {
	    resolveDataBinding(SEARCH_PROPERTY_BINDINGS, this, "search.this", true, false);
		return null;
	}

	public void acceptAndOpenTask() throws Exception {
		TaskContentProviderExtended task1 = new TaskContentProviderExtended();
		String currentTaskID = PortalServlet.getCurrentRequest().getParameter("currentTaskID");
		task1.setTaskID(currentTaskID);
		
	    //We need to establish if the task was accepted in this method.
	    //After task1.acceptTask() is called we use this boolean to find this out
		boolean acceptedBefore = task1.getTaskInfo().isCurrentUserAccepted();
	    task1.acceptTask();

	   	//If the task has been accepted in this method call notify the openTask() method appropriately
		if (!acceptedBefore && task1.getTaskInfo().isCurrentUserAccepted()) {
			openTask(true);
		} else {
			openTask(false);
		}
	
	
	}

	/**
	 * Opens task details
	 */
	public void openTask(boolean accepted) throws Exception {
		String taskPageAlias = "steps.pages.application.studentrecord.navigation";
		String taskPortletAlias = "steps.pages.application.studentrecord.navigation.studenttaskview";
		String currentTaskID = PortalServlet.getCurrentRequest().getParameter("currentTaskID");
		String parentRowID = PortalServlet.getCurrentRequest().getParameter("parentRowID");
		String rowID = PortalServlet.getCurrentRequest().getParameter("currentRowID");
		this.getTreeResultProvider().setRowById(parentRowID);
		String currentStudRef = this.getTreeResultProvider().getValue("stud_ref_no").toString();

		//String currentStudRef = this.getStudRefNo(); Defect 326
		
		// Create parent URL
		IPortletURL portletURL = createRenderUrl();
		portletURL.clearParameters();
		portletURL.clearState();
		
		// Initialise URL parameters
		portletURL.setBaseURL(taskPageAlias);
		portletURL.setPortlet(taskPortletAlias);
		portletURL.setParameter("taskID", currentTaskID);
		
		// Create finishURL for returning from task
		IPortletURL finishURL = createActionUrl();
		finishURL.setGlobalParameter(IPortletURL.GLOBAL_PARAMETER_KEEP_STATE, "true");
		finishURL.setTargetAction("#{activePageBean.treeResultProvider.refresh}");
		portletURL.setParameter("finishUrl", finishURL.toString());
		portletURL.setParameter("renderPortlet","true");
		
		//Set the taskAction parameter to "ACCEPTED" or "VIEWED" as appropriate
		if(accepted) {
			portletURL.setParameter("taskAction", "ACCEPTED");			
			// If the task is accepted, lock the task for the user before navigating to students record
	        this.getRequestLock().getParameters().getRequestLock().setEmployee_in(this.getFacesContext().getExternalContext().getUserPrincipal().getName());
	        this.getRequestLock().getParameters().getRequestLock().setReference_id_type("STUDENT");
	        this.getRequestLock().getParameters().getRequestLock().setReference_id_in(currentStudRef);
	        this.getRequestLock().refresh();
		} else {
			portletURL.setParameter("taskAction", "VIEWED");
		}	
				
		// Set the record locking portlet preferences
		IPortletURL recordLockPortlet = portletURL.addPortletURL("steps.pages.application.studentrecord.navigation.recordlock");
		recordLockPortlet.setParameter("executeLock", "true");
		recordLockPortlet.setParameter("showUpdateButton", "false");
		recordLockPortlet.setParameter("referenceIDType", "STUDENT");		
		recordLockPortlet.setParameter("editMode", "true");
		if(currentStudRef != null) {
			recordLockPortlet.setParameter("referenceID", currentStudRef);			
		}
		
		// Set the employee activity portlet preference
		IPortletURL employeeActivityPortlet = portletURL.addPortletURL("steps.pages.application.studentrecord.navigation.employeeactivity");
		employeeActivityPortlet.setParameter("renderPortlet","false");
		employeeActivityPortlet.setParameter("stud_ref_no", currentStudRef);
		
		// Set the session navigation portlet preferences
		IPortletURL sessionNavigationPortlet = portletURL.addPortletURL("steps.pages.application.studentrecord.navigation.sessionnavigation");		
		sessionNavigationPortlet.setParameter("stud_ref_no", currentStudRef);
		
		this.updateRequestSessionAttributes(rowID);
		this.getFacesContext().getExternalContext().redirect(portletURL.toString());
	}

	public String enterStudent() {
		try {
			String currentStudRef = (String)PortalServlet.getCurrentRequest().getParameter("studRefNo");
			// Create parent URL
			IPortletURL studenttaskviewURL = createRenderUrl();
			studenttaskviewURL.clearParameters();
			studenttaskviewURL.clearState();
			
			// Initialise URL parameters
			studenttaskviewURL.setBaseURL("steps.pages.application.studentrecord.navigation");
			studenttaskviewURL.setPortlet("steps.pages.application.studentrecord.navigation.studenttaskview");
			studenttaskviewURL.setParameter("renderPortlet", "false");
	
			//Set the record locking portlet preferences
			IPortletURL recordLockPortlet = studenttaskviewURL.addPortletURL("steps.pages.application.studentrecord.navigation.recordlock");
			recordLockPortlet.setParameter("executeLock","false");
			recordLockPortlet.setParameter("editMode","false");
			recordLockPortlet.setParameter("showUpdateButton", "false");
			recordLockPortlet.setParameter("referenceIDType", "STUDENT");		
			if (currentStudRef != null) {
				recordLockPortlet.setParameter("referenceID", currentStudRef);
			}

			// Set the student navigation portlet preferences
			IPortletURL studentNavigationPortlet = studenttaskviewURL.addPortletURL("steps.pages.application.studentrecord.navigation.sessionnavigation");
			this.updateRequestSessionAttributes(null);
			if (currentStudRef != null) {
				studentNavigationPortlet.setParameter("stud_ref_no", currentStudRef);
			}
			
			//Set the employee activity portlet preference
			IPortletURL employeeActivityPortlet = studenttaskviewURL.addPortletURL("steps.pages.application.studentrecord.navigation.employeeactivity");
			employeeActivityPortlet.setParameter("renderPortlet", "true");	
			employeeActivityPortlet.setParameter("stud_ref_no", currentStudRef);	
			employeeActivityPortlet.setParameter("taskConfirmed", "false");	
			employeeActivityPortlet.setParameter("cancelURL", "steps.pages.application.studentrecord.search");	
			employeeActivityPortlet.setParameter("finishURL", "steps.pages.application.studentrecord.search");
			PortalServlet.getCurrentRequest().getSession().setAttribute("currentWorkType", "");
			
			this.getFacesContext().getExternalContext().redirect(studenttaskviewURL.toString());
		} catch (Exception e) {
			log(e);
		}
		return null;
	}
	
	
	// Defect 358 - this method removes the link/deletes the task that has been completed - attribute set in openTask(boolean accepted);
	
	public void removeTaskLink() {
		String rowID = ""; 
		IContext context = null;
		try {
			context = ContextFactory.acquireContext(false);
			rowID = (String) context.getAttribute("rowID", IContext.SCOPE_SESSION);
			if (rowID != null && !"".equalsIgnoreCase(rowID)) {
				getTreeResultProvider().setRowById(rowID);
				getTreeResultProvider().deleteRow();// Defect 369
				getCreateStudSearchqueryInclTasks().refresh();
				// Reset rowId to null
				context.setAttribute("rowID", "", IContext.SCOPE_SESSION);
			}
		} catch (PortalException e) {
			log("Portal Exception: " + e);
		}
	}
	
	//This method is overridden to invoke a search where the search button has not been pressed.  That way search results
	//should always be correct
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		this.removeTaskLink(); // Defect 358
		
		//DEFECT 349 - Removed below as it caused arbitrary results
		
/*		//Get mark for search which will have been set to false if the Search button was pressed to invoke this request
		Boolean markForSearch = this.getMarkForSearch();
		
		//If the value is null or true then invoke the search
		if(markForSearch==null||(markForSearch!=null&&markForSearch.booleanValue()))
		{
			//this.getCreateStudSearchqueryInclTasks().refresh();
		}
		
		//Set mark for search as true for the next request.  This will remain true unless the Search button is clicked
		this.setMarkForSearch(new Boolean(true));
*/		
	}

	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		this.resetSharedMessaging();
	}

	/**
	 * 
	 */
	private void updateRequestSessionAttributes(String rowID) {
		
		IContext context;// Defect 327
		try {
			context = ContextFactory.acquireContext(false);
			context.setAttribute("sourcesn", "STUDENTSEARCH", IContext.SCOPE_SESSION);// Set source of request for Session navigation bar
			context.setAttribute("sourcepn", "STUDENTSEARCH", IContext.SCOPE_SESSION);// Set source of request for Portlet navigation bar
			if ( rowID != null) {
				context.setAttribute("rowID", rowID, IContext.SCOPE_SESSION);// Set task row id for removal of link after complete task & return
			}
		} catch (PortalException e) {
			log(e);
		}
		
	}

//  Defect 326	
//	private String getStudRefNo()
//    {
//		if(this.getTreeResultProvider().getParentId() != null){
//			this.getTreeResultProvider().setRowById(this.getTreeResultProvider().getParentId().toString());
//		}
//    	return this.getTreeResultProvider().getValue("stud_ref_no").toString();
//    }

	private void resetSearchService() {
		this.getCreateStudSearchqueryInclTasks().getParameters().getCreateStudSearchqueryInput().setStud_ref_no("");
	    this.getCreateStudSearchqueryInclTasks().getParameters().getCreateStudSearchqueryInput().setSlc_reference("");
	    this.getCreateStudSearchqueryInclTasks().getParameters().getCreateStudSearchqueryInput().setForenames("");
	    this.getCreateStudSearchqueryInclTasks().getParameters().getCreateStudSearchqueryInput().setSurname("");
	    this.getCreateStudSearchqueryInclTasks().getParameters().getCreateStudSearchqueryInput().setDob("");
	    this.getCreateStudSearchqueryInclTasks().getParameters().getCreateStudSearchqueryInput().setNino("");
	    this.getCreateStudSearchqueryInclTasks().getParameters().getCreateStudSearchqueryInput().setPostcode("");
	    this.getCreateStudSearchqueryInclTasks().getParameters().getCreateStudSearchqueryInput().setIncludeTaskDetails(false);
	    this.getCreateStudSearchqueryInclTasks().getParameters().getCreateStudSearchqueryInput().setIncludeGRASSDetails(false);
	    this.getCreateStudSearchqueryInclTasks().getParameters().getCreateStudSearchqueryInput().setMaxresults("10");
	    this.getCreateStudSearchqueryInclTasks().getResult().setStudsearchts(new com.webmethods.caf.is.wsclient.steps_ui_student.search.wsd.createstudsearchqueryincltasks_wsd.StudSearchTS[] {});
	}

	private void resetSharedMessaging() {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(null);
		this.getCreateErrorTag().getResult().setSharedMessage(null);
		this.setIsClientSideMessageRequested(false);
	}

	/**
	 * @param st
	 */
	private void createMessage(String title, String style, String message) {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(title);
	    this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(style);
	    this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(message);
	    this.getCreateErrorTag().refresh();
	}


}