Grade Management System – Test Cases

Test Case 1: Add Student Successfully
Test Description: Verify that the system can add a student with valid marks.
Input:

Student Name: Alice
Mathematics: 92
Science: 88
English: 95
History: 78
Computer: 91

Expected Result: Student marks should be added successfully.
Actual Result: Student marks added successfully.
Status: PASS

Test Case 2: View Student Records
Test Description: Verify that the system displays all stored student records.
Input: Select menu option 2.
Expected Result: Student names, subject marks, averages, and grades should be displayed.
Actual Result: Student records were displayed correctly.
Status: PASS

Test Case 3: Calculate Student Performance
Test Description: Verify average, highest, and lowest mark calculations.
Input: Select menu option 3.
Expected Result: The system should display the average, highest mark, lowest mark, and grade.
Actual Result: Calculations were displayed correctly.
Status: PASS

Test Case 4: Search Student
Test Description: Verify that an existing student can be searched by name.
Input: Search for Alice.
Expected Result: The system should display the matching student's average and grade.
Actual Result: Student Alice was found successfully.
Status: PASS

Test Case 5: Find Top Performer
Test Description: Verify that the system identifies the student with the highest average.
Input: Select menu option 5.
Expected Result: The student with the highest average should be displayed.
Actual Result: Alice was identified as the top performer with an average of 88.80.
Status: PASS

Test Case 6: Generate Performance Report
Test Description: Verify that the system generates the complete performance report.
Input: Select menu option 6.
Expected Result:

Total student count.
Subject-wise averages.
Grade distribution.
Top performer.
Overall class average.

Actual Result: The performance report was generated successfully. The overall class average was 85.33.
Status: PASS

Test Case 7: Validate Marks
Test Description: Verify that the system rejects marks outside the permitted range.
Input: Enter 120 as a subject mark.
Expected Result: The system should reject the invalid mark and request a valid mark between 0 and 100.
Actual Result: Marks above 100 were rejected with the correct error message.
Status: PASS
