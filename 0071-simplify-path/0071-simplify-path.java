import java.util.*;

class Solution {
    public String simplifyPath(String path) {

        // Stack to store directory names
        Stack<String> stack = new Stack<>();

        // Split the path using slash '/'
        String[] parts = path.split("/");

        // Process each part of the path
        for (String part : parts) {

            // Ignore empty strings and current directory "."
            if (part.equals("") || part.equals(".")) {
                continue;
            }

            // Move to the parent directory
            else if (part.equals("..")) {

                // Remove the last directory if the stack is not empty
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            }

            // Any other name is a valid directory
            else {
                stack.push(part);
            }
        }

        // Build the simplified canonical path
        StringBuilder result = new StringBuilder();

        // Every canonical path starts with '/'
        for (String dir : stack) {
            result.append("/");
            result.append(dir);
        }

        // If the stack is empty, return root "/"
        if (result.length() == 0) {
            return "/";
        }

        return result.toString();
    }
}