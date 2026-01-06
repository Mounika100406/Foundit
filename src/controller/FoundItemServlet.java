package controller;

import java.io.File;
import java.io.IOException;
import java.sql.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import model.FoundItem;
import model.User;
import service.ItemService;

@WebServlet("/postFound")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024,
    maxFileSize = 5 * 1024 * 1024,
    maxRequestSize = 10 * 1024 * 1024
)
public class FoundItemServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String itemName = request.getParameter("itemName");
        String category = request.getParameter("category");
        String location = request.getParameter("location");
        String description = request.getParameter("description");
        Date foundDate = Date.valueOf(request.getParameter("foundDate"));

        Part imagePart = request.getPart("image");
        String fileName = imagePart.getSubmittedFileName();

        String imagePath = "images/uploads/default.png";

        if (fileName != null && !fileName.isEmpty()) {
            String uploadDir = getServletContext().getRealPath("")
                    + File.separator + "images" + File.separator + "uploads";

            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();

            imagePart.write(uploadDir + File.separator + fileName);
            imagePath = "images/uploads/" + fileName;
        }

        User user = (User) request.getSession().getAttribute("currentUser");

        FoundItem foundItem = new FoundItem(
                itemName,
                category,
                location,
                description,
                imagePath,
                foundDate,
                user.getUserId()
        );

        new ItemService().postFoundItem(foundItem);

        response.sendRedirect("jsp/viewFound.jsp");
    }
}