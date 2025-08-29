package mvc;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class UpdateFormHandler implements CommandHandler{
	
	public String process(HttpServletRequest request, HttpServletResponse response) {
		return "/WEB-INF/view/update_form_view.jsp";
	}

}
