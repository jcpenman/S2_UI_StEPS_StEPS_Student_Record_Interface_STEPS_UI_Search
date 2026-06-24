package com.webmethods.caf.is.wsclient.steps_ui_student.search.wsd.createstudsearchqueryincltasks_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.search.wsd.createstudsearchqueryincltasks_wsd.IcreateStudSearchqueryInclTasks_WSD_PortType.createStudSearchqueryInclTasks.
 */
@ManagedBean(name = "CreateStudSearchqueryInclTasks")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class QueryInclTasks_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 459686938509758464L;

	/**
	 * Default constructor
	 */
	public QueryInclTasks_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.search.wsd.createstudsearchqueryincltasks_wsd.IcreateStudSearchqueryInclTasks_WSD_PortType.class, // port type proxy class
			"createStudSearchqueryInclTasks", // method to invoke
			new String[] { "createStudSearchqueryInput", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.search.wsd.createstudsearchqueryincltasks_wsd.createStudSearchqueryInput.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:createStudSearchqueryInclTasks_WSD.wsdl");
		setMapUrls(new String[] { "classpath:createStudSearchqueryInclTasks_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.search.wsd.createstudsearchqueryincltasks_wsd.createStudSearchqueryOutput();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 434585024937771008L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.search.wsd.createstudsearchqueryincltasks_wsd.createStudSearchqueryInput createStudSearchqueryInput  = new  com.webmethods.caf.is.wsclient.steps_ui_student.search.wsd.createstudsearchqueryincltasks_wsd.createStudSearchqueryInput() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.search.wsd.createstudsearchqueryincltasks_wsd.createStudSearchqueryInput getCreateStudSearchqueryInput() {
			return createStudSearchqueryInput;
		}

		public void setCreateStudSearchqueryInput(com.webmethods.caf.is.wsclient.steps_ui_student.search.wsd.createstudsearchqueryincltasks_wsd.createStudSearchqueryInput createStudSearchqueryInput) {
			this.createStudSearchqueryInput = createStudSearchqueryInput;
		} 	
		
	}
	
	
	
	/**
	 * Return method invocation parameters bean
	 */
	public Parameters getParameters() {
		return (Parameters)parameters;
	}	
	


	
	/**
	 * Return method invocation result
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_student.search.wsd.createstudsearchqueryincltasks_wsd.createStudSearchqueryOutput getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.search.wsd.createstudsearchqueryincltasks_wsd.createStudSearchqueryOutput)result;
	}
	

		
}