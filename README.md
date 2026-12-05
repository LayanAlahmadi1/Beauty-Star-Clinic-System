# Beauty Star Clinic System

A Java-based clinic management system designed to organize patient bookings, payments, medical reports, session completion, and daily clinic reports.

## Project Overview

Beauty Star Clinic System is a software application developed to help clinic staff manage daily operations in one organized system instead of relying on manual records and scattered information.

The system supports patients, receptionists, doctors, and clinic managers through four main functions.

## Main Features

### 1. Booking a Session
- View available clinic services.
- Select a doctor based on the chosen service.
- View available appointment times.
- Book a session with the selected doctor.
- Save the session with a Scheduled status.
- Send an SMS booking confirmation.

### 2. Registering Payments
- Register cash and card payments.
- Validate payment amounts.
- Authorize card payments through the bank.
- Update invoice payment status.
- Generate payment receipts.

### 3. Completing a Session
- Record doctor notes.
- Create medical reports.
- Generate invoices.
- Complete a session only when the required medical report and invoice are available.

### 4. Daily Reports
- View daily clinic sessions and payments.
- Summarize completed sessions and payments.
- Export daily reports as PDF files.

## Technologies Used

- **Programming Language:** Java
- **IDE:** Apache NetBeans 23
- **Build Tool:** Apache Maven
- **JDK:** 23
- **Testing Framework:** JUnit 4.13.2

## System Architecture

The project follows a Repository Architecture, where the different modules work with shared clinic data.

The system includes the following main classes:

- Patient
- Receptionist
- Doctor
- ClinicManager
- ClinicService
- Session
- MedicalReport
- Invoice
- Payment
- DailyReport
- SMSService
- Bank

The SMS service and bank are simulated within the application.

## Project Structure

The project includes the main application, twelve system classes, and five test classes.

The test classes are:

- PatientTest
- ReceptionistTest
- DoctorTest
- ClinicManagerTest
- ClinicTestSuite

## How to Run the Project

1. Install JDK 23.
2. Open Apache NetBeans 23.
3. Open the project using its `pom.xml` file.
4. Build the project using Maven.
5. Run the `Main.java` class to execute the application.

## Testing

The system was tested using JUnit 4.13.2.

A total of 20 test cases were executed across the four main functions.

**Test Results:**
- Tests Run: 20
- Failures: 0
- Errors: 0
- Status: All tests passed.

## Output Files

The application generates PDF reports in the `output` folder:

- `daily_report.pdf`
- `test_daily_report.pdf`

## Team Members

| Name | Responsibilities |
|---|---|
| Layan Alahmadi | Booking Functions and Related Tests |
| Lamar Barayan | Payment Functions and Related Tests |
| Rana Alzubaidi | Session Completion, Daily Reports and Related Tests |

All team members also contributed to code integration and report preparation.

## Future Improvements

Possible future improvements include:

- Adding, updating, and searching patient information.
- Integrating a real database.
- Developing a graphical user interface.
- Connecting to a real SMS service.
- Integrating a real payment gateway.
- Expanding test coverage for the remaining system functions.

---

**Beauty Star Clinic System**  
Clinic Management System – Java Lab Project
