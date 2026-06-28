package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class profile_jsp extends org.apache.jasper.runtime.HttpJspBase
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

      out.write("<!-- \n");
      out.write("NAME: YASMIN SYAMINI BINTI YAHYA\n");
      out.write("MATRIC NO: 2024876426\n");
      out.write("ASSIGNMENT: INDIVIDUAL ASSIGNMENT 2\n");
      out.write("COURSE: CSC584 - ENTERPRISE PROGRAMMING\n");
      out.write("-->\n");
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("    <head>\n");
      out.write("    <title>Profile Information</title>\n");
      out.write("\n");
      out.write("    <!-- Bootstrap CSS -->\n");
      out.write("    <link rel=\"stylesheet\"\n");
      out.write("    href=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css\">\n");
      out.write("\n");
      out.write("    <!-- Bootstrap Icons -->\n");
      out.write("    <link rel=\"stylesheet\"\n");
      out.write("    href=\"https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css\">\n");
      out.write("\n");
      out.write("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">\n");
      out.write("    \n");
      out.write("    <style>\n");
      out.write("        body\n");
      out.write("        {\n");
      out.write("            background-color:#eef2f7;\n");
      out.write("            font-family:Arial, sans-serif;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .card\n");
      out.write("        {\n");
      out.write("            max-width:700px;\n");
      out.write("            margin:40px auto;\n");
      out.write("            border-radius:10px;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .header\n");
      out.write("        {\n");
      out.write("            background-color:#0d6efd;\n");
      out.write("            color:white;\n");
      out.write("            padding:20px;\n");
      out.write("            text-align:center;\n");
      out.write("            border-radius:10px 10px 0 0;\n");
      out.write("        }\n");
      out.write("    </style>    \n");
      out.write("    </head>\n");
      out.write("    \n");
      out.write("    <body>\n");
      out.write("        <div class =\"container\">\n");
      out.write("            <div class=\"card shadow\">\n");
      out.write("                <div class=\"header\">\n");
      out.write("                    <h2>\n");
      out.write("                        <i class=\"bi bi-person-vcard\"></i>\n");
      out.write("                        Student Profile\n");
      out.write("                    </h2>    \n");
      out.write("                </div>\n");
      out.write("                <div class=\"card-body\">\n");
      out.write("                    <!-- Display submitted information -->\n");
      out.write("                    <p>\n");
      out.write("                        <strong>Name:</strong>\n");
      out.write("                        ");
      out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${profile.name}", java.lang.String.class, (PageContext)_jspx_page_context, null));
      out.write("\n");
      out.write("                    </p>\n");
      out.write("\n");
      out.write("                    <p>\n");
      out.write("                        <strong>Student ID:</strong>\n");
      out.write("                        ");
      out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${profile.studentId}", java.lang.String.class, (PageContext)_jspx_page_context, null));
      out.write("\n");
      out.write("                    </p>\n");
      out.write("\n");
      out.write("                    <p>\n");
      out.write("                        <strong>Program:</strong>\n");
      out.write("                        ");
      out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${profile.program}", java.lang.String.class, (PageContext)_jspx_page_context, null));
      out.write("\n");
      out.write("                    </p>\n");
      out.write("\n");
      out.write("                    <p>\n");
      out.write("                        <strong>Email:</strong>\n");
      out.write("                        ");
      out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${profile.email}", java.lang.String.class, (PageContext)_jspx_page_context, null));
      out.write("\n");
      out.write("                    </p>\n");
      out.write("\n");
      out.write("                    <p>\n");
      out.write("                        <strong>Hobbies:</strong>\n");
      out.write("                        ");
      out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${profile.hobbies}", java.lang.String.class, (PageContext)_jspx_page_context, null));
      out.write("\n");
      out.write("                    </p>\n");
      out.write("\n");
      out.write("                    <p>\n");
      out.write("                        <strong>Self Introduction:</strong>\n");
      out.write("                        ");
      out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${profile.intro}", java.lang.String.class, (PageContext)_jspx_page_context, null));
      out.write("\n");
      out.write("                    </p>\n");
      out.write("\n");
      out.write("                    <div class=\"mt-4\">\n");
      out.write("                        <a href=\"index.html\" class=\"btn btn-success\">\n");
      out.write("                            <i class=\"bi bi-house-fill\"></i>\n");
      out.write("                            Back to Home\n");
      out.write("                        </a>\n");
      out.write("\n");
      out.write("                        <a href=\"ViewProfilesServlet\" class=\"btn btn-primary\">\n");
      out.write("                            <i class=\"bi bi-card-list\"></i>\n");
      out.write("                            View All Profiles\n");
      out.write("                        </a>\n");
      out.write("                    </div>\n");
      out.write("                </div>\n");
      out.write("            </div>\n");
      out.write("        </div>    \n");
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
