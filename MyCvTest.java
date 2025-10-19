package com.karthick.cv;

import org.testng.annotations.*;
import static org.assertj.core.api.Assertions.assertThat;

public class MyCvTest {

    private MyCv cv;

    @BeforeClass
    public void setupCv() {
        cv = new MyCv(
                "Karthick S",
                22,
                "Chennai, India",
                "karthick.dev@example.com",
                "B.E Computer Science and Engineering",
                "Java, HTML, CSS, SQL, Power BI, Machine Learning",
                "Internship in Web Development and Data Analytics"
        );
    }

    @Test
    public void printCv() {
        System.out.println("==================================");
        System.out.println("💼 My CV Details 💼");
        System.out.println("==================================");
        System.out.println("👤 Name: " + cv.getName());
        System.out.println("🎂 Age: " + cv.getAge());
        System.out.println("📍 Address: " + cv.getAddress());
        System.out.println("✉️ Email: " + cv.getEmail());
        System.out.println("🎓 Qualification: " + cv.getQualification());
        System.out.println("💡 Skills: " + cv.getSkills());
        System.out.println("🧑‍💻 Experience: " + cv.getExperience());


        System.out.println("==================================");
    }

    @AfterClass
    public void validateCvFields() {
        assertThat(cv.getName()).isNotEmpty();
        assertThat(cv.getAge()).isGreaterThan(0);
        assertThat(cv.getAddress()).isNotEmpty();
        assertThat(cv.getEmail()).contains("@");
        assertThat(cv.getQualification()).isNotEmpty();
        assertThat(cv.getSkills()).isNotEmpty();
        assertThat(cv.getExperience()).isNotEmpty();
        System.out.println("✅ All CV fields validated successfully!");
    }
}
