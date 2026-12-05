package com.mycompany.beautystarclinic;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({
    PatientTest.class,          // 1. bookSession
    ReceptionistTest.class,     // 2. registerPayment
    DoctorTest.class,           // 3. completeSession
    ClinicManagerTest.class     // 4. viewDailyReport / exportReportAsPDF
})
public class ClinicTestSuite {
}
