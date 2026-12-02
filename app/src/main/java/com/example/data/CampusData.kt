package com.example.data

enum class NoticeCategory(val label: String) {
  ALL("All"),
  ACADEMIC("Academic"),
  EXAMS("Exams"),
  ADMISSIONS("Admissions"),
  CAMPUS("Campus"),
}

enum class CourseStream(val label: String) {
  ALL("All"),
  ENGINEERING("Engineering"),
  PHARMACY("Pharmacy"),
  MANAGEMENT("Management"),
  COMPUTER_APPS("Computer App."),
}

data class NoticeItem(
  val id: String,
  val title: String,
  val summary: String,
  val details: String,
  val date: String,
  val department: String,
  val category: NoticeCategory,
  val isNew: Boolean = false,
)

data class CourseProgram(
  val id: String,
  val code: String,
  val name: String,
  val stream: CourseStream,
  val duration: String,
  val affiliation: String,
  val eligibility: String,
  val highlights: List<String>,
)

data class CampusEvent(
  val id: String,
  val title: String,
  val date: String,
  val time: String,
  val venue: String,
  val organizer: String,
  val description: String,
  val isUpcoming: Boolean = true,
)

data class ContactChannel(
  val id: String,
  val title: String,
  val subtitle: String,
  val phone: String,
  val email: String,
)

object CampusDirectory {
  const val MAIN_PHONE = "+915122770001"
  const val MAIN_PHONE_DISPLAY = "+91 512 277 0001"
  const val ADMISSIONS_EMAIL = "admissions@kgikanpur.in"
  const val CAMPUS_ADDRESS =
    "Krishna Group of Institutions, Gram Amiliha, Tatiyaganj, Mandhana, Kanpur, Uttar Pradesh 209217"
  const val CAMPUS_SHORT_ADDRESS = "Gram Amiliha, Mandhana, Kanpur (U.P.)"
  const val OFFICE_HOURS = "Monday – Saturday · 9:00 AM to 4:30 PM"
  const val WEBSITE_URL = "https://kgikanpur.in"

  val notices: List<NoticeItem> =
    listOf(
      NoticeItem(
        id = "n1",
        title = "Odd Semester Examination Schedule & Admit Card Release",
        summary =
          "Admit cards for B.Tech, B.Pharm, MBA, and Polytechnic odd-semester exams are now available at the Academic Cell.",
        details =
          "Students appearing for the upcoming University Odd Semester Examinations are advised to collect their verified admit cards from their respective departmental coordinators before Friday, 4:00 PM. Carry your valid KGI Kanpur student ID card and no-dues clearance slip.",
        date = "02 Dec 2026",
        department = "Controller of Examinations",
        category = NoticeCategory.EXAMS,
        isNew = true,
      ),
      NoticeItem(
        id = "n2",
        title = "Admissions Open for Academic Session 2027–28",
        summary =
          "Applications invited for B.Tech, Polytechnic Diploma, B.Pharm, D.Pharm, MBA, BBA, and BCA programs.",
        details =
          "Krishna Group of Institutions, Kanpur invites prospective students to apply for the 2027–28 academic session. Merit scholarships are available for top rank holders in JEE Main, CUET, and UPJEE. Visit the Admissions Cell or tap Contact to speak with a counselor.",
        date = "28 Nov 2026",
        department = "Admissions Cell",
        category = NoticeCategory.ADMISSIONS,
        isNew = true,
      ),
      NoticeItem(
        id = "n3",
        title = "Campus Placement Drive — Core & IT Recruiters",
        summary =
          "Pre-placement talk and aptitude screening scheduled for final-year B.Tech, MCA, and MBA students.",
        details =
          "The Training & Placement Cell is hosting a joint campus recruitment drive in the Central Auditorium. Registered final-year students must report in formal dress code with two copies of their updated resume and academic transcripts by 9:15 AM sharp.",
        date = "24 Nov 2026",
        department = "Training & Placement Cell",
        category = NoticeCategory.ACADEMIC,
        isNew = false,
      ),
      NoticeItem(
        id = "n4",
        title = "Central Library Extended Reading Hours During Exams",
        summary =
          "The Central Library and digital e-journal wing will remain open until 8:00 PM on weekdays.",
        details =
          "To support students during examination preparation, the Central Library reading hall and IEEE/DELNET digital terminals will operate extended hours from 8:30 AM to 8:00 PM Monday through Saturday.",
        date = "18 Nov 2026",
        department = "Central Library",
        category = NoticeCategory.CAMPUS,
        isNew = false,
      ),
      NoticeItem(
        id = "n5",
        title = "Workshop on AI & Embedded IoT Systems",
        summary =
          "Two-day hands-on technical workshop organized by the Department of Computer Science & Electronics.",
        details =
          "Students from 2nd and 3rd year B.Tech and BCA can register for the hands-on workshop covering microcontroller interfacing, sensor telemetry, and edge intelligence in Lab Block B.",
        date = "12 Nov 2026",
        department = "CSE & ECE Departments",
        category = NoticeCategory.ACADEMIC,
        isNew = false,
      ),
    )

  val courses: List<CourseProgram> =
    listOf(
      CourseProgram(
        id = "c1",
        code = "B.Tech",
        name = "Bachelor of Technology",
        stream = CourseStream.ENGINEERING,
        duration = "4 Years (8 Semesters)",
        affiliation = "Affiliated to AKTU, Lucknow · Approved by AICTE",
        eligibility = "10+2 with Physics, Chemistry & Mathematics (PCM) as per AKTU norms.",
        highlights =
          listOf(
            "Computer Science & Engineering (CSE)",
            "Artificial Intelligence & Data Science",
            "Mechanical & Civil Engineering",
            "Electronics & Communication Engineering",
          ),
      ),
      CourseProgram(
        id = "c2",
        code = "Diploma",
        name = "Polytechnic Engineering Diploma",
        stream = CourseStream.ENGINEERING,
        duration = "3 Years (6 Semesters)",
        affiliation = "Affiliated to BTEUP, Lucknow · Approved by AICTE",
        eligibility = "10th pass (High School) with Science & Mathematics via JEECUP / Direct.",
        highlights =
          listOf(
            "Civil Engineering",
            "Electrical Engineering",
            "Mechanical Engineering (Production)",
            "Computer Science & Engineering",
          ),
      ),
      CourseProgram(
        id = "c3",
        code = "B.Pharm",
        name = "Bachelor of Pharmacy",
        stream = CourseStream.PHARMACY,
        duration = "4 Years (8 Semesters)",
        affiliation = "Affiliated to AKTU, Lucknow · Approved by PCI",
        eligibility = "10+2 with Physics, Chemistry & Biology/Mathematics (PCB/PCM).",
        highlights =
          listOf(
            "Modern Pharmaceutics & Pharmacology Labs",
            "Medicinal Chemistry & Pharmacognosy",
            "Hospital & Industrial Training Tie-ups",
          ),
      ),
      CourseProgram(
        id = "c4",
        code = "D.Pharm",
        name = "Diploma in Pharmacy",
        stream = CourseStream.PHARMACY,
        duration = "2 Years (Annual)",
        affiliation = "Affiliated to BTEUP, Lucknow · Approved by PCI",
        eligibility = "10+2 with Physics, Chemistry and Biology or Mathematics.",
        highlights =
          listOf(
            "Clinical & Community Pharmacy Practice",
            "Pharmaceutical Chemistry & Dispensing Lab",
          ),
      ),
      CourseProgram(
        id = "c5",
        code = "MBA",
        name = "Master of Business Administration",
        stream = CourseStream.MANAGEMENT,
        duration = "2 Years (4 Semesters)",
        affiliation = "Affiliated to AKTU, Lucknow · Approved by AICTE",
        eligibility = "Graduation in any discipline with minimum 50% aggregate marks.",
        highlights =
          listOf(
            "Finance, Marketing & Human Resources",
            "Operations & Supply Chain Analytics",
            "Case-study pedagogy & corporate internships",
          ),
      ),
      CourseProgram(
        id = "c6",
        code = "BBA",
        name = "Bachelor of Business Administration",
        stream = CourseStream.MANAGEMENT,
        duration = "3 Years (6 Semesters)",
        affiliation = "Affiliated to CSJM University, Kanpur",
        eligibility = "10+2 in any stream from a recognized board.",
        highlights =
          listOf(
            "Business Foundations & Entrepreneurship",
            "Communication & Leadership Labs",
          ),
      ),
      CourseProgram(
        id = "c7",
        code = "BCA",
        name = "Bachelor of Computer Applications",
        stream = CourseStream.COMPUTER_APPS,
        duration = "3 Years (6 Semesters)",
        affiliation = "Affiliated to CSJM University, Kanpur",
        eligibility = "10+2 with Mathematics / Computer Science as per CSJMU guidelines.",
        highlights =
          listOf(
            "Full-Stack Web & Mobile Development",
            "Database Systems, Python & Cloud Basics",
          ),
      ),
    )

  val events: List<CampusEvent> =
    listOf(
      CampusEvent(
        id = "e1",
        title = "KGI TechFest & Project Expo 2026",
        date = "12 Dec 2026",
        time = "10:00 AM – 4:30 PM",
        venue = "Central Auditorium & Innovation Block",
        organizer = "School of Engineering & Technology",
        description =
          "Annual inter-college technical symposium featuring working hardware prototypes, 24-hour coding hackathon, robotics track, and project showcase.",
        isUpcoming = true,
      ),
      CampusEvent(
        id = "e2",
        title = "PharmaCon: National Seminar on Drug Discovery",
        date = "19 Dec 2026",
        time = "9:30 AM – 3:00 PM",
        venue = "Seminar Hall, Pharmacy Wing",
        organizer = "Krishna Institute of Pharmacy & Sciences",
        description =
          "Keynote sessions by pharmaceutical R&D leaders, poster presentations, and formulation innovation showcase for B.Pharm and D.Pharm students.",
        isUpcoming = true,
      ),
      CampusEvent(
        id = "e3",
        title = "Annual Sports Meet — Khel Mahotsav",
        date = "22 Jan 2027",
        time = "8:30 AM – 5:00 PM",
        venue = "KGI Main Sports Ground",
        organizer = "Student Welfare & Sports Committee",
        description =
          "Inter-departmental athletics, cricket, volleyball, badminton, and relay championships across all KGI Kanpur campuses.",
        isUpcoming = true,
      ),
      CampusEvent(
        id = "e4",
        title = "Management Conclave & Startup Pitch Day",
        date = "06 Feb 2027",
        time = "11:00 AM – 3:30 PM",
        venue = "Management Conference Hall",
        organizer = "Department of Management Studies",
        description =
          "MBA and BBA student teams pitch business plans to regional founders, alumni mentors, and industry panelists.",
        isUpcoming = true,
      ),
    )

  val contacts: List<ContactChannel> =
    listOf(
      ContactChannel(
        id = "ct1",
        title = "Admissions & Counseling Cell",
        subtitle = "New admissions, eligibility, scholarships & campus tours",
        phone = "+915122770001",
        email = "admissions@kgikanpur.in",
      ),
      ContactChannel(
        id = "ct2",
        title = "Academic & Exam Registrar",
        subtitle = "Enrollment, admit cards, transcripts & verification",
        phone = "+915122770002",
        email = "registrar@kgikanpur.in",
      ),
      ContactChannel(
        id = "ct3",
        title = "Training & Placement Cell",
        subtitle = "Campus recruitment, corporate tie-ups & internships",
        phone = "+915122770003",
        email = "placements@kgikanpur.in",
      ),
    )
}
