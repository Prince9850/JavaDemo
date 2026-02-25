//import com.example.demo.Student;

package com.example.demo;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
// (Make sure these are at the top with your other imports)

// ... inside your MyController class ...

// @PostMapping tells Java to listen for incoming data sent to this URL

@RestController // Tells Spring this class handles web requests
@CrossOrigin(origins = "*") // Allows your HTML file to talk to this server securely
public class MyController {

    // Listens for a request at this exact URL path
    @GetMapping("/api/get-value")
    public String getJavaValue() {
        String message;
        // Here is your actual Java logic!
            message = "Success! The Java Server processed this request. ☕";
        return message;
    }

    @PostMapping("/api/res-value")
    public String receiveValueFromHtml(@RequestBody String userInput) {

        // 1. Print it to the IntelliJ console so you can prove Java got it
        System.out.println("ALERT! The HTML page sent this: " + userInput);

        // 2. Modify the text and send a reply back to the browser
        String reply = "Java successfully received: '" + userInput + "'";
        return reply;
    }
    @PostMapping("/api/submit-student")
    public Student handleStudentData(@RequestBody Student incomingStudent) {

        // Print it to the IntelliJ console to prove it arrived safely
        System.out.println("Java Received -> ID: " + incomingStudent.getId() +
                ", Name: " + incomingStudent.getName() +
                ", Marks: " + incomingStudent.getMarks());

        // Return the exact same object back to the browser
        // Spring Boot automatically converts it back into JSON for you!
        return incomingStudent;
    }
}
//import com.example.demo.Student;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
// ... inside your MyController class ...



