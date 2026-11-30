package com.example
import jakarta.servlet.http.*

class DirectReflectedXSS {
    fun doGet(request: HttpServletRequest, response: HttpServletResponse) {
        response.writer.println(request.getParameter("input"))
    }
}

