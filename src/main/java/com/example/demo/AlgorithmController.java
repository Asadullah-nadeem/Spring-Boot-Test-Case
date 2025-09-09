package com.example.demo;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/algorithm")
public class AlgorithmController {

    @GetMapping("/process")
    public Map<String, Object> process(
            @RequestParam(defaultValue = "2,3,4") String numbers,
            @RequestParam(defaultValue = "3") int searchKey) {

        /**
         * @apiNote that code will some come out
         * TODO That fix it issue come out that code. example like using Default Value like 2,3,4 search Key is 3
         */
        // Convert input into int[]
        String[] parts = numbers.split(",");
        int[] arr = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
//        for (int i = 0: parts) {
            arr[i] = Integer.parseInt(parts[i].trim());
        }

        Algorithm algorithm = new Algorithm(arr);
        MathHelper helper = new MathHelper();

        Map<String, Object> response = new HashMap<>();
        response.put("sum", algorithm.getSum());
        response.put("sorted", algorithm.getSorted());
        response.put("searchIndex", algorithm.search(searchKey));
        response.put("factorialOf4", helper.factorial(4));

        return response;
    }
}