package mvc;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class WriteFormHandler implements CommandHandler{
	
	public String process(HttpServletRequest request, HttpServletResponse response) {
		
		return "/WEB-INF/view/writeForm.jsp";
	}

}
