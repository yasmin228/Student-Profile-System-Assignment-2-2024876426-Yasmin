package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.util.ArrayList;
import com.profile.bean.ProfileBean;

public final class viewProfiles_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  private org.glassfish.jsp.api.ResourceInjector _jspx_resourceInjector;

  public java.util.List<String> getDependants() {
    return _jspx_dependants;
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;

    try {
      response.setContentType("text/html;charset=UTF-8");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("    <head>\n");
      out.write("        <title>All Student Profiles</title>\n");
      out.write("        <link rel=\"stylesheet\" href=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css\">\n");
      out.write("    </head>\n");
      out.write("    <body class=\"bg-light\">\n");
      out.write("    <div class=\"container mt-4\">\n");
      out.write("        <div class=\"card shadow\">\n");
      out.write("            <div class=\"card-header bg-primary text-white\">\n");
      out.write("                <h2><i class=\"bi bi-card-list\"></i>\n");
      out.write("                    All Student Profiles\n");
      out.write("                </h2>\n");
      out.write("            </div>\n");
      out.write("            <div class=\"card-body\">\n");
      out.write("                ");
ArrayList<ProfileBean> profiles = (ArrayList<ProfileBean>)request.getAttribute("profiles");
      out.write("\n");
      out.write("                <h5>\n");
      out.write("                    Total Students :\n");
      out.write("                    ");
      out.print( profiles == null ? 0 : profiles.size() );
      out.write("\n");
      out.write("                </h5>\n");
      out.write("                <table class=\"table table-bordered table-hover table-striped\">\n");
      out.write("                    <tr class=\"table-primary\">\n");
      out.write("                        <th>ID</th>\n");
      out.write("                        <th>Name</th>\n");
      out.write("                        <th>Student ID</th>\n");
      out.write("                        <th>Program</th>\n");
      out.write("                        <th>Email</th>\n");
      out.write("                        <th>Hobbies</th>\n");
      out.write("                        <th>Introduction</th>\n");
      out.write("                    </tr>\n");
      out.write("                    ");
if(profiles != null && !profiles.isEmpty()){ 
                        for(ProfileBean p : profiles){
                    
      out.write("\n");
      out.write("                    <tr>\n");
      out.write("                        <td>");
      out.print( p.getId());
      out.write("</td>\n");
      out.write("                        <td>");
      out.print( p.getName());
      out.write("</td>\n");
      out.write("                        <td>");
      out.print( p.getStudentId());
      out.write("</td>\n");
      out.write("                        <td>");
      out.print( p.getProgram());
      out.write("</td>\n");
      out.write("                        <td>");
      out.print( p.getEmail());
      out.write("</td>\n");
      out.write("                        <td>");
      out.print( p.getHobbies());
      out.write("</td>\n");
      out.write("                        <td>");
      out.print( p.getIntro());
      out.write("</td>\n");
      out.write("                    </tr>\n");
      out.write("\n");
      out.write("                    ");

                    }

                    }else{
                    
      out.write("\n");
      out.write("                    <tr>\n");
      out.write("                        <td colspan=\"7\" class=\"text-center text-danger\">\n");
      out.write("                            No student profile found.\n");
      out.write("                        </td>\n");
      out.write("                    </tr>   \n");
      out.write("                    ");


                    }

                    
      out.write("\n");
      out.write("                </table>\n");
      out.write("                <a href=\"index.html\" class=\"btn btn-primary\">\n");
      out.write("                    <i class=\"bi bi-house-fill\"></i>\n");
      out.write("                    Back Home\n");
      out.write("                </a>\n");
      out.write("            </div>\n");
      out.write("        </div>\n");
      out.write("    </div>\n");
      out.write("    </body>\n");
      out.write("</html>\n");
    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          out.clearBuffer();
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
        else throw new ServletException(t);
      }
    } finally {
      _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }
}
