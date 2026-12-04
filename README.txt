PHISH GUARD - JAVA OOP II PROJECT
=================================

WHAT IT IS
----------
A command-line cybersecurity awareness and rule-based threat screening prototype.
It analyses links, SMS messages and emails for programmed warning signs, stores
submitted evidence, tracks cases, provides social-engineering scenarios and quizzes,
and generates a basic administrator report.

REQUIREMENTS
------------
- Java JDK 8 or later
- Command Prompt / Terminal
- No web server, database server, or external library is required.

HOW TO RUN (WINDOWS)
--------------------
1. Extract the PHISH_GUARD folder.
2. Open Command Prompt.
3. Change directory into the extracted folder:
      cd path\to\PHISH_GUARD
4. Compile:
      javac *.java
5. Run:
      java Main

FIRST ADMIN LOGIN
-----------------
Username: admin
Password: Admin@123

The application creates this demonstration administrator on first run.
For a classroom prototype, do not reuse this password elsewhere.

IMPORTANT FEATURES
------------------
- Register as a normal user or investigator.
- Admin can view registered users and reports.
- Analyse links, SMS and emails using simple programmed rules.
- Submit an analysis as evidence; a case is automatically created.
- Investigators and admins can review cases and update statuses.
- Run social-engineering simulations and quizzes.
- Data is saved in the data folder as text files.

HOW TO ENTER MULTILINE CONTENT
------------------------------
When prompted to paste a message or email, enter its text. When finished,
type END on a new line and press Enter.

EXAMPLE TESTS
-------------
Suspicious example URL:
  http://mpesa-reward.example.com

More neutral example URL:
  https://www.safaricom.co.ke/

Suspicious SMS:
  Congratulations! You have won KSh 50,000. Click here to claim your reward.
  Never share your PIN or OTP.

Suspicious email:
  Dear customer, your account suspended. Verify your identity immediately.
  Click here and enter your password.

OOP II CONCEPTS DEMONSTRATED
----------------------------
1. Classes and objects:
   User, Evidence, CaseFile, Scenario, Question and detector classes.

2. Encapsulation:
   Private attributes with public getters and controlled update methods.

3. Inheritance:
   Admin, Investigator and NormalUser extend the abstract User class.

4. Abstraction:
   User and ThreatDetector are abstract classes.

5. Polymorphism:
   ThreatDetector references can hold LinkDetector, SmsDetector or EmailDetector
   objects. Each provides its own overridden analyze() implementation.

6. Method overriding:
   The user subclasses override getDashboardMessage(); detector subclasses
   override analyze().

7. Method overloading:
   LinkDetector has analyze(String) and analyze(String, boolean).

8. Constructors:
   Classes use constructors, including overloaded CaseFile constructors.

9. Static and final:
   Shared constants and utility methods are declared static/final where suitable.

10. Arrays:
    Quiz questions, scenario lists and option lists use arrays.

11. Loops:
    Menus, validation, question lists, file records and findings use loops.

12. Decision making:
    if/else and switch statements control menus, validation and risk classification.

13. Methods:
    Responsibilities are separated into methods across classes.

14. Scanner:
    Scanner reads user input from the command line.

15. File handling:
    Users, evidence, cases and quiz scores are persisted in text files.

LIMITATIONS AND RESPONSIBLE USE
-------------------------------
- The detection engine uses local keyword and URL-structure rules.
- It does not prove that a website is safe or malicious.
- It does not currently contact Google Safe Browsing, VirusTotal, banks, M-Pesa,
  or any live threat-intelligence service.
- HTTPS does not guarantee that a site is genuine; HTTP alone does not prove fraud.
- example.com is reserved for examples and demonstrations.
- Never enter real passwords, PINs, OTPs or private customer information.
- This is an educational project, not a professional forensic or antivirus product.

GROUP WORK SUGGESTION
---------------------
Member 1: User classes, registration and login.
Member 2: ThreatDetector, LinkDetector and risk scoring.
Member 3: SMS and email detection.
Member 4: EvidenceVault, Evidence, CaseFile and investigations.
Member 5: Simulations, quiz, reports, integration and testing.

All members should understand the full application and be able to explain how
their module connects to the other classes.
