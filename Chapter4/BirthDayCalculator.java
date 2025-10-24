package com.smallproject.edu;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class BirthDayCalculator {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Birth Day to Today Calculator ===");
        System.out.println("Enter your birth date (YYYY-MM-DD format): ");
        
        String birthDateString = scanner.nextLine();
        
        try {
            // Parse the birth date
            LocalDate birthDate = LocalDate.parse(birthDateString);
            LocalDate today = LocalDate.now();
            
            // Validate that birth date is not in the future
            if (birthDate.isAfter(today)) {
            	System.out.println("Error: Birth data cannot be in the future!");
            	scanner.close();
            	return;
             }
            
            // Method 1: Using Period class to get detailed breakdown
            Period age = Period.between(birthDate, today);
            System.out.println("\n=== Detailed Age Calculation ===");
            System.out.println("Birth Date: " + birthDate.format(DateTimeFormatter.ofPattern("dd MMMM yyyy")));
            System.out.println("Today: " + today.format(DateTimeFormatter.ofPattern("dd MMMM yyyy")));
            System.out.println("Age: " + age.getYears() + " years, " + 
                             age.getMonths() + " months, " + 
                             age.getDays() + " days");
            
            // Method 2: Using epoch days for exact total days
            long totalDays = today.toEpochDay() - birthDate.toEpochDay();
            System.out.println("\n=== Total Days Calculation ===");
            System.out.println("Total days lived: " + totalDays + " days");
            
            // Additional calculations
            long weeks = totalDays / 7;
            long remainingDays = totalDays % 7;
            System.out.println("That's equivalent to: " + weeks + " weeks and " + remainingDays + " days");
            
            // Calculate days until next birthday
            LocalDate nextBirthday = birthDate.withYear(today.getYear());
            if (nextBirthday.isBefore(today) || nextBirthday.equals(today)) {
                nextBirthday = nextBirthday.plusYears(1);
            }
            long daysUntilBirthday = nextBirthday.toEpochDay() - today.toEpochDay();
            System.out.println("Days until next birthday: " + daysUntilBirthday + " days");
            
            // Calculate what day of week they were born
            System.out.println("You were born on a " + birthDate.getDayOfWeek());
            
        } catch (Exception e) {
            System.out.println("Error: Invalid date format! Please use YYYY-MM-DD format.");
            System.out.println("Example: 1990-12-25");
        }
        
        scanner.close();
    }
}
