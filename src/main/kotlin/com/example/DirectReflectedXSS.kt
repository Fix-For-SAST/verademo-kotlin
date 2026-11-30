package com.example
import jakarta.servlet.http.*
import org.owasp.encoder.Encode

class DirectReflectedXSS {
    fun doGet(request: HttpServletRequest, response: HttpServletResponse) {
        val input: String? = request.getParameter("input")
        val safeInput = input?.let { Encode.forHtml(it) } ?: ""
        response.writer.println(safeInput)
    }
}

