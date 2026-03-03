# Homework-2
Homework 2 for CISC.

Student Management System
CISC 3130 – Data Structures

Brief Description of Each Class

Student.java
Represents a student. Stores studentId, name, email, GPA, major, and year. 
Implements equals() and hashCode() based on studentId to prevent duplicates. 
Implements Comparable<Student> to allow sorting by GPA.

Course.java
Represents a university course. Stores course code, name, credits, instructor, 
maximum enrollment, and a list of prerequisite course codes using ArrayList<String>.

StudentManager.java
Manages students using ArrayList<Student>. 
Supports adding, removing, finding students, filtering by major or year, 
calculating average GPA, and generating lists like honor students and unique majors.

Enrollment.java
Represents a student's enrollment in a course. 
Stores enrollmentId, studentId, courseCode, semester, and grade. 
Converts letter grades (A–F) to grade points.

EnrollmentManager.java
Manages enrollments using ArrayList<Enrollment>. 
Handles enrolling students, checking course capacity, assigning grades, 
calculating GPA from enrollments, and retrieving course/student enrollment data.

CourseManager.java
Manages courses using ArrayList<Course>. 
Supports adding courses, finding courses, filtering by instructor, and 
determining which courses a student can take based on prerequisites and enrollments.

ArrayListUtils.java
Contains generic utility methods:
- swap()
- findMax()
- filter()
- reverse()
- merge()
- sum() and average() for Numbers
- wildcard methods (? extends, ? super, ?)
Demonstrates bounded generics and reusable algorithms.

GenericList.java
A generic wrapper around ArrayList<T> that provides reusable list operations. 
Includes support for adding from another GenericList using bounded generics.

GenericStack.java
A stack implementation using ArrayList<T>. 
Implements push, pop, peek, isEmpty, size, and clear.

GenericQueue.java
A queue implementation using ArrayList<T>. 
Implements enqueue, dequeue, peek, isEmpty, and size.

Pair.java
A generic key-value pair class (Pair<K, V>) used for storing related data together.

ReportGenerator.java
Generates reports such as:
- Student report (courses + GPA)
- Course report (enrollment count + average grade)
- Major report
- Honor roll report

ArrayListOperationsDemo.java
Demonstrates:
- Array to ArrayList conversion
- ArrayList to Array conversion
- subList behavior
- Sorting with Comparable and Comparator
- Searching (indexOf, contains, binarySearch)

ArrayListVsArrayDemo.java
Compares arrays and ArrayLists in terms of resizing, adding, removing, and performance.

StudentManagementSystemMain.java
Main integration file that demonstrates the entire system with sample data.


How to Compile and Run

Compile:
javac *.java

Run:
java StudentManagementSystemMain


Design Decisions

- I used ArrayList instead of arrays because it automatically resizes.
- I separated logic into manager classes (StudentManager, CourseManager, EnrollmentManager) to follow separation of concerns.
- I implemented equals() and hashCode() in Student to ensure correct duplicate detection.
- I used Comparable in Student so I could sort and use generic findMax().
- I returned copies of ArrayLists instead of returning internal lists to protect the source of truth.
- Enrollment IDs are auto-generated to guarantee uniqueness.


Challenges Encountered

- Managing prerequisites correctly required checking past enrollments and passing grades.
- Understanding bounded generics (e.g., <T extends Number>) and wildcards (? extends, ? super) was challenging at first.
- Avoiding raw types in GenericList required restructuring the class with bounded generics.
- Making sure subList behavior was demonstrated properly since it modifies the original list.

What I Learned About ArrayLists and Generics

- ArrayLists dynamically resize, unlike arrays which are fixed-length.
- ArrayLists allow easier insertion and removal operations.
- Generics provide type safety and prevent ClassCastException at runtime.
- Bounded generics (<T extends ...>) allow restricting types safely.
- Wildcards:
  - ? extends is used for reading
  - ? super is used for writing
- Generic data structures (Stack, Queue, Pair) can be reused with any type.

ArrayList vs Array (Based on My Experience)

Arrays:
- Fixed size
- Slightly faster for direct indexing
- Require manual resizing and copying
- Less flexible

ArrayList:
- Dynamically resizes automatically
- Easier to add/remove elements
- Has built-in methods like contains(), remove(), subList()
- Slight overhead compared to arrays
- Much more convenient for real-world applications

Based on this project, ArrayList is better when the number of elements changes frequently, 
while arrays are better when the size is fixed and performance is critical.
