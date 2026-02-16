import java.util.*;

public class CollegeData {

    // Department -> Year -> Division -> Roll -> Student
    public static Map<String, Map<Integer, Map<String, Map<Integer, Student>>>> getCollege() {

        Map<String, Map<Integer, Map<String, Map<Integer, Student>>>> college = new HashMap<>();

        college.put("Computer", createComputerDept());
        college.put("Civil", createCivilDept());
        college.put("Mechanical", createMechanicalDept());
        college.put("ENTC", createENTCDept());
        college.put("Electrical", createElectricalDept());
        college.put("AIDS", createAIDSDept());

        return college;
    }

    // ================= COMPUTER =================
    private static Map<Integer, Map<String, Map<Integer, Student>>> createComputerDept() {

        Map<Integer, Map<String, Map<Integer, Student>>> dept = new HashMap<>();

        // ========== Year 1 computer department ==========

        Map<String, Map<Integer, Student>> year1 = new HashMap<>();

        Map<Integer, Student> divy1A = new HashMap<>();
        divy1A.put(1,  new Student(1,  "Om",       "Computer", 1, "A", 9000000001L, "om@gmail.com"));
        divy1A.put(2,  new Student(2,  "Pratham",  "Computer", 1, "A", 9000000002L, "pratham@gmail.com"));
        divy1A.put(3,  new Student(3,  "Sneha",    "Computer", 1, "A", 9000000003L, "sneha@gmail.com"));
        divy1A.put(4,  new Student(4,  "Rahul",    "Computer", 1, "A", 9000000004L, "rahul@gmail.com"));
        divy1A.put(5,  new Student(5,  "Neha",     "Computer", 1, "A", 9000000005L, "neha@gmail.com"));
        divy1A.put(6,  new Student(6,  "Amit",     "Computer", 1, "A", 9000000006L, "amit@gmail.com"));
        divy1A.put(7,  new Student(7,  "Pooja",    "Computer", 1, "A", 9000000007L, "pooja@gmail.com"));
        divy1A.put(8,  new Student(8,  "Rohit",    "Computer", 1, "A", 9000000008L, "rohit@gmail.com"));
        divy1A.put(9,  new Student(9,  "Kajal",    "Computer", 1, "A", 9000000009L, "kajal@gmail.com"));
        divy1A.put(10, new Student(10, "Sanket",   "Computer", 1, "A", 9000000010L, "sanket@gmail.com"));
        divy1A.put(11, new Student(11, "Anjali",   "Computer", 1, "A", 9000000011L, "anjali@gmail.com"));
        divy1A.put(12, new Student(12, "Vishal",   "Computer", 1, "A", 9000000012L, "vishal@gmail.com"));
        divy1A.put(13, new Student(13, "Riya",     "Computer", 1, "A", 9000000013L, "riya@gmail.com"));
        divy1A.put(14, new Student(14, "Akash",    "Computer", 1, "A", 9000000014L, "akash@gmail.com"));
        divy1A.put(15, new Student(15, "Shruti",   "Computer", 1, "A", 9000000015L, "shruti@gmail.com"));
        divy1A.put(16, new Student(16, "Kunal",    "Computer", 1, "A", 9000000016L, "kunal@gmail.com"));
        divy1A.put(17, new Student(17, "Sakshi",   "Computer", 1, "A", 9000000017L, "sakshi@gmail.com"));
        divy1A.put(18, new Student(18, "Nikhil",   "Computer", 1, "A", 9000000018L, "nikhil@gmail.com"));
        divy1A.put(19, new Student(19, "Aishwarya","Computer", 1, "A", 9000000019L, "aishwarya@gmail.com"));
        divy1A.put(20, new Student(20, "Swapnil",  "Computer", 1, "A", 9000000020L, "swapnil@gmail.com"));
        divy1A.put(21, new Student(21, "Komal",    "Computer", 1, "A", 9000000021L, "komal@gmail.com"));
        divy1A.put(22, new Student(22, "Aditya",   "Computer", 1, "A", 9000000022L, "aditya@gmail.com"));
        divy1A.put(23, new Student(23, "Payal",    "Computer", 1, "A", 9000000023L, "payal@gmail.com"));
        divy1A.put(24, new Student(24, "Saurabh",  "Computer", 1, "A", 9000000024L, "saurabh@gmail.com"));
        divy1A.put(25, new Student(25, "Mayuri",   "Computer", 1, "A", 9000000025L, "mayuri@gmail.com"));
        divy1A.put(26, new Student(26, "Yash",     "Computer", 1, "A", 9000000026L, "yash@gmail.com"));
        divy1A.put(27, new Student(27, "Tanvi",    "Computer", 1, "A", 9000000027L, "tanvi@gmail.com"));
        divy1A.put(28, new Student(28, "Harsh",    "Computer", 1, "A", 9000000028L, "harsh@gmail.com"));
        divy1A.put(29, new Student(29, "Isha",     "Computer", 1, "A", 9000000029L, "isha@gmail.com"));
        divy1A.put(30, new Student(30, "Manish",   "Computer", 1, "A", 9000000030L, "manish@gmail.com"));

        
        
        Map<Integer, Student> divy1B = new HashMap<>();
        divy1B.put(1,  new Student(1,  "Sneha",     "Computer", 1, "B", 9000000101L, "sneha.b@gmail.com"));
        divy1B.put(2,  new Student(2,  "Neha",      "Computer", 1, "B", 9000000102L, "neha.b@gmail.com"));
        divy1B.put(3,  new Student(3,  "Rohan",     "Computer", 1, "B", 9000000103L, "rohan.b@gmail.com"));
        divy1B.put(4,  new Student(4,  "Pallavi",   "Computer", 1, "B", 9000000104L, "pallavi.b@gmail.com"));
        divy1B.put(5,  new Student(5,  "Aditya",    "Computer", 1, "B", 9000000105L, "aditya.b@gmail.com"));
        divy1B.put(6,  new Student(6,  "Kiran",     "Computer", 1, "B", 9000000106L, "kiran.b@gmail.com"));
        divy1B.put(7,  new Student(7,  "Megha",     "Computer", 1, "B", 9000000107L, "megha.b@gmail.com"));
        divy1B.put(8,  new Student(8,  "Siddhesh",  "Computer", 1, "B", 9000000108L, "siddhesh.b@gmail.com"));
        divy1B.put(9,  new Student(9,  "Vaishnavi", "Computer", 1, "B", 9000000109L, "vaishnavi.b@gmail.com"));
        divy1B.put(10, new Student(10, "Atharva",   "Computer", 1, "B", 9000000110L, "atharva.b@gmail.com"));
        divy1B.put(11, new Student(11, "Priya",     "Computer", 1, "B", 9000000111L, "priya.b@gmail.com"));
        divy1B.put(12, new Student(12, "Aniket",    "Computer", 1, "B", 9000000112L, "aniket.b@gmail.com"));
        divy1B.put(13, new Student(13, "Rutuja",    "Computer", 1, "B", 9000000113L, "rutuja.b@gmail.com"));
        divy1B.put(14, new Student(14, "Abhishek",  "Computer", 1, "B", 9000000114L, "abhishek.b@gmail.com"));
        divy1B.put(15, new Student(15, "Shreya",    "Computer", 1, "B", 9000000115L, "shreya.b@gmail.com"));
        divy1B.put(16, new Student(16, "Nitin",     "Computer", 1, "B", 9000000116L, "nitin.b@gmail.com"));
        divy1B.put(17, new Student(17, "Sonali",    "Computer", 1, "B", 9000000117L, "sonali.b@gmail.com"));
        divy1B.put(18, new Student(18, "Tejas",     "Computer", 1, "B", 9000000118L, "tejas.b@gmail.com"));
        divy1B.put(19, new Student(19, "Bhavana",   "Computer", 1, "B", 9000000119L, "bhavana.b@gmail.com"));
        divy1B.put(20, new Student(20, "Onkar",     "Computer", 1, "B", 9000000120L, "onkar.b@gmail.com"));
        divy1B.put(21, new Student(21, "Pooja",     "Computer", 1, "B", 9000000121L, "pooja.b@gmail.com"));
        divy1B.put(22, new Student(22, "Suyash",    "Computer", 1, "B", 9000000122L, "suyash.b@gmail.com"));
        divy1B.put(23, new Student(23, "Ishwari",   "Computer", 1, "B", 9000000123L, "ishwari.b@gmail.com"));
        divy1B.put(24, new Student(24, "Pratik",    "Computer", 1, "B", 9000000124L, "pratik.b@gmail.com"));
        divy1B.put(25, new Student(25, "Aarti",     "Computer", 1, "B", 9000000125L, "aarti.b@gmail.com"));
        divy1B.put(26, new Student(26, "Gaurav",    "Computer", 1, "B", 9000000126L, "gaurav.b@gmail.com"));
        divy1B.put(27, new Student(27, "Kalyani",   "Computer", 1, "B", 9000000127L, "kalyani.b@gmail.com"));
        divy1B.put(28, new Student(28, "Sameer",    "Computer", 1, "B", 9000000128L, "sameer.b@gmail.com"));
        divy1B.put(29, new Student(29, "Dipali",    "Computer", 1, "B", 9000000129L, "dipali.b@gmail.com"));
        divy1B.put(30, new Student(30, "Mahesh",    "Computer", 1, "B", 9000000130L, "mahesh.b@gmail.com"));

        year1.put("A", divy1A);
        year1.put("B", divy1B);

        dept.put(1, year1);

        // ========== Year 2 computer department ==========

        Map<String, Map<Integer, Student>> year2 = new HashMap<>();

        Map<Integer, Student> divy2A = new HashMap<>();
        divy2A.put(1,  new Student(1,  "Kishor",    "Computer", 2, "A", 9000000201L, "kishor@gmail.com"));
        divy2A.put(2,  new Student(2,  "Paresh",    "Computer", 2, "A", 9000000202L, "paresh@gmail.com"));
        divy2A.put(3,  new Student(3,  "Ramesh",    "Computer", 2, "A", 9000000203L, "ramesh@gmail.com"));
        divy2A.put(4,  new Student(4,  "Sunita",    "Computer", 2, "A", 9000000204L, "sunita@gmail.com"));
        divy2A.put(5,  new Student(5,  "Mahesh",    "Computer", 2, "A", 9000000205L, "mahesh@gmail.com"));
        divy2A.put(6,  new Student(6,  "Kavita",    "Computer", 2, "A", 9000000206L, "kavita@gmail.com"));
        divy2A.put(7,  new Student(7,  "Suresh",    "Computer", 2, "A", 9000000207L, "suresh@gmail.com"));
        divy2A.put(8,  new Student(8,  "Pooja",     "Computer", 2, "A", 9000000208L, "pooja@gmail.com"));
        divy2A.put(9,  new Student(9,  "Anil",      "Computer", 2, "A", 9000000209L, "anil@gmail.com"));
        divy2A.put(10, new Student(10, "Neelam",    "Computer", 2, "A", 9000000210L, "neelam@gmail.com"));
        divy2A.put(11, new Student(11, "Vikas",     "Computer", 2, "A", 9000000211L, "vikas@gmail.com"));
        divy2A.put(12, new Student(12, "Rekha",     "Computer", 2, "A", 9000000212L, "rekha@gmail.com"));
        divy2A.put(13, new Student(13, "Sanjay",    "Computer", 2, "A", 9000000213L, "sanjay@gmail.com"));
        divy2A.put(14, new Student(14, "Meena",     "Computer", 2, "A", 9000000214L, "meena@gmail.com"));
        divy2A.put(15, new Student(15, "Deepak",    "Computer", 2, "A", 9000000215L, "deepak@gmail.com"));
        divy2A.put(16, new Student(16, "Shilpa",    "Computer", 2, "A", 9000000216L, "shilpa@gmail.com"));
        divy2A.put(17, new Student(17, "Rajesh",    "Computer", 2, "A", 9000000217L, "rajesh@gmail.com"));
        divy2A.put(18, new Student(18, "Madhuri",   "Computer", 2, "A", 9000000218L, "madhuri@gmail.com"));
        divy2A.put(19, new Student(19, "Prakash",   "Computer", 2, "A", 9000000219L, "prakash@gmail.com"));
        divy2A.put(20, new Student(20, "Aarti",     "Computer", 2, "A", 9000000220L, "aarti@gmail.com"));
        divy2A.put(21, new Student(21, "Nilesh",    "Computer", 2, "A", 9000000221L, "nilesh@gmail.com"));
        divy2A.put(22, new Student(22, "Sonal",     "Computer", 2, "A", 9000000222L, "sonal@gmail.com"));
        divy2A.put(23, new Student(23, "Ashok",     "Computer", 2, "A", 9000000223L, "ashok@gmail.com"));
        divy2A.put(24, new Student(24, "Priyanka",  "Computer", 2, "A", 9000000224L, "priyanka@gmail.com"));
        divy2A.put(25, new Student(25, "Ganesh",    "Computer", 2, "A", 9000000225L, "ganesh@gmail.com"));
        divy2A.put(26, new Student(26, "Bhavana",   "Computer", 2, "A", 9000000226L, "bhavana@gmail.com"));
        divy2A.put(27, new Student(27, "Amol",      "Computer", 2, "A", 9000000227L, "amol@gmail.com"));
        divy2A.put(28, new Student(28, "Rupali",    "Computer", 2, "A", 9000000228L, "rupali@gmail.com"));
        divy2A.put(29, new Student(29, "Umesh",     "Computer", 2, "A", 9000000229L, "umesh@gmail.com"));
        divy2A.put(30, new Student(30, "Sheetal",   "Computer", 2, "A", 9000000230L, "sheetal@gmail.com"));

        
        Map<Integer, Student> divy2B = new HashMap<>();
        divy2B.put(1,  new Student(1,  "Sneha",     "Computer", 2, "B", 9000000301L, "sneha.b@gmail.com"));
        divy2B.put(2,  new Student(2,  "Neha",      "Computer", 2, "B", 9000000302L, "neha.b@gmail.com"));
        divy2B.put(3,  new Student(3,  "Rohan",     "Computer", 2, "B", 9000000303L, "rohan.b@gmail.com"));
        divy2B.put(4,  new Student(4,  "Pallavi",   "Computer", 2, "B", 9000000304L, "pallavi.b@gmail.com"));
        divy2B.put(5,  new Student(5,  "Aditya",    "Computer", 2, "B", 9000000305L, "aditya.b@gmail.com"));
        divy2B.put(6,  new Student(6,  "Kiran",     "Computer", 2, "B", 9000000306L, "kiran.b@gmail.com"));
        divy2B.put(7,  new Student(7,  "Megha",     "Computer", 2, "B", 9000000307L, "megha.b@gmail.com"));
        divy2B.put(8,  new Student(8,  "Siddhesh",  "Computer", 2, "B", 9000000308L, "siddhesh.b@gmail.com"));
        divy2B.put(9,  new Student(9,  "Vaishnavi", "Computer", 2, "B", 9000000309L, "vaishnavi.b@gmail.com"));
        divy2B.put(10, new Student(10, "Atharva",   "Computer", 2, "B", 9000000310L, "atharva.b@gmail.com"));
        divy2B.put(11, new Student(11, "Priya",     "Computer", 2, "B", 9000000311L, "priya.b@gmail.com"));
        divy2B.put(12, new Student(12, "Aniket",    "Computer", 2, "B", 9000000312L, "aniket.b@gmail.com"));
        divy2B.put(13, new Student(13, "Rutuja",    "Computer", 2, "B", 9000000313L, "rutuja.b@gmail.com"));
        divy2B.put(14, new Student(14, "Abhishek",  "Computer", 2, "B", 9000000314L, "abhishek.b@gmail.com"));
        divy2B.put(15, new Student(15, "Shreya",    "Computer", 2, "B", 9000000315L, "shreya.b@gmail.com"));
        divy2B.put(16, new Student(16, "Nitin",     "Computer", 2, "B", 9000000316L, "nitin.b@gmail.com"));
        divy2B.put(17, new Student(17, "Sonali",    "Computer", 2, "B", 9000000317L, "sonali.b@gmail.com"));
        divy2B.put(18, new Student(18, "Tejas",     "Computer", 2, "B", 9000000318L, "tejas.b@gmail.com"));
        divy2B.put(19, new Student(19, "Bhavana",   "Computer", 2, "B", 9000000319L, "bhavana.b@gmail.com"));
        divy2B.put(20, new Student(20, "Onkar",     "Computer", 2, "B", 9000000320L, "onkar.b@gmail.com")); 
        divy2B.put(21, new Student(21, "Pooja",     "Computer", 2, "B", 9000000321L, "pooja.b@gmail.com"));
        divy2B.put(22, new Student(22, "Suyash",    "Computer", 2, "B", 9000000322L, "suyash.b@gmail.com"));
        divy2B.put(23, new Student(23, "Ishwari",   "Computer", 2, "B", 9000000323L, "ishwari.b@gmail.com"));
        divy2B.put(24, new Student(24, "Pratik",    "Computer", 2, "B", 9000000324L, "pratik.b@gmail.com"));
        divy2B.put(25, new Student(25, "Aarti",     "Computer", 2, "B", 9000000325L, "aarti.b@gmail.com"));
        divy2B.put(26, new Student(26, "Gaurav",    "Computer", 2, "B", 9000000326L, "gaurav.b@gmail.com"));
        divy2B.put(27, new Student(27, "Kalyani",   "Computer", 2, "B", 9000000327L, "kalyani.b@gmail.com"));
        divy2B.put(28, new Student(28, "Sameer",    "Computer", 2, "B", 9000000328L, "sameer.b@gmail.com"));
        divy2B.put(29, new Student(29, "Dipali",    "Computer", 2, "B", 9000000329L, "dipali.b@gmail.com"));
        divy2B.put(30, new Student(30, "Mahesh",    "Computer", 2, "B", 9000000330L, "mahesh.b@gmail.com"));

        year2.put("A", divy2A);
        year2.put("B", divy2B);

        dept.put(2, year2);


       // ========== Year 3 computer department ==========

        Map<String, Map<Integer, Student>> year3 = new HashMap<>();

        Map<Integer, Student> divy3A = new HashMap<>();
        divy3A.put(1,  new Student(1,  "Kishor",    "Computer", 3, "A", 9000000401L, "kishor@gmail.com"));
        divy3A.put(2,  new Student(2,  "Paresh",    "Computer", 3, "A", 9000000402L, "paresh@gmail.com"));
        divy3A.put(3,  new Student(3,  "Ramesh",    "Computer", 3, "A", 9000000403L, "ramesh@gmail.com"));
        divy3A.put(4,  new Student(4,  "Sunita",    "Computer", 3, "A", 9000000404L, "sunita@gmail.com"));
        divy3A.put(5,  new Student(5,  "Mahesh",    "Computer", 3, "A", 9000000405L, "mahesh@gmail.com"));
        divy3A.put(6,  new Student(6,  "Kavita",    "Computer", 3, "A", 9000000406L, "kavita@gmail.com"));
        divy3A.put(7,  new Student(7,  "Suresh",    "Computer", 3, "A", 9000000407L, "suresh@gmail.com"));
        divy3A.put(8,  new Student(8,  "Pooja",     "Computer", 3, "A", 9000000408L, "pooja@gmail.com"));
        divy3A.put(9,  new Student(9,  "Anil",      "Computer", 3, "A", 9000000409L, "anil@gmail.com"));
        divy3A.put(10, new Student(10, "Neelam",    "Computer", 3, "A", 9000000410L, "neelam@gmail.com"));
        divy3A.put(11, new Student(11, "Vikas",     "Computer", 3, "A", 9000000411L, "vikas@gmail.com"));
        divy3A.put(12, new Student(12, "Rekha",     "Computer", 3, "A", 9000000412L, "rekha@gmail.com"));
        divy3A.put(13, new Student(13, "Sanjay",    "Computer", 3, "A", 9000000413L, "sanjay@gmail.com"));
        divy3A.put(14, new Student(14, "Meena",     "Computer", 3, "A", 9000000414L, "meena@gmail.com"));
        divy3A.put(15, new Student(15, "Deepak",    "Computer", 3, "A", 9000000415L, "deepak@gmail.com"));
        divy3A.put(16, new Student(16, "Shilpa",    "Computer", 3, "A", 9000000416L, "shilpa@gmail.com"));
        divy3A.put(17, new Student(17, "Rajesh",    "Computer", 3, "A", 9000000417L, "rajesh@gmail.com"));
        divy3A.put(18, new Student(18, "Madhuri",   "Computer", 3, "A", 9000000418L, "madhuri@gmail.com"));
        divy3A.put(19, new Student(19, "Prakash",   "Computer", 3, "A", 9000000419L, "prakash@gmail.com"));
        divy3A.put(20, new Student(20, "Aarti",     "Computer", 3, "A", 9000000420L, "aarti@gmail.com"));
        divy3A.put(21, new Student(21, "Nilesh",    "Computer", 3, "A", 9000000421L, "nilesh@gmail.com"));
        divy3A.put(22, new Student(22, "Sonal",     "Computer", 3, "A", 9000000422L, "sonal@gmail.com"));
        divy3A.put(23, new Student(23, "Ashok",     "Computer", 3, "A", 9000000423L, "ashok@gmail.com"));
        divy3A.put(24, new Student(24, "Priyanka",  "Computer", 3, "A", 9000000424L, "priyanka@gmail.com"));
        divy3A.put(25, new Student(25, "Ganesh",    "Computer", 3, "A", 9000000425L, "ganesh@gmail.com"));
        divy3A.put(26, new Student(26, "Bhavana",   "Computer", 3, "A", 9000000426L, "bhavana@gmail.com"));
        divy3A.put(27, new Student(27, "Amol",      "Computer", 3, "A", 9000000427L, "amol@gmail.com"));
        divy3A.put(28, new Student(28, "Rupali",    "Computer", 3, "A", 9000000428L, "rupali@gmail.com"));
        divy3A.put(29, new Student(29, "Umesh",     "Computer", 3, "A", 9000000429L, "umesh@gmail.com"));
        divy3A.put(30, new Student(30, "Sheetal",   "Computer", 3, "A", 9000000430L, "sheetal@gmail.com"));

        Map<Integer, Student> divy3B = new HashMap<>();
        divy3B.put(1,  new Student(1,  "Sneha",     "Computer", 3, "B", 9000000501L, "sneha.b@gmail.com"));
        divy3B.put(2,  new Student(2,  "Neha",      "Computer", 3, "B", 9000000502L, "neha.b@gmail.com"));
        divy3B.put(3,  new Student(3,  "Rohan",     "Computer", 3, "B", 9000000503L, "rohan.b@gmail.com"));
        divy3B.put(4,  new Student(4,  "Pallavi",   "Computer", 3, "B", 9000000504L, "pallavi.b@gmail.com"));
        divy3B.put(5,  new Student(5,  "Aditya",    "Computer", 3, "B", 9000000505L, "aditya.b@gmail.com"));
        divy3B.put(6,  new Student(6,  "Kiran",     "Computer", 3, "B", 9000000506L, "kiran.b@gmail.com"));
        divy3B.put(7,  new Student(7,  "Megha",     "Computer", 3, "B", 9000000507L, "megha.b@gmail.com"));
        divy3B.put(8,  new Student(8,  "Siddhesh",  "Computer", 3, "B", 9000000508L, "siddhesh.b@gmail.com"));
        divy3B.put(9,  new Student(9,  "Vaishnavi", "Computer", 3, "B", 9000000509L, "vaishnavi.b@gmail.com"));
        divy3B.put(10, new Student(10, "Atharva",   "Computer", 3, "B", 9000000510L, "atharva.b@gmail.com"));
        divy3B.put(11, new Student(11, "Priya",     "Computer", 3, "B", 9000000511L, "priya.b@gmail.com"));
        divy3B.put(12, new Student(12, "Aniket",    "Computer", 3, "B", 9000000512L, "aniket.b@gmail.com"));
        divy3B.put(13, new Student(13, "Rutuja",    "Computer", 3, "B", 9000000513L, "rutuja.b@gmail.com"));
        divy3B.put(14, new Student(14, "Abhishek",  "Computer", 3, "B", 9000000514L, "abhishek.b@gmail.com"));
        divy3B.put(15, new Student(15, "Shreya",    "Computer", 3, "B", 9000000515L, "shreya.b@gmail.com"));
        divy3B.put(16, new Student(16, "Nitin",     "Computer", 3, "B", 9000000516L, "nitin.b@gmail.com"));
        divy3B.put(17, new Student(17, "Sonali",    "Computer", 3, "B", 9000000517L, "sonali.b@gmail.com"));
        divy3B.put(18, new Student(18, "Tejas",     "Computer", 3, "B", 9000000518L, "tejas.b@gmail.com"));
        divy3B.put(19, new Student(19, "Bhavana",   "Computer", 3, "B", 9000000519L, "bhavana.b@gmail.com"));
        divy3B.put(20, new Student(20, "Onkar",     "Computer", 3, "B", 9000000520L, "onkar.b@gmail.com"));
        divy3B.put(21, new Student(21, "Pooja",     "Computer", 3, "B", 9000000521L, "pooja.b@gmail.com"));
        divy3B.put(22, new Student(22, "Suyash",    "Computer", 3, "B", 9000000522L, "suyash.b@gmail.com"));
        divy3B.put(23, new Student(23, "Ishwari",   "Computer", 3, "B", 9000000523L, "ishwari.b@gmail.com"));
        divy3B.put(24, new Student(24, "Pratik",    "Computer", 3, "B", 9000000524L, "pratik.b@gmail.com"));
        divy3B.put(25, new Student(25, "Aarti",     "Computer", 3, "B", 9000000525L, "aarti.b@gmail.com"));
        divy3B.put(26, new Student(26, "Gaurav",    "Computer", 3, "B", 9000000526L, "gaurav.b@gmail.com"));
        divy3B.put(27, new Student(27, "Kalyani",   "Computer", 3, "B", 9000000527L, "kalyani.b@gmail.com"));
        divy3B.put(28, new Student(28, "Sameer",    "Computer", 3, "B", 9000000528L, "sameer.b@gmail.com"));
        divy3B.put(29, new Student(29, "Dipali",    "Computer", 3, "B", 9000000529L, "dipali.b@gmail.com"));
        divy3B.put(30, new Student(30, "Mahesh",    "Computer", 3, "B", 9000000530L, "mahesh.b@gmail.com"));

        year3.put("A", divy3A);
        year3.put("B", divy3B);

        dept.put(3, year3);



        // ========== Year 4 computer department ==========

        Map<String, Map<Integer, Student>> year4 = new HashMap<>();
        
        Map<Integer, Student> divy4A = new HashMap<>();
        divy4A.put(1,  new Student(1,  "Kishor",    "Computer", 4, "A", 9000000601L, "kishor@gmail.com"));
        divy4A.put(2,  new Student(2,  "Paresh",    "Computer", 4, "A", 9000000602L, "paresh@gmail.com"));
        divy4A.put(3,  new Student(3,  "Suresh",    "Computer", 4, "A", 9000000603L, "suresh@gmail.com"));
        divy4A.put(4,  new Student(4,  "Piyush",    "Computer", 4, "A", 9000000604L, "piyush@gmail.com"));
        divy4A.put(5,  new Student(5,  "Rohit",     "Computer", 4, "A", 9000000605L, "rohit@gmail.com"));
        divy4A.put(6,  new Student(6,  "Amit",      "Computer", 4, "A", 9000000606L, "amit@gmail.com"));
        divy4A.put(7,  new Student(7,  "Nikhil",    "Computer", 4, "A", 9000000607L, "nikhil@gmail.com"));
        divy4A.put(8,  new Student(8,  "Swapnil",   "Computer", 4, "A", 9000000608L, "swapnil@gmail.com"));
        divy4A.put(9,  new Student(9,  "Akash",     "Computer", 4, "A", 9000000609L, "akash@gmail.com"));
        divy4A.put(10, new Student(10, "Sanket",    "Computer", 4, "A", 9000000610L, "sanket@gmail.com"));
        divy4A.put(11, new Student(11, "Sneha",     "Computer", 4, "A", 9000000611L, "sneha@gmail.com"));
        divy4A.put(12, new Student(12, "Neha",      "Computer", 4, "A", 9000000612L, "neha@gmail.com"));
        divy4A.put(13, new Student(13, "Pooja",     "Computer", 4, "A", 9000000613L, "pooja@gmail.com"));
        divy4A.put(14, new Student(14, "Riya",      "Computer", 4, "A", 9000000614L, "riya@gmail.com"));
        divy4A.put(15, new Student(15, "Shruti",    "Computer", 4, "A", 9000000615L, "shruti@gmail.com"));
        divy4A.put(16, new Student(16, "Kajal",     "Computer", 4, "A", 9000000616L, "kajal@gmail.com"));
        divy4A.put(17, new Student(17, "Anjali",    "Computer", 4, "A", 9000000617L, "anjali@gmail.com"));
        divy4A.put(18, new Student(18, "Vaishnavi", "Computer", 4, "A", 9000000618L, "vaishnavi@gmail.com"));
        divy4A.put(19, new Student(19, "Aishwarya","Computer", 4, "A", 9000000619L, "aishwarya@gmail.com"));
        divy4A.put(20, new Student(20, "Tanvi",     "Computer", 4, "A", 9000000620L, "tanvi@gmail.com"));
        divy4A.put(21, new Student(21, "Komal",     "Computer", 4, "A", 9000000621L, "komal@gmail.com"));
        divy4A.put(22, new Student(22, "Mayuri",    "Computer", 4, "A", 9000000622L, "mayuri@gmail.com"));
        divy4A.put(23, new Student(23, "Isha",      "Computer", 4, "A", 9000000623L, "isha@gmail.com"));
        divy4A.put(24, new Student(24, "Sonali",    "Computer", 4, "A", 9000000624L, "sonali@gmail.com"));
        divy4A.put(25, new Student(25, "Bhavana",   "Computer", 4, "A", 9000000625L, "bhavana@gmail.com"));
        divy4A.put(26, new Student(26, "Dipali",    "Computer", 4, "A", 9000000626L, "dipali@gmail.com"));
        divy4A.put(27, new Student(27, "Rupali",    "Computer", 4, "A", 9000000627L, "rupali@gmail.com"));
        divy4A.put(28, new Student(28, "Kalyani",   "Computer", 4, "A", 9000000628L, "kalyani@gmail.com"));
        divy4A.put(29, new Student(29, "Shreya",    "Computer", 4, "A", 9000000629L, "shreya@gmail.com"));
        divy4A.put(30, new Student(30, "Aarti",     "Computer", 4, "A", 9000000630L, "aarti@gmail.com"));
        
        
        Map<Integer, Student> divy4B = new HashMap<>();
        divy4B.put(1,  new Student(1,  "Sneha",     "Computer", 4, "B", 9000000701L, "sneha.b@gmail.com"));
        divy4B.put(2,  new Student(2,  "Neha",      "Computer", 4, "B", 9000000702L, "neha.b@gmail.com"));
        divy4B.put(3,  new Student(3,  "Rohan",     "Computer", 4, "B", 9000000703L, "rohan.b@gmail.com"));
        divy4B.put(4,  new Student(4,  "Pallavi",   "Computer", 4, "B", 9000000704L, "pallavi.b@gmail.com"));
        divy4B.put(5,  new Student(5,  "Aditya",    "Computer", 4, "B", 9000000705L, "aditya.b@gmail.com"));
        divy4B.put(6,  new Student(6,  "Kiran",     "Computer", 4, "B", 9000000706L, "kiran.b@gmail.com"));
        divy4B.put(7,  new Student(7,  "Megha",     "Computer", 4, "B", 9000000707L, "megha.b@gmail.com"));
        divy4B.put(8,  new Student(8,  "Siddhesh",  "Computer", 4, "B", 9000000708L, "siddhesh.b@gmail.com"));
        divy4B.put(9,  new Student(9,  "Vaishnavi", "Computer", 4, "B", 9000000709L, "vaishnavi.b@gmail.com"));
        divy4B.put(10, new Student(10, "Atharva",   "Computer", 4, "B", 9000000710L, "atharva.b@gmail.com"));
        divy4B.put(11, new Student(11, "Priya",     "Computer", 4, "B", 9000000711L, "priya.b@gmail.com"));
        divy4B.put(12, new Student(12, "Aniket",    "Computer", 4, "B", 9000000712L, "aniket.b@gmail.com"));
        divy4B.put(13, new Student(13, "Rutuja",    "Computer", 4, "B", 9000000713L, "rutuja.b@gmail.com"));
        divy4B.put(14, new Student(14, "Abhishek",  "Computer", 4, "B", 9000000714L, "abhishek.b@gmail.com"));
        divy4B.put(15, new Student(15, "Shreya",    "Computer", 4, "B", 9000000715L, "shreya.b@gmail.com"));
        divy4B.put(16, new Student(16, "Nitin",     "Computer", 4, "B", 9000000716L, "nitin.b@gmail.com"));
        divy4B.put(17, new Student(17, "Sonali",    "Computer", 4, "B", 9000000717L, "sonali.b@gmail.com"));
        divy4B.put(18, new Student(18, "Tejas",     "Computer", 4, "B", 9000000718L, "tejas.b@gmail.com"));
        divy4B.put(19, new Student(19, "Bhavana",   "Computer", 4, "B", 9000000719L, "bhavana.b@gmail.com"));
        divy4B.put(20, new Student(20, "Onkar",     "Computer", 4, "B", 9000000720L, "onkar.b@gmail.com"));
        divy4B.put(21, new Student(21, "Pooja",     "Computer", 4, "B", 9000000721L, "pooja.b@gmail.com"));
        divy4B.put(22, new Student(22, "Suyash",    "Computer", 4, "B", 9000000722L, "suyash.b@gmail.com"));
        divy4B.put(23, new Student(23, "Ishwari",   "Computer", 4, "B", 9000000723L, "ishwari.b@gmail.com"));
        divy4B.put(24, new Student(24, "Pratik",    "Computer", 4, "B", 9000000724L, "pratik.b@gmail.com"));
        divy4B.put(25, new Student(25, "Aarti",     "Computer", 4, "B", 9000000725L, "aarti.b@gmail.com"));
        divy4B.put(26, new Student(26, "Gaurav",    "Computer", 4, "B", 9000000726L, "gaurav.b@gmail.com"));
        divy4B.put(27, new Student(27, "Kalyani",   "Computer", 4, "B", 9000000727L, "kalyani.b@gmail.com"));
        divy4B.put(28, new Student(28, "Sameer",    "Computer", 4, "B", 9000000728L, "sameer.b@gmail.com"));
        divy4B.put(29, new Student(29, "Dipali",    "Computer", 4, "B", 9000000729L, "dipali.b@gmail.com"));
        divy4B.put(30, new Student(30, "Mahesh",    "Computer", 4, "B", 9000000730L, "mahesh.b@gmail.com"));

        year4.put("A", divy4A);
        year4.put("B", divy4B);

        dept.put(4, year4);

        return dept;
    }

    // ================= CIVIL =================

    private static Map<Integer, Map<String, Map<Integer, Student>>> createCivilDept() {

        Map<Integer, Map<String, Map<Integer, Student>>> dept = new HashMap<>();

        //========== Year 1 Civil department ==========

        Map<String, Map<Integer, Student>> year1 = new HashMap<>();

        Map<Integer, Student> divy1A = new HashMap<>();

        divy1A.put(1,  new Student(1,  "Amit",      "Civil", 1, "A", 9100000001L, "amit@gmail.com"));
        divy1A.put(2,  new Student(2,  "Rahul",     "Civil", 1, "A", 9100000002L, "rahul@gmail.com"));
        divy1A.put(3,  new Student(3,  "Suresh",    "Civil", 1, "A", 9100000003L, "suresh@gmail.com"));
        divy1A.put(4,  new Student(4,  "Vikas",     "Civil", 1, "A", 9100000004L, "vikas@gmail.com"));
        divy1A.put(5,  new Student(5,  "Rohit",     "Civil", 1, "A", 9100000005L, "rohit@gmail.com"));
        divy1A.put(6,  new Student(6,  "Akash",     "Civil", 1, "A", 9100000006L, "akash@gmail.com"));
        divy1A.put(7,  new Student(7,  "Nikhil",    "Civil", 1, "A", 9100000007L, "nikhil@gmail.com"));
        divy1A.put(8,  new Student(8,  "Sanket",    "Civil", 1, "A", 9100000008L, "sanket@gmail.com"));
        divy1A.put(9,  new Student(9,  "Pratik",    "Civil", 1, "A", 9100000009L, "pratik@gmail.com"));
        divy1A.put(10, new Student(10, "Kunal",     "Civil", 1, "A", 9100000010L, "kunal@gmail.com"));
        divy1A.put(11, new Student(11, "Sneha",     "Civil", 1, "A", 9100000011L, "sneha@gmail.com"));
        divy1A.put(12, new Student(12, "Neha",      "Civil", 1, "A", 9100000012L, "neha@gmail.com"));
        divy1A.put(13, new Student(13, "Pooja",     "Civil", 1, "A", 9100000013L, "pooja@gmail.com"));
        divy1A.put(14, new Student(14, "Riya",      "Civil", 1, "A", 9100000014L, "riya@gmail.com"));
        divy1A.put(15, new Student(15, "Shruti",    "Civil", 1, "A", 9100000015L, "shruti@gmail.com"));
        divy1A.put(16, new Student(16, "Kajal",     "Civil", 1, "A", 9100000016L, "kajal@gmail.com"));
        divy1A.put(17, new Student(17, "Anjali",    "Civil", 1, "A", 9100000017L, "anjali@gmail.com"));
        divy1A.put(18, new Student(18, "Tanvi",     "Civil", 1, "A", 9100000018L, "tanvi@gmail.com"));
        divy1A.put(19, new Student(19, "Aishwarya","Civil", 1, "A", 9100000019L, "aishwarya@gmail.com"));
        divy1A.put(20, new Student(20, "Vaishnavi", "Civil", 1, "A", 9100000020L, "vaishnavi@gmail.com"));
        divy1A.put(21, new Student(21, "Komal",     "Civil", 1, "A", 9100000021L, "komal@gmail.com"));
        divy1A.put(22, new Student(22, "Mayuri",    "Civil", 1, "A", 9100000022L, "mayuri@gmail.com"));
        divy1A.put(23, new Student(23, "Isha",      "Civil", 1, "A", 9100000023L, "isha@gmail.com"));
        divy1A.put(24, new Student(24, "Sonali",    "Civil", 1, "A", 9100000024L, "sonali@gmail.com"));
        divy1A.put(25, new Student(25, "Bhavana",   "Civil", 1, "A", 9100000025L, "bhavana@gmail.com"));
        divy1A.put(26, new Student(26, "Dipali",    "Civil", 1, "A", 9100000026L, "dipali@gmail.com"));
        divy1A.put(27, new Student(27, "Rupali",    "Civil", 1, "A", 9100000027L, "rupali@gmail.com"));
        divy1A.put(28, new Student(28, "Kalyani",   "Civil", 1, "A", 9100000028L, "kalyani@gmail.com"));
        divy1A.put(29, new Student(29, "Shreya",    "Civil", 1, "A", 9100000029L, "shreya@gmail.com"));
        divy1A.put(30, new Student(30, "Aarti",     "Civil", 1, "A", 9100000030L, "aarti@gmail.com"));


        Map<Integer, Student> divy1B = new HashMap<>();

        divy1B.put(1,  new Student(1,  "Ravi",      "Civil", 1, "B", 9100001001L, "ravi@gmail.com"));
        divy1B.put(2,  new Student(2,  "Amit",      "Civil", 1, "B", 9100001002L, "amit@gmail.com"));
        divy1B.put(3,  new Student(3,  "Rahul",     "Civil", 1, "B", 9100001003L, "rahul@gmail.com"));
        divy1B.put(4,  new Student(4,  "Suresh",    "Civil", 1, "B", 9100001004L, "suresh@gmail.com"));
        divy1B.put(5,  new Student(5,  "Vikas",     "Civil", 1, "B", 9100001005L, "vikas@gmail.com"));
        divy1B.put(6,  new Student(6,  "Rohit",     "Civil", 1, "B", 9100001006L, "rohit@gmail.com"));
        divy1B.put(7,  new Student(7,  "Akash",     "Civil", 1, "B", 9100001007L, "akash@gmail.com"));
        divy1B.put(8,  new Student(8,  "Kunal",     "Civil", 1, "B", 9100001008L, "kunal@gmail.com"));
        divy1B.put(9,  new Student(9,  "Pratik",    "Civil", 1, "B", 9100001009L, "pratik@gmail.com"));
        divy1B.put(10, new Student(10, "Sanket",    "Civil", 1, "B", 9100001010L, "sanket@gmail.com"));
        divy1B.put(11, new Student(11, "Sneha",     "Civil", 1, "B", 9100001011L, "sneha@gmail.com"));
        divy1B.put(12, new Student(12, "Neha",      "Civil", 1, "B", 9100001012L, "neha@gmail.com"));
        divy1B.put(13, new Student(13, "Pooja",     "Civil", 1, "B", 9100001013L, "pooja@gmail.com"));
        divy1B.put(14, new Student(14, "Riya",      "Civil", 1, "B", 9100001014L, "riya@gmail.com"));
        divy1B.put(15, new Student(15, "Shruti",    "Civil", 1, "B", 9100001015L, "shruti@gmail.com"));
        divy1B.put(16, new Student(16, "Kajal",     "Civil", 1, "B", 9100001016L, "kajal@gmail.com"));
        divy1B.put(17, new Student(17, "Anjali",    "Civil", 1, "B", 9100001017L, "anjali@gmail.com"));
        divy1B.put(18, new Student(18, "Tanvi",     "Civil", 1, "B", 9100001018L, "tanvi@gmail.com"));
        divy1B.put(19, new Student(19, "Vaishnavi", "Civil", 1, "B", 9100001019L, "vaishnavi@gmail.com"));
        divy1B.put(20, new Student(20, "Aishwarya","Civil", 1, "B", 9100001020L, "aishwarya@gmail.com")); 
        divy1B.put(21, new Student(21, "Komal",     "Civil", 1, "B", 9100001021L, "komal@gmail.com"));
        divy1B.put(22, new Student(22, "Mayuri",    "Civil", 1, "B", 9100001022L, "mayuri@gmail.com"));
        divy1B.put(23, new Student(23, "Isha",      "Civil", 1, "B", 9100001023L, "isha@gmail.com"));
        divy1B.put(24, new Student(24, "Sonali",    "Civil", 1, "B", 9100001024L, "sonali@gmail.com"));
        divy1B.put(25, new Student(25, "Bhavana",   "Civil", 1, "B", 9100001025L, "bhavana@gmail.com"));
        divy1B.put(26, new Student(26, "Dipali",    "Civil", 1, "B", 9100001026L, "dipali@gmail.com"));
        divy1B.put(27, new Student(27, "Rupali",    "Civil", 1, "B", 9100001027L, "rupali@gmail.com"));
        divy1B.put(28, new Student(28, "Kalyani",   "Civil", 1, "B", 9100001028L, "kalyani@gmail.com"));
        divy1B.put(29, new Student(29, "Shreya",    "Civil", 1, "B", 9100001029L, "shreya@gmail.com"));
        divy1B.put(30, new Student(30, "Aarti",     "Civil", 1, "B", 9100001030L, "aarti@gmail.com"));


        year1.put("A", divy1A);
        year1.put("B", divy1B);

        dept.put(1, year1);
        
        //========== Year 2 Civil department ==========

        Map<String, Map<Integer, Student>> year2 = new HashMap<>();

        Map<Integer, Student> divy2A = new HashMap<>();

        divy2A.put(1,  new Student(1,  "Amit",      "Civil", 2, "A", 9100002001L, "amit@gmail.com"));
        divy2A.put(2,  new Student(2,  "Rahul",     "Civil", 2, "A", 9100002002L, "rahul@gmail.com"));
        divy2A.put(3,  new Student(3,  "Ravi",      "Civil", 2, "A", 9100002003L, "ravi@gmail.com"));
        divy2A.put(4,  new Student(4,  "Suresh",    "Civil", 2, "A", 9100002004L, "suresh@gmail.com"));
        divy2A.put(5,  new Student(5,  "Vikas",     "Civil", 2, "A", 9100002005L, "vikas@gmail.com"));
        divy2A.put(6,  new Student(6,  "Rohit",     "Civil", 2, "A", 9100002006L, "rohit@gmail.com"));
        divy2A.put(7,  new Student(7,  "Akash",     "Civil", 2, "A", 9100002007L, "akash@gmail.com"));
        divy2A.put(8,  new Student(8,  "Kunal",     "Civil", 2, "A", 9100002008L, "kunal@gmail.com"));
        divy2A.put(9,  new Student(9,  "Pratik",    "Civil", 2, "A", 9100002009L, "pratik@gmail.com"));
        divy2A.put(10, new Student(10, "Sanket",    "Civil", 2, "A", 9100002010L, "sanket@gmail.com"));
        divy2A.put(11, new Student(11, "Sneha",     "Civil", 2, "A", 9100002011L, "sneha@gmail.com"));
        divy2A.put(12, new Student(12, "Neha",      "Civil", 2, "A", 9100002012L, "neha@gmail.com"));
        divy2A.put(13, new Student(13, "Pooja",     "Civil", 2, "A", 9100002013L, "pooja@gmail.com"));
        divy2A.put(14, new Student(14, "Riya",      "Civil", 2, "A", 9100002014L, "riya@gmail.com"));
        divy2A.put(15, new Student(15, "Shruti",    "Civil", 2, "A", 9100002015L, "shruti@gmail.com"));
        divy2A.put(16, new Student(16, "Kajal",     "Civil", 2, "A", 9100002016L, "kajal@gmail.com"));
        divy2A.put(17, new Student(17, "Anjali",    "Civil", 2, "A", 9100002017L, "anjali@gmail.com"));
        divy2A.put(18, new Student(18, "Tanvi",     "Civil", 2, "A", 9100002018L, "tanvi@gmail.com"));
        divy2A.put(19, new Student(19, "Vaishnavi", "Civil", 2, "A", 9100002019L, "vaishnavi@gmail.com"));
        divy2A.put(20, new Student(20, "Aishwarya","Civil", 2, "A", 9100002020L, "aishwarya@gmail.com"));
        divy2A.put(21, new Student(21, "Komal",     "Civil", 2, "A", 9100002021L, "komal@gmail.com"));
        divy2A.put(22, new Student(22, "Mayuri",    "Civil", 2, "A", 9100002022L, "mayuri@gmail.com"));
        divy2A.put(23, new Student(23, "Isha",      "Civil", 2, "A", 9100002023L, "isha@gmail.com"));
        divy2A.put(24, new Student(24, "Sonali",    "Civil", 2, "A", 9100002024L, "sonali@gmail.com"));
        divy2A.put(25, new Student(25, "Bhavana",   "Civil", 2, "A", 9100002025L, "bhavana@gmail.com"));
        divy2A.put(26, new Student(26, "Dipali",    "Civil", 2, "A", 9100002026L, "dipali@gmail.com"));
        divy2A.put(27, new Student(27, "Rupali",    "Civil", 2, "A", 9100002027L, "rupali@gmail.com"));
        divy2A.put(28, new Student(28, "Kalyani",   "Civil", 2, "A", 9100002028L, "kalyani@gmail.com"));
        divy2A.put(29, new Student(29, "Shreya",    "Civil", 2, "A", 9100002029L, "shreya@gmail.com"));
        divy2A.put(30, new Student(30, "Aarti",     "Civil", 2, "A", 9100002030L, "aarti@gmail.com"));


        Map<Integer, Student> divy2B = new HashMap<>();

        divy2B.put(1,  new Student(1,  "Ravi",      "Civil", 2, "B", 9100003001L, "ravi@gmail.com"));
        divy2B.put(2,  new Student(2,  "Amit",      "Civil", 2, "B", 9100003002L, "amit@gmail.com"));
        divy2B.put(3,  new Student(3,  "Rahul",     "Civil", 2, "B", 9100003003L, "rahul@gmail.com"));
        divy2B.put(4,  new Student(4,  "Suresh",    "Civil", 2, "B", 9100003004L, "suresh@gmail.com"));
        divy2B.put(5,  new Student(5,  "Vikas",     "Civil", 2, "B", 9100003005L, "vikas@gmail.com"));
        divy2B.put(6,  new Student(6,  "Rohit",     "Civil", 2, "B", 9100003006L, "rohit@gmail.com"));
        divy2B.put(7,  new Student(7,  "Akash",     "Civil", 2, "B", 9100003007L, "akash@gmail.com"));
        divy2B.put(8,  new Student(8,  "Kunal",     "Civil", 2, "B", 9100003008L, "kunal@gmail.com"));
        divy2B.put(9,  new Student(9,  "Pratik",    "Civil", 2, "B", 9100003009L, "pratik@gmail.com"));
        divy2B.put(10, new Student(10, "Sanket",    "Civil", 2, "B", 9100003010L, "sanket@gmail.com"));
        divy2B.put(11, new Student(11, "Sneha",     "Civil", 2, "B", 9100003011L, "sneha@gmail.com"));
        divy2B.put(12, new Student(12, "Neha",      "Civil", 2, "B", 9100003012L, "neha@gmail.com"));
        divy2B.put(13, new Student(13, "Pooja",     "Civil", 2, "B", 9100003013L, "pooja@gmail.com"));
        divy2B.put(14, new Student(14, "Riya",      "Civil", 2, "B", 9100003014L, "riya@gmail.com"));
        divy2B.put(15, new Student(15, "Shruti",    "Civil", 2, "B", 9100003015L, "shruti@gmail.com"));
        divy2B.put(16, new Student(16, "Kajal",     "Civil", 2, "B", 9100003016L, "kajal@gmail.com"));
        divy2B.put(17, new Student(17, "Anjali",    "Civil", 2, "B", 9100003017L, "anjali@gmail.com"));
        divy2B.put(18, new Student(18, "Tanvi",     "Civil", 2, "B", 9100003018L, "tanvi@gmail.com"));
        divy2B.put(19, new Student(19, "Vaishnavi", "Civil", 2, "B", 9100003019L, "vaishnavi@gmail.com"));
        divy2B.put(20, new Student(20, "Aishwarya","Civil", 2, "B", 9100003020L, "aishwarya@gmail.com"));
        divy2B.put(21, new Student(21, "Komal",     "Civil", 2, "B", 9100003021L, "komal@gmail.com"));
        divy2B.put(22, new Student(22, "Mayuri",    "Civil", 2, "B", 9100003022L, "mayuri@gmail.com"));
        divy2B.put(23, new Student(23, "Isha",      "Civil", 2, "B", 9100003023L, "isha@gmail.com"));
        divy2B.put(24, new Student(24, "Sonali",    "Civil", 2, "B", 9100003024L, "sonali@gmail.com"));
        divy2B.put(25, new Student(25, "Bhavana",   "Civil", 2, "B", 9100003025L, "bhavana@gmail.com"));
        divy2B.put(26, new Student(26, "Dipali",    "Civil", 2, "B", 9100003026L, "dipali@gmail.com"));
        divy2B.put(27, new Student(27, "Rupali",    "Civil", 2, "B", 9100003027L, "rupali@gmail.com"));
        divy2B.put(28, new Student(28, "Kalyani",   "Civil", 2, "B", 9100003028L, "kalyani@gmail.com"));
        divy2B.put(29, new Student(29, "Shreya",    "Civil", 2, "B", 9100003029L, "shreya@gmail.com"));
        divy2B.put(30, new Student(30, "Aarti",     "Civil", 2, "B", 9100003030L, "aarti@gmail.com"));


        year2.put("A", divy2A);
        year2.put("B", divy2B);

        dept.put(2, year2);

        //========== Year 3 Civil department ==========
        Map<String, Map<Integer, Student>> year3 = new HashMap<>();

        Map<Integer, Student> divy3A = new HashMap<>();

        divy3A.put(1,  new Student(1,  "Amit",      "Civil", 3, "A", 9100004001L, "amit@gmail.com"));
        divy3A.put(2,  new Student(2,  "Rahul",     "Civil", 3, "A", 9100004002L, "rahul@gmail.com"));
        divy3A.put(3,  new Student(3,  "Ravi",      "Civil", 3, "A", 9100004003L, "ravi@gmail.com"));
        divy3A.put(4,  new Student(4,  "Suresh",    "Civil", 3, "A", 9100004004L, "suresh@gmail.com"));
        divy3A.put(5,  new Student(5,  "Vikas",     "Civil", 3, "A", 9100004005L, "vikas@gmail.com"));
        divy3A.put(6,  new Student(6,  "Rohit",     "Civil", 3, "A", 9100004006L, "rohit@gmail.com"));
        divy3A.put(7,  new Student(7,  "Akash",     "Civil", 3, "A", 9100004007L, "akash@gmail.com"));
        divy3A.put(8,  new Student(8,  "Kunal",     "Civil", 3, "A", 9100004008L, "kunal@gmail.com"));
        divy3A.put(9,  new Student(9,  "Pratik",    "Civil", 3, "A", 9100004009L, "pratik@gmail.com"));
        divy3A.put(10, new Student(10, "Sanket",    "Civil", 3, "A", 9100004010L, "sanket@gmail.com"));
        divy3A.put(11, new Student(11, "Sneha",     "Civil", 3, "A", 9100004011L, "sneha@gmail.com"));
        divy3A.put(12, new Student(12, "Neha",      "Civil", 3, "A", 9100004012L, "neha@gmail.com"));
        divy3A.put(13, new Student(13, "Pooja",     "Civil", 3, "A", 9100004013L, "pooja@gmail.com"));
        divy3A.put(14, new Student(14, "Riya",      "Civil", 3, "A", 9100004014L, "riya@gmail.com"));
        divy3A.put(15, new Student(15, "Shruti",    "Civil", 3, "A", 9100004015L, "shruti@gmail.com"));
        divy3A.put(16, new Student(16, "Kajal",     "Civil", 3, "A", 9100004016L, "kajal@gmail.com"));
        divy3A.put(17, new Student(17, "Anjali",    "Civil", 3, "A", 9100004017L, "anjali@gmail.com"));
        divy3A.put(18, new Student(18, "Tanvi",     "Civil", 3, "A", 9100004018L, "tanvi@gmail.com"));
        divy3A.put(19, new Student(19, "Vaishnavi", "Civil", 3, "A", 9100004019L, "vaishnavi@gmail.com"));
        divy3A.put(20, new Student(20, "Aishwarya","Civil", 3, "A", 9100004020L, "aishwarya@gmail.com"));
        divy3A.put(21, new Student(21, "Komal",     "Civil", 3, "A", 9100004021L, "komal@gmail.com"));
        divy3A.put(22, new Student(22, "Mayuri",    "Civil", 3, "A", 9100004022L, "mayuri@gmail.com"));
        divy3A.put(23, new Student(23, "Isha",      "Civil", 3, "A", 9100004023L, "isha@gmail.com"));
        divy3A.put(24, new Student(24, "Sonali",    "Civil", 3, "A", 9100004024L, "sonali@gmail.com"));
        divy3A.put(25, new Student(25, "Bhavana",   "Civil", 3, "A", 9100004025L, "bhavana@gmail.com"));
        divy3A.put(26, new Student(26, "Dipali",    "Civil", 3, "A", 9100004026L, "dipali@gmail.com"));
        divy3A.put(27, new Student(27, "Rupali",    "Civil", 3, "A", 9100004027L, "rupali@gmail.com"));
        divy3A.put(28, new Student(28, "Kalyani",   "Civil", 3, "A", 9100004028L, "kalyani@gmail.com"));
        divy3A.put(29, new Student(29, "Shreya",    "Civil", 3, "A", 9100004029L, "shreya@gmail.com"));
        divy3A.put(30, new Student(30, "Aarti",     "Civil", 3, "A", 9100004030L, "aarti@gmail.com"));

        Map<Integer, Student> divy3B = new HashMap<>();

        divy3B.put(1,  new Student(1,  "Ravi",      "Civil", 3, "B", 9100004101L, "ravi@gmail.com"));
        divy3B.put(2,  new Student(2,  "Amit",      "Civil", 3, "B", 9100004102L, "amit@gmail.com"));
        divy3B.put(3,  new Student(3,  "Rahul",     "Civil", 3, "B", 9100004103L, "rahul@gmail.com"));
        divy3B.put(4,  new Student(4,  "Suresh",    "Civil", 3, "B", 9100004104L, "suresh@gmail.com"));
        divy3B.put(5,  new Student(5,  "Vikas",     "Civil", 3, "B", 9100004105L, "vikas@gmail.com"));
        divy3B.put(6,  new Student(6,  "Rohit",     "Civil", 3, "B", 9100004106L, "rohit@gmail.com"));
        divy3B.put(7,  new Student(7,  "Akash",     "Civil", 3, "B", 9100004107L, "akash@gmail.com"));
        divy3B.put(8,  new Student(8,  "Kunal",     "Civil", 3, "B", 9100004108L, "kunal@gmail.com"));
        divy3B.put(9,  new Student(9,  "Pratik",    "Civil", 3, "B", 9100004109L, "pratik@gmail.com"));
        divy3B.put(10, new Student(10, "Sanket",    "Civil", 3, "B", 9100004110L, "sanket@gmail.com"));
        divy3B.put(11, new Student(11, "Sneha",     "Civil", 3, "B", 9100004111L, "sneha@gmail.com"));
        divy3B.put(12, new Student(12, "Neha",      "Civil", 3, "B", 9100004112L, "neha@gmail.com"));
        divy3B.put(13, new Student(13, "Pooja",     "Civil", 3, "B", 9100004113L, "pooja@gmail.com"));
        divy3B.put(14, new Student(14, "Riya",      "Civil", 3, "B", 9100004114L, "riya@gmail.com"));
        divy3B.put(15, new Student(15, "Shruti",    "Civil", 3, "B", 9100004115L, "shruti@gmail.com"));
        divy3B.put(16, new Student(16, "Kajal",     "Civil", 3, "B", 9100004116L, "kajal@gmail.com"));
        divy3B.put(17, new Student(17, "Anjali",    "Civil", 3, "B", 9100004117L, "anjali@gmail.com"));
        divy3B.put(18, new Student(18, "Tanvi",     "Civil", 3, "B", 9100004118L, "tanvi@gmail.com"));
        divy3B.put(19, new Student(19, "Vaishnavi", "Civil", 3, "B", 9100004119L, "vaishnavi@gmail.com"));
        divy3B.put(20, new Student(20, "Aishwarya","Civil", 3, "B", 9100004120L, "aishwarya@gmail.com"));
        divy3B.put(21, new Student(21, "Komal",     "Civil", 3, "B", 9100004121L, "komal@gmail.com"));
        divy3B.put(22, new Student(22, "Mayuri",    "Civil", 3, "B", 9100004122L, "mayuri@gmail.com"));
        divy3B.put(23, new Student(23, "Isha",      "Civil", 3, "B", 9100004123L, "isha@gmail.com"));
        divy3B.put(24, new Student(24, "Sonali",    "Civil", 3, "B", 9100004124L, "sonali@gmail.com"));
        divy3B.put(25, new Student(25, "Bhavana",   "Civil", 3, "B", 9100004125L, "bhavana@gmail.com"));
        divy3B.put(26, new Student(26, "Dipali",    "Civil", 3, "B", 9100004126L, "dipali@gmail.com"));
        divy3B.put(27, new Student(27, "Rupali",    "Civil", 3, "B", 9100004127L, "rupali@gmail.com"));
        divy3B.put(28, new Student(28, "Kalyani",   "Civil", 3, "B", 9100004128L, "kalyani@gmail.com"));
        divy3B.put(29, new Student(29, "Shreya",    "Civil", 3, "B", 9100004129L, "shreya@gmail.com"));
        divy3B.put(30, new Student(30, "Aarti",     "Civil", 3, "B", 9100004130L, "aarti@gmail.com"));
        
        year3.put("A", divy3A);
        year3.put("B", divy3B);

        dept.put(3, year3);

        //========= Year 4 Civil department ==========
        Map<String, Map<Integer, Student>> year4 = new HashMap<>();

        Map<Integer, Student> divy4A = new HashMap<>();

        divy4A.put(1,  new Student(1,  "Amit",      "Civil", 4, "A", 9100005001L, "amit@gmail.com"));
        divy4A.put(2,  new Student(2,  "Rahul",     "Civil", 4, "A", 9100005002L, "rahul@gmail.com"));
        divy4A.put(3,  new Student(3,  "Ravi",      "Civil", 4, "A", 9100005003L, "ravi@gmail.com"));
        divy4A.put(4,  new Student(4,  "Suresh",    "Civil", 4, "A", 9100005004L, "suresh@gmail.com"));
        divy4A.put(5,  new Student(5,  "Vikas",     "Civil", 4, "A", 9100005005L, "vikas@gmail.com"));
        divy4A.put(6,  new Student(6,  "Rohit",     "Civil", 4, "A", 9100005006L, "rohit@gmail.com"));
        divy4A.put(7,  new Student(7,  "Akash",     "Civil", 4, "A", 9100005007L, "akash@gmail.com"));
        divy4A.put(8,  new Student(8,  "Kunal",     "Civil", 4, "A", 9100005008L, "kunal@gmail.com"));
        divy4A.put(9,  new Student(9,  "Pratik",    "Civil", 4, "A", 9100005009L, "pratik@gmail.com"));
        divy4A.put(10, new Student(10, "Sanket",    "Civil", 4, "A", 9100005010L, "sanket@gmail.com"));
        divy4A.put(11, new Student(11, "Sneha",     "Civil", 4, "A", 9100005011L, "sneha@gmail.com"));
        divy4A.put(12, new Student(12, "Neha",      "Civil", 4, "A", 9100005012L, "neha@gmail.com"));
        divy4A.put(13, new Student(13, "Pooja",     "Civil", 4, "A", 9100005013L, "pooja@gmail.com"));
        divy4A.put(14, new Student(14, "Riya",      "Civil", 4, "A", 9100005014L, "riya@gmail.com"));
        divy4A.put(15, new Student(15, "Shruti",    "Civil", 4, "A", 9100005015L, "shruti@gmail.com"));
        divy4A.put(16, new Student(16, "Kajal",     "Civil", 4, "A", 9100005016L, "kajal@gmail.com"));
        divy4A.put(17, new Student(17, "Anjali",    "Civil", 4, "A", 9100005017L, "anjali@gmail.com"));
        divy4A.put(18, new Student(18, "Tanvi",     "Civil", 4, "A", 9100005018L, "tanvi@gmail.com"));
        divy4A.put(19, new Student(19, "Vaishnavi", "Civil", 4, "A", 9100005019L, "vaishnavi@gmail.com"));
        divy4A.put(20, new Student(20, "Aishwarya","Civil", 4, "A", 9100005020L, "aishwarya@gmail.com"));
        divy4A.put(21, new Student(21, "Komal",     "Civil", 4, "A", 9100005021L, "komal@gmail.com"));
        divy4A.put(22, new Student(22, "Mayuri",    "Civil", 4, "A", 9100005022L, "mayuri@gmail.com"));
        divy4A.put(23, new Student(23, "Isha",      "Civil", 4, "A", 9100005023L, "isha@gmail.com"));
        divy4A.put(24, new Student(24, "Sonali",    "Civil", 4, "A", 9100005024L, "sonali@gmail.com"));
        divy4A.put(25, new Student(25, "Bhavana",   "Civil", 4, "A", 9100005025L, "bhavana@gmail.com"));
        divy4A.put(26, new Student(26, "Dipali",    "Civil", 4, "A", 9100005026L, "dipali@gmail.com"));
        divy4A.put(27, new Student(27, "Rupali",    "Civil", 4, "A", 9100005027L, "rupali@gmail.com"));
        divy4A.put(28, new Student(28, "Kalyani",   "Civil", 4, "A", 9100005028L, "kalyani@gmail.com"));
        divy4A.put(29, new Student(29, "Shreya",    "Civil", 4, "A", 9100005029L, "shreya@gmail.com"));
        divy4A.put(30, new Student(30, "Aarti",     "Civil", 4, "A", 9100005030L, "aarti@gmail.com"));

        Map<Integer, Student> divy4B = new HashMap<>();

        divy4B.put(1,  new Student(1,  "Ravi",      "Civil", 4, "B", 9100005101L, "ravi@gmail.com"));
        divy4B.put(2,  new Student(2,  "Amit",      "Civil", 4, "B", 9100005102L, "amit@gmail.com"));
        divy4B.put(3,  new Student(3,  "Rahul",     "Civil", 4, "B", 9100005103L, "rahul@gmail.com"));
        divy4B.put(4,  new Student(4,  "Suresh",    "Civil", 4, "B", 9100005104L, "suresh@gmail.com"));
        divy4B.put(5,  new Student(5,  "Vikas",     "Civil", 4, "B", 9100005105L, "vikas@gmail.com"));
        divy4B.put(6,  new Student(6,  "Rohit",     "Civil", 4, "B", 9100005106L, "rohit@gmail.com"));
        divy4B.put(7,  new Student(7,  "Akash",     "Civil", 4, "B", 9100005107L, "akash@gmail.com"));
        divy4B.put(8,  new Student(8,  "Kunal",     "Civil", 4, "B", 9100005108L, "kunal@gmail.com"));
        divy4B.put(9,  new Student(9,  "Pratik",    "Civil", 4, "B", 9100005109L, "pratik@gmail.com"));
        divy4B.put(10, new Student(10, "Sanket",    "Civil", 4, "B", 9100005110L, "sanket@gmail.com"));
        divy4B.put(11, new Student(11, "Sneha",     "Civil", 4, "B", 9100005111L, "sneha@gmail.com"));
        divy4B.put(12, new Student(12, "Neha",      "Civil", 4, "B", 9100005112L, "neha@gmail.com"));
        divy4B.put(13, new Student(13, "Pooja",     "Civil", 4, "B", 9100005113L, "pooja@gmail.com"));
        divy4B.put(14, new Student(14, "Riya",      "Civil", 4, "B", 9100005114L, "riya@gmail.com"));
        divy4B.put(15, new Student(15, "Shruti",    "Civil", 4, "B", 9100005115L, "shruti@gmail.com"));
        divy4B.put(16, new Student(16, "Kajal",     "Civil", 4, "B", 9100005116L, "kajal@gmail.com"));
        divy4B.put(17, new Student(17, "Anjali",    "Civil", 4, "B", 9100005117L, "anjali@gmail.com"));
        divy4B.put(18, new Student(18, "Tanvi",     "Civil", 4, "B", 9100005118L, "tanvi@gmail.com"));
        divy4B.put(19, new Student(19, "Vaishnavi", "Civil", 4, "B", 9100005119L, "vaishnavi@gmail.com"));
        divy4B.put(20, new Student(20, "Aishwarya","Civil", 4, "B", 9100005120L, "aishwarya@gmail.com"));
        divy4B.put(21, new Student(21, "Komal",     "Civil", 4, "B", 9100005121L, "komal@gmail.com"));
        divy4B.put(22, new Student(22, "Mayuri",    "Civil", 4, "B", 9100005122L, "mayuri@gmail.com"));
        divy4B.put(23, new Student(23, "Isha",      "Civil", 4, "B", 9100005123L, "isha@gmail.com"));
        divy4B.put(24, new Student(24, "Sonali",    "Civil", 4, "B", 9100005124L, "sonali@gmail.com"));
        divy4B.put(25, new Student(25, "Bhavana",   "Civil", 4, "B", 9100005125L, "bhavana@gmail.com"));
        divy4B.put(26, new Student(26, "Dipali",    "Civil", 4, "B", 9100005126L, "dipali@gmail.com"));
        divy4B.put(27, new Student(27, "Rupali",    "Civil", 4, "B", 9100005127L, "rupali@gmail.com"));
        divy4B.put(28, new Student(28, "Kalyani",   "Civil", 4, "B", 9100005128L, "kalyani@gmail.com"));
        divy4B.put(29, new Student(29, "Shreya",    "Civil", 4, "B", 9100005129L, "shreya@gmail.com"));
        divy4B.put(30, new Student(30, "Aarti",     "Civil", 4, "B", 9100005130L, "aarti@gmail.com"));

        year4.put("A", divy4A);
        year4.put("B", divy4B);

        dept.put(4, year4);

        return dept;
    }

    // ================= MECHANICAL =================
    private static Map<Integer, Map<String, Map<Integer, Student>>> createMechanicalDept() {
        Map<Integer, Map<String, Map<Integer, Student>>> dept = new HashMap<>();

        //================= Year 1 Mechanical department =================

        Map<String, Map<Integer, Student>> year1 = new HashMap<>();

        Map<Integer, Student> divy1A = new HashMap<>();

        divy1A.put(1,  new Student(1,  "Amit",      "Mechanical", 1, "A", 9200001001L, "amit@gmail.com"));
        divy1A.put(2,  new Student(2,  "Rahul",     "Mechanical", 1, "A", 9200001002L, "rahul@gmail.com"));
        divy1A.put(3,  new Student(3,  "Ravi",      "Mechanical", 1, "A", 9200001003L, "ravi@gmail.com"));
        divy1A.put(4,  new Student(4,  "Suresh",    "Mechanical", 1, "A", 9200001004L, "suresh@gmail.com"));
        divy1A.put(5,  new Student(5,  "Vikas",     "Mechanical", 1, "A", 9200001005L, "vikas@gmail.com"));
        divy1A.put(6,  new Student(6,  "Rohit",     "Mechanical", 1, "A", 9200001006L, "rohit@gmail.com"));
        divy1A.put(7,  new Student(7,  "Akash",     "Mechanical", 1, "A", 9200001007L, "akash@gmail.com"));
        divy1A.put(8,  new Student(8,  "Kunal",     "Mechanical", 1, "A", 9200001008L, "kunal@gmail.com"));
        divy1A.put(9,  new Student(9,  "Pratik",    "Mechanical", 1, "A", 9200001009L, "pratik@gmail.com"));
        divy1A.put(10, new Student(10, "Sanket",    "Mechanical", 1, "A", 9200001010L, "sanket@gmail.com"));
        divy1A.put(11, new Student(11, "Sneha",     "Mechanical", 1, "A", 9200001011L, "sneha@gmail.com"));
        divy1A.put(12, new Student(12, "Neha",      "Mechanical", 1, "A", 9200001012L, "neha@gmail.com"));
        divy1A.put(13, new Student(13, "Pooja",     "Mechanical", 1, "A", 9200001013L, "pooja@gmail.com"));
        divy1A.put(14, new Student(14, "Riya",      "Mechanical", 1, "A", 9200001014L, "riya@gmail.com"));
        divy1A.put(15, new Student(15, "Shruti",    "Mechanical", 1, "A", 9200001015L, "shruti@gmail.com"));
        divy1A.put(16, new Student(16, "Kajal",     "Mechanical", 1, "A", 9200001016L, "kajal@gmail.com"));
        divy1A.put(17, new Student(17, "Anjali",    "Mechanical", 1, "A", 9200001017L, "anjali@gmail.com"));
        divy1A.put(18, new Student(18, "Tanvi",     "Mechanical", 1, "A", 9200001018L, "tanvi@gmail.com"));
        divy1A.put(19, new Student(19, "Vaishnavi", "Mechanical", 1, "A", 9200001019L, "vaishnavi@gmail.com"));
        divy1A.put(20, new Student(20, "Aishwarya","Mechanical", 1, "A", 9200001020L, "aishwarya@gmail.com"));
        divy1A.put(21, new Student(21, "Komal",     "Mechanical", 1, "A", 9200001021L, "komal@gmail.com"));
        divy1A.put(22, new Student(22, "Mayuri",    "Mechanical", 1, "A", 9200001022L, "mayuri@gmail.com"));
        divy1A.put(23, new Student(23, "Isha",      "Mechanical", 1, "A", 9200001023L, "isha@gmail.com"));
        divy1A.put(24, new Student(24, "Sonali",    "Mechanical", 1, "A", 9200001024L, "sonali@gmail.com"));
        divy1A.put(25, new Student(25, "Bhavana",   "Mechanical", 1, "A", 9200001025L, "bhavana@gmail.com"));
        divy1A.put(26, new Student(26, "Dipali",    "Mechanical", 1, "A", 9200001026L, "dipali@gmail.com"));
        divy1A.put(27, new Student(27, "Rupali",    "Mechanical", 1, "A", 9200001027L, "rupali@gmail.com"));
        divy1A.put(28, new Student(28, "Kalyani",   "Mechanical", 1, "A", 9200001028L, "kalyani@gmail.com"));
        divy1A.put(29, new Student(29, "Shreya",    "Mechanical", 1, "A", 9200001029L, "shreya@gmail.com"));
        divy1A.put(30, new Student(30, "Aarti",     "Mechanical", 1, "A", 9200001030L, "aarti@gmail.com"));

        Map<Integer, Student> divy1B = new HashMap<>();

        divy1B.put(1,  new Student(1,  "Ravi",      "Mechanical", 1, "B", 9200001101L, "ravi@gmail.com"));
        divy1B.put(2,  new Student(2,  "Amit",      "Mechanical", 1, "B", 9200001102L, "amit@gmail.com"));
        divy1B.put(3,  new Student(3,  "Rahul",     "Mechanical", 1, "B", 9200001103L, "rahul@gmail.com"));
        divy1B.put(4,  new Student(4,  "Suresh",    "Mechanical", 1, "B", 9200001104L, "suresh@gmail.com"));
        divy1B.put(5,  new Student(5,  "Vikas",     "Mechanical", 1, "B", 9200001105L, "vikas@gmail.com"));
        divy1B.put(6,  new Student(6,  "Rohit",     "Mechanical", 1, "B", 9200001106L, "rohit@gmail.com"));
        divy1B.put(7,  new Student(7,  "Akash",     "Mechanical", 1, "B", 9200001107L, "akash@gmail.com"));
        divy1B.put(8,  new Student(8,  "Kunal",     "Mechanical", 1, "B", 9200001108L, "kunal@gmail.com"));
        divy1B.put(9,  new Student(9,  "Pratik",    "Mechanical", 1, "B", 9200001109L, "pratik@gmail.com"));
        divy1B.put(10, new Student(10, "Sanket",    "Mechanical", 1, "B", 9200001110L, "sanket@gmail.com"));
        divy1B.put(11, new Student(11, "Sneha",     "Mechanical", 1, "B", 9200001111L, "sneha@gmail.com"));
        divy1B.put(12, new Student(12, "Neha",      "Mechanical", 1, "B", 9200001112L, "neha@gmail.com"));
        divy1B.put(13, new Student(13, "Pooja",     "Mechanical", 1, "B", 9200001113L, "pooja@gmail.com"));
        divy1B.put(14, new Student(14, "Riya",      "Mechanical", 1, "B", 9200001114L, "riya@gmail.com"));
        divy1B.put(15, new Student(15, "Shruti",    "Mechanical", 1, "B", 9200001115L, "shruti@gmail.com"));
        divy1B.put(16, new Student(16, "Kajal",     "Mechanical", 1, "B", 9200001116L, "kajal@gmail.com"));
        divy1B.put(17, new Student(17, "Anjali",    "Mechanical", 1, "B", 9200001117L, "anjali@gmail.com"));
        divy1B.put(18, new Student(18, "Tanvi",     "Mechanical", 1, "B", 9200001118L, "tanvi@gmail.com"));
        divy1B.put(19, new Student(19, "Vaishnavi", "Mechanical", 1, "B", 9200001119L, "vaishnavi@gmail.com"));
        divy1B.put(20, new Student(20, "Aishwarya","Mechanical", 1, "B", 9200001120L, "aishwarya@gmail.com"));
        divy1B.put(21, new Student(21, "Komal",     "Mechanical", 1, "B", 9200001121L, "komal@gmail.com"));
        divy1B.put(22, new Student(22, "Mayuri",    "Mechanical", 1, "B", 9200001122L, "mayuri@gmail.com"));
        divy1B.put(23, new Student(23, "Isha",      "Mechanical", 1, "B", 9200001123L, "isha@gmail.com"));
        divy1B.put(24, new Student(24, "Sonali",    "Mechanical", 1, "B", 9200001124L, "sonali@gmail.com"));
        divy1B.put(25, new Student(25, "Bhavana",   "Mechanical", 1, "B", 9200001125L, "bhavana@gmail.com"));
        divy1B.put(26, new Student(26, "Dipali",    "Mechanical", 1, "B", 9200001126L, "dipali@gmail.com"));
        divy1B.put(27, new Student(27, "Rupali",    "Mechanical", 1, "B", 9200001127L, "rupali@gmail.com"));
        divy1B.put(28, new Student(28, "Kalyani",   "Mechanical", 1, "B", 9200001128L, "kalyani@gmail.com"));
        divy1B.put(29, new Student(29, "Shreya",    "Mechanical", 1, "B", 9200001129L, "shreya@gmail.com"));
        divy1B.put(30, new Student(30, "Aarti",     "Mechanical", 1, "B", 9200001130L, "aarti@gmail.com"));

        year1.put("A", divy1A);
        year1.put("A", divy1B);

        dept.put(1, year1);

        //================= Year 2 Mechanical department =================

        Map<String, Map<Integer, Student>> year2 = new HashMap<>();
        Map<Integer, Student> divy2A = new HashMap<>();

        divy2A.put(1,  new Student(1,  "Arjun",     "Mechanical", 2, "A", 9200002101L, "arjun@gmail.com"));
        divy2A.put(2,  new Student(2,  "Manoj",     "Mechanical", 2, "A", 9200002102L, "manoj@gmail.com"));
        divy2A.put(3,  new Student(3,  "Deepak",    "Mechanical", 2, "A", 9200002103L, "deepak@gmail.com"));
        divy2A.put(4,  new Student(4,  "Sagar",     "Mechanical", 2, "A", 9200002104L, "sagar@gmail.com"));
        divy2A.put(5,  new Student(5,  "Nilesh",    "Mechanical", 2, "A", 9200002105L, "nilesh@gmail.com"));
        divy2A.put(6,  new Student(6,  "Yogesh",    "Mechanical", 2, "A", 9200002106L, "yogesh@gmail.com"));
        divy2A.put(7,  new Student(7,  "Pranav",    "Mechanical", 2, "A", 9200002107L, "pranav@gmail.com"));
        divy2A.put(8,  new Student(8,  "Harshal",   "Mechanical", 2, "A", 9200002108L, "harshal@gmail.com"));
        divy2A.put(9,  new Student(9,  "Girish",    "Mechanical", 2, "A", 9200002109L, "girish@gmail.com"));
        divy2A.put(10, new Student(10, "Mahesh",    "Mechanical", 2, "A", 9200002110L, "mahesh@gmail.com"));
        divy2A.put(11, new Student(11, "Kiran",     "Mechanical", 2, "A", 9200002111L, "kiran@gmail.com"));
        divy2A.put(12, new Student(12, "Pankaj",    "Mechanical", 2, "A", 9200002112L, "pankaj@gmail.com"));
        divy2A.put(13, new Student(13, "Ramesh",    "Mechanical", 2, "A", 9200002113L, "ramesh@gmail.com"));
        divy2A.put(14, new Student(14, "Sunil",     "Mechanical", 2, "A", 9200002114L, "sunil@gmail.com"));
        divy2A.put(15, new Student(15, "Sachin",    "Mechanical", 2, "A", 9200002115L, "sachin@gmail.com"));
        divy2A.put(16, new Student(16, "Meenal",    "Mechanical", 2, "A", 9200002116L, "meenal@gmail.com"));
        divy2A.put(17, new Student(17, "Kritika",   "Mechanical", 2, "A", 9200002117L, "kritika@gmail.com"));
        divy2A.put(18, new Student(18, "Nikita",    "Mechanical", 2, "A", 9200002118L, "nikita@gmail.com"));
        divy2A.put(19, new Student(19, "Prachi",    "Mechanical", 2, "A", 9200002119L, "prachi@gmail.com"));
        divy2A.put(20, new Student(20, "Pallavi",  "Mechanical", 2, "A", 9200002120L, "pallavi@gmail.com"));
        divy2A.put(21, new Student(21, "Mansi",     "Mechanical", 2, "A", 9200002121L, "mansi@gmail.com"));
        divy2A.put(22, new Student(22, "Sonal",     "Mechanical", 2, "A", 9200002122L, "sonal@gmail.com"));
        divy2A.put(23, new Student(23, "Ruchita",   "Mechanical", 2, "A", 9200002123L, "ruchita@gmail.com"));
        divy2A.put(24, new Student(24, "Asmita",    "Mechanical", 2, "A", 9200002124L, "asmita@gmail.com"));
        divy2A.put(25, new Student(25, "Gayatri",  "Mechanical", 2, "A", 9200002125L, "gayatri@gmail.com"));
        divy2A.put(26, new Student(26, "Snehal",    "Mechanical", 2, "A", 9200002126L, "snehal@gmail.com"));
        divy2A.put(27, new Student(27, "Priti",     "Mechanical", 2, "A", 9200002127L, "priti@gmail.com"));
        divy2A.put(28, new Student(28, "Apeksha",  "Mechanical", 2, "A", 9200002128L, "apeksha@gmail.com"));
        divy2A.put(29, new Student(29, "Tejaswini", "Mechanical", 2, "A", 9200002129L, "tejaswini@gmail.com"));
        divy2A.put(30, new Student(30, "Shraddha",  "Mechanical", 2, "A", 9200002130L, "shraddha@gmail.com"));

        Map<Integer, Student> divy2B = new HashMap<>();

        divy2B.put(1,  new Student(1,  "Rajat",      "Mechanical", 2, "B", 9200002201L, "rajat@gmail.com"));
        divy2B.put(2,  new Student(2,  "Kartik",    "Mechanical", 2, "B", 9200002202L, "kartik@gmail.com"));
        divy2B.put(3,  new Student(3,  "Aayush",    "Mechanical", 2, "B", 9200002203L, "aayush@gmail.com"));
        divy2B.put(4,  new Student(4,  "Siddhant",  "Mechanical", 2, "B", 9200002204L, "siddhant@gmail.com"));
        divy2B.put(5,  new Student(5,  "Anurag",    "Mechanical", 2, "B", 9200002205L, "anurag@gmail.com"));
        divy2B.put(6,  new Student(6,  "Tushar",    "Mechanical", 2, "B", 9200002206L, "tushar@gmail.com"));
        divy2B.put(7,  new Student(7,  "Hemant",    "Mechanical", 2, "B", 9200002207L, "hemant@gmail.com"));
        divy2B.put(8,  new Student(8,  "Shubham",   "Mechanical", 2, "B", 9200002208L, "shubham@gmail.com"));
        divy2B.put(9,  new Student(9,  "Darshan",   "Mechanical", 2, "B", 9200002209L, "darshan@gmail.com"));
        divy2B.put(10, new Student(10, "Sameer",    "Mechanical", 2, "B", 9200002210L, "sameer@gmail.com"));
        divy2B.put(11, new Student(11, "Ritika",    "Mechanical", 2, "B", 9200002211L, "ritika@gmail.com"));
        divy2B.put(12, new Student(12, "Sakshi",    "Mechanical", 2, "B", 9200002212L, "sakshi@gmail.com"));
        divy2B.put(13, new Student(13, "Ishita",    "Mechanical", 2, "B", 9200002213L, "ishita@gmail.com"));
        divy2B.put(14, new Student(14, "Aarushi",   "Mechanical", 2, "B", 9200002214L, "aarushi@gmail.com"));
        divy2B.put(15, new Student(15, "Bhakti",    "Mechanical", 2, "B", 9200002215L, "bhakti@gmail.com"));
        divy2B.put(16, new Student(16, "Pooja",     "Mechanical", 2, "B", 9200002216L, "pooja@gmail.com"));
        divy2B.put(17, new Student(17, "Kavya",     "Mechanical", 2, "B", 9200002217L, "kavya@gmail.com"));
        divy2B.put(18, new Student(18, "Rashmi",    "Mechanical", 2, "B", 9200002218L, "rashmi@gmail.com"));
        divy2B.put(19, new Student(19, "Neelam",    "Mechanical", 2, "B", 9200002219L, "neelam@gmail.com"));
        divy2B.put(20, new Student(20, "Sejal",     "Mechanical", 2, "B", 9200002220L, "sejal@gmail.com"));
        divy2B.put(21, new Student(21, "Mrudula",   "Mechanical", 2, "B", 9200002221L, "mrudula@gmail.com"));
        divy2B.put(22, new Student(22, "Aditi",     "Mechanical", 2, "B", 9200002222L, "aditi@gmail.com"));
        divy2B.put(23, new Student(23, "Tanisha",   "Mechanical", 2, "B", 9200002223L, "tanisha@gmail.com"));
        divy2B.put(24, new Student(24, "Rutuja",    "Mechanical", 2, "B", 9200002224L, "rutuja@gmail.com"));
        divy2B.put(25, new Student(25, "Shravani",  "Mechanical", 2, "B", 9200002225L, "shravani@gmail.com"));
        divy2B.put(26, new Student(26, "Prerna",    "Mechanical", 2, "B", 9200002226L, "prerna@gmail.com"));
        divy2B.put(27, new Student(27, "Nandini",   "Mechanical", 2, "B", 9200002227L, "nandini@gmail.com"));
        divy2B.put(28, new Student(28, "Suhani",    "Mechanical", 2, "B", 9200002228L, "suhani@gmail.com"));
        divy2B.put(29, new Student(29, "Ira",       "Mechanical", 2, "B", 9200002229L, "ira@gmail.com"));
        divy2B.put(30, new Student(30, "Ananya",    "Mechanical", 2, "B", 9200002230L, "ananya@gmail.com"));

        year2.put("A", divy2A);
        year2.put("B", divy2B);

        dept.put(2, year2);


        //================= Year 3 Mechanical department =================

        Map<String, Map<Integer, Student>> year3 = new HashMap<>();

        Map<Integer, Student> divy3A = new HashMap<>();

        divy3A.put(1,  new Student(1,  "Arjun",      "Mechanical", 3, "A", 9200003001L, "arjun@gmail.com"));
        divy3A.put(2,  new Student(2,  "Manoj",      "Mechanical", 3, "A", 9200003002L, "manoj@gmail.com"));
        divy3A.put(3,  new Student(3,  "Deepak",     "Mechanical", 3, "A", 9200003003L, "deepak@gmail.com"));
        divy3A.put(4,  new Student(4,  "Sagar",      "Mechanical", 3, "A", 9200003004L, "sagar@gmail.com"));
        divy3A.put(5,  new Student(5,  "Nilesh",     "Mechanical", 3, "A", 9200003005L, "nilesh@gmail.com"));
        divy3A.put(6,  new Student(6,  "Yogesh",     "Mechanical", 3, "A", 9200003006L, "yogesh@gmail.com"));
        divy3A.put(7,  new Student(7,  "Pranav",     "Mechanical", 3, "A", 9200003007L, "pranav@gmail.com"));
        divy3A.put(8,  new Student(8,  "Harshal",    "Mechanical", 3, "A", 9200003008L, "harshal@gmail.com"));
        divy3A.put(9,  new Student(9,  "Girish",     "Mechanical", 3, "A", 9200003009L, "girish@gmail.com"));
        divy3A.put(10, new Student(10, "Mahesh",     "Mechanical", 3, "A", 9200003010L, "mahesh@gmail.com"));
        divy3A.put(11, new Student(11, "Kiran",      "Mechanical", 3, "A", 9200003011L, "kiran@gmail.com"));
        divy3A.put(12, new Student(12, "Pankaj",     "Mechanical", 3, "A", 9200003012L, "pankaj@gmail.com"));
        divy3A.put(13, new Student(13, "Ramesh",     "Mechanical", 3, "A", 9200003013L, "ramesh@gmail.com"));
        divy3A.put(14, new Student(14, "Sunil",      "Mechanical", 3, "A", 9200003014L, "sunil@gmail.com"));
        divy3A.put(15, new Student(15, "Sachin",     "Mechanical", 3, "A", 9200003015L, "sachin@gmail.com"));
        divy3A.put(16, new Student(16, "Meenal",     "Mechanical", 3, "A", 9200003016L, "meenal@gmail.com"));
        divy3A.put(17, new Student(17, "Kritika",    "Mechanical", 3, "A", 9200003017L, "kritika@gmail.com"));
        divy3A.put(18, new Student(18, "Nikita",     "Mechanical", 3, "A", 9200003018L, "nikita@gmail.com"));
        divy3A.put(19, new Student(19, "Prachi",     "Mechanical", 3, "A", 9200003019L, "prachi@gmail.com"));
        divy3A.put(20, new Student(20, "Pallavi",   "Mechanical", 3, "A", 9200003020L, "pallavi@gmail.com"));
        divy3A.put(21, new Student(21, "Mansi",      "Mechanical", 3, "A", 9200003021L, "mansi@gmail.com"));
        divy3A.put(22, new Student(22, "Sonal",      "Mechanical", 3, "A", 9200003022L, "sonal@gmail.com"));
        divy3A.put(23, new Student(23, "Ruchita",    "Mechanical", 3, "A", 9200003023L, "ruchita@gmail.com"));
        divy3A.put(24, new Student(24, "Asmita",     "Mechanical", 3, "A", 9200003024L, "asmita@gmail.com"));
        divy3A.put(25, new Student(25, "Gayatri",   "Mechanical", 3, "A", 9200003025L, "gayatri@gmail.com"));
        divy3A.put(26, new Student(26, "Snehal",     "Mechanical", 3, "A", 9200003026L, "snehal@gmail.com"));
        divy3A.put(27, new Student(27, "Priti",      "Mechanical", 3, "A", 9200003027L, "priti@gmail.com"));
        divy3A.put(28, new Student(28, "Apeksha",   "Mechanical", 3, "A", 9200003028L, "apeksha@gmail.com"));
        divy3A.put(29, new Student(29, "Tejaswini",  "Mechanical", 3, "A", 9200003029L, "tejaswini@gmail.com"));
        divy3A.put(30, new Student(30, "Shraddha",   "Mechanical", 3, "A", 9200003030L, "shraddha@gmail.com"));


        Map<Integer, Student> divy3B = new HashMap<>();

        divy3B.put(1,  new Student(1,  "Rajat",      "Mechanical", 3, "B", 9200003101L, "rajat@gmail.com"));
        divy3B.put(2,  new Student(2,  "Kartik",     "Mechanical", 3, "B", 9200003102L, "kartik@gmail.com"));
        divy3B.put(3,  new Student(3,  "Aayush",     "Mechanical", 3, "B", 9200003103L, "aayush@gmail.com"));
        divy3B.put(4,  new Student(4,  "Siddhant",   "Mechanical", 3, "B", 9200003104L, "siddhant@gmail.com"));
        divy3B.put(5,  new Student(5,  "Anurag",     "Mechanical", 3, "B", 9200003105L, "anurag@gmail.com"));
        divy3B.put(6,  new Student(6,  "Tushar",     "Mechanical", 3, "B", 9200003106L, "tushar@gmail.com"));
        divy3B.put(7,  new Student(7,  "Hemant",     "Mechanical", 3, "B", 9200003107L, "hemant@gmail.com"));
        divy3B.put(8,  new Student(8,  "Shubham",    "Mechanical", 3, "B", 9200003108L, "shubham@gmail.com"));
        divy3B.put(9,  new Student(9,  "Darshan",    "Mechanical", 3, "B", 9200003109L, "darshan@gmail.com"));
        divy3B.put(10, new Student(10, "Sameer",     "Mechanical", 3, "B", 9200003110L, "sameer@gmail.com"));
        divy3B.put(11, new Student(11, "Ritika",     "Mechanical", 3, "B", 9200003111L, "ritika@gmail.com"));
        divy3B.put(12, new Student(12, "Sakshi",     "Mechanical", 3, "B", 9200003112L, "sakshi@gmail.com"));
        divy3B.put(13, new Student(13, "Ishita",     "Mechanical", 3, "B", 9200003113L, "ishita@gmail.com"));
        divy3B.put(14, new Student(14, "Aarushi",    "Mechanical", 3, "B", 9200003114L, "aarushi@gmail.com"));
        divy3B.put(15, new Student(15, "Bhakti",     "Mechanical", 3, "B", 9200003115L, "bhakti@gmail.com"));
        divy3B.put(16, new Student(16, "Pooja",      "Mechanical", 3, "B", 9200003116L, "pooja@gmail.com"));
        divy3B.put(17, new Student(17, "Kavya",      "Mechanical", 3, "B", 9200003117L, "kavya@gmail.com"));
        divy3B.put(18, new Student(18, "Rashmi",     "Mechanical", 3, "B", 9200003118L, "rashmi@gmail.com"));
        divy3B.put(19, new Student(19, "Neelam",     "Mechanical", 3, "B", 9200003119L, "neelam@gmail.com"));
        divy3B.put(20, new Student(20, "Sejal",      "Mechanical", 3, "B", 9200003120L, "sejal@gmail.com"));
        divy3B.put(21, new Student(21, "Mrudula",    "Mechanical", 3, "B", 9200003121L, "mrudula@gmail.com"));
        divy3B.put(22, new Student(22, "Aditi",      "Mechanical", 3, "B", 9200003122L, "aditi@gmail.com"));
        divy3B.put(23, new Student(23, "Tanisha",    "Mechanical", 3, "B", 9200003123L, "tanisha@gmail.com"));
        divy3B.put(24, new Student(24, "Rutuja",     "Mechanical", 3, "B", 9200003124L, "rutuja@gmail.com"));
        divy3B.put(25, new Student(25, "Shravani",   "Mechanical", 3, "B", 9200003125L, "shravani@gmail.com"));
        divy3B.put(26, new Student(26, "Prerna",     "Mechanical", 3, "B", 9200003126L, "prerna@gmail.com"));
        divy3B.put(27, new Student(27, "Nandini",    "Mechanical", 3, "B", 9200003127L, "nandini@gmail.com"));
        divy3B.put(28, new Student(28, "Suhani",     "Mechanical", 3, "B", 9200003128L, "suhani@gmail.com"));
        divy3B.put(29, new Student(29, "Ira",        "Mechanical", 3, "B", 9200003129L, "ira@gmail.com"));
        divy3B.put(30, new Student(30, "Ananya",     "Mechanical", 3, "B", 9200003130L, "ananya@gmail.com"));

        year3.put("A", divy3A);
        year3.put("B", divy3B);

        dept.put(3, year3);

        //================= Year 4 Mechanical department =================
        Map<String, Map<Integer, Student>> year4 = new HashMap<>();

        Map<Integer, Student> divy4A = new HashMap<>();

        divy4A.put(1,  new Student(1,  "Rakesh",     "Mechanical", 4, "A", 9200004001L, "rakesh@gmail.com"));
        divy4A.put(2,  new Student(2,  "Dinesh",     "Mechanical", 4, "A", 9200004002L, "dinesh@gmail.com"));
        divy4A.put(3,  new Student(3,  "Mukesh",     "Mechanical", 4, "A", 9200004003L, "mukesh@gmail.com"));
        divy4A.put(4,  new Student(4,  "Rajesh",     "Mechanical", 4, "A", 9200004004L, "rajesh@gmail.com"));
        divy4A.put(5,  new Student(5,  "Naresh",     "Mechanical", 4, "A", 9200004005L, "naresh@gmail.com"));
        divy4A.put(6,  new Student(6,  "Sanjay",     "Mechanical", 4, "A", 9200004006L, "sanjay@gmail.com"));
        divy4A.put(7,  new Student(7,  "Vivek",      "Mechanical", 4, "A", 9200004007L, "vivek@gmail.com"));
        divy4A.put(8,  new Student(8,  "Ashish",     "Mechanical", 4, "A", 9200004008L, "ashish@gmail.com"));
        divy4A.put(9,  new Student(9,  "Abhijit",    "Mechanical", 4, "A", 9200004009L, "abhijit@gmail.com"));
        divy4A.put(10, new Student(10, "Siddharth",  "Mechanical", 4, "A", 9200004010L, "siddharth@gmail.com"));
        divy4A.put(11, new Student(11, "Nitin",      "Mechanical", 4, "A", 9200004011L, "nitin@gmail.com"));
        divy4A.put(12, new Student(12, "Pravin",     "Mechanical", 4, "A", 9200004012L, "pravin@gmail.com"));
        divy4A.put(13, new Student(13, "Shailesh",   "Mechanical", 4, "A", 9200004013L, "shailesh@gmail.com"));
        divy4A.put(14, new Student(14, "Amol",       "Mechanical", 4, "A", 9200004014L, "amol@gmail.com"));
        divy4A.put(15, new Student(15, "Swapnil",    "Mechanical", 4, "A", 9200004015L, "swapnil@gmail.com"));
        divy4A.put(16, new Student(16, "Pallavi",    "Mechanical", 4, "A", 9200004016L, "pallavi@gmail.com"));
        divy4A.put(17, new Student(17, "Shubhangi",  "Mechanical", 4, "A", 9200004017L, "shubhangi@gmail.com"));
        divy4A.put(18, new Student(18, "Madhuri",    "Mechanical", 4, "A", 9200004018L, "madhuri@gmail.com"));
        divy4A.put(19, new Student(19, "Vidya",      "Mechanical", 4, "A", 9200004019L, "vidya@gmail.com"));
        divy4A.put(20, new Student(20, "Jyoti",      "Mechanical", 4, "A", 9200004020L, "jyoti@gmail.com"));
        divy4A.put(21, new Student(21, "Namrata",    "Mechanical", 4, "A", 9200004021L, "namrata@gmail.com"));
        divy4A.put(22, new Student(22, "Snehal",     "Mechanical", 4, "A", 9200004022L, "snehal@gmail.com"));
        divy4A.put(23, new Student(23, "Poonam",     "Mechanical", 4, "A", 9200004023L, "poonam@gmail.com"));
        divy4A.put(24, new Student(24, "Kavita",     "Mechanical", 4, "A", 9200004024L, "kavita@gmail.com"));
        divy4A.put(25, new Student(25, "Manisha",    "Mechanical", 4, "A", 9200004025L, "manisha@gmail.com"));
        divy4A.put(26, new Student(26, "Rashmi",     "Mechanical", 4, "A", 9200004026L, "rashmi@gmail.com"));
        divy4A.put(27, new Student(27, "Megha",      "Mechanical", 4, "A", 9200004027L, "megha@gmail.com"));
        divy4A.put(28, new Student(28, "Aarti",      "Mechanical", 4, "A", 9200004028L, "aarti@gmail.com"));
        divy4A.put(29, new Student(29, "Shraddha",   "Mechanical", 4, "A", 9200004029L, "shraddha@gmail.com"));
        divy4A.put(30, new Student(30, "Sonal",      "Mechanical", 4, "A", 9200004030L, "sonal@gmail.com"));

        Map<Integer, Student> divy4B = new HashMap<>();

        divy4B.put(1,  new Student(1,  "Kunal",      "Mechanical", 4, "B", 9200004101L, "kunal@gmail.com"));
        divy4B.put(2,  new Student(2,  "Harshad",    "Mechanical", 4, "B", 9200004102L, "harshad@gmail.com"));
        divy4B.put(3,  new Student(3,  "Prasad",     "Mechanical", 4, "B", 9200004103L, "prasad@gmail.com"));
        divy4B.put(4,  new Student(4,  "Sameer",     "Mechanical", 4, "B", 9200004104L, "sameer@gmail.com"));
        divy4B.put(5,  new Student(5,  "Tejas",      "Mechanical", 4, "B", 9200004105L, "tejas@gmail.com"));
        divy4B.put(6,  new Student(6,  "Yash",       "Mechanical", 4, "B", 9200004106L, "yash@gmail.com"));
        divy4B.put(7,  new Student(7,  "Aditya",     "Mechanical", 4, "B", 9200004107L, "aditya@gmail.com"));
        divy4B.put(8,  new Student(8,  "Omkar",      "Mechanical", 4, "B", 9200004108L, "omkar@gmail.com"));
        divy4B.put(9,  new Student(9,  "Rohit",      "Mechanical", 4, "B", 9200004109L, "rohit@gmail.com"));
        divy4B.put(10, new Student(10, "Saurabh",    "Mechanical", 4, "B", 9200004110L, "saurabh@gmail.com"));
        divy4B.put(11, new Student(11, "Ankita",     "Mechanical", 4, "B", 9200004111L, "ankita@gmail.com"));
        divy4B.put(12, new Student(12, "Ritu",       "Mechanical", 4, "B", 9200004112L, "ritu@gmail.com"));
        divy4B.put(13, new Student(13, "Nupur",      "Mechanical", 4, "B", 9200004113L, "nupur@gmail.com"));
        divy4B.put(14, new Student(14, "Sakshi",     "Mechanical", 4, "B", 9200004114L, "sakshi@gmail.com"));
        divy4B.put(15, new Student(15, "Ishita",     "Mechanical", 4, "B", 9200004115L, "ishita@gmail.com"));
        divy4B.put(16, new Student(16, "Aarushi",    "Mechanical", 4, "B", 9200004116L, "aarushi@gmail.com"));
        divy4B.put(17, new Student(17, "Bhavana",    "Mechanical", 4, "B", 9200004117L, "bhavana@gmail.com"));
        divy4B.put(18, new Student(18, "Priti",      "Mechanical", 4, "B", 9200004118L, "priti@gmail.com"));
        divy4B.put(19, new Student(19, "Neha",       "Mechanical", 4, "B", 9200004119L, "neha@gmail.com"));
        divy4B.put(20, new Student(20, "Riya",       "Mechanical", 4, "B", 9200004120L, "riya@gmail.com"));
        divy4B.put(21, new Student(21, "Komal",      "Mechanical", 4, "B", 9200004121L, "komal@gmail.com"));
        divy4B.put(22, new Student(22, "Mayuri",     "Mechanical", 4, "B", 9200004122L, "mayuri@gmail.com"));
        divy4B.put(23, new Student(23, "Isha",       "Mechanical", 4, "B", 9200004123L, "isha@gmail.com"));
        divy4B.put(24, new Student(24, "Sonali",     "Mechanical", 4, "B", 9200004124L, "sonali@gmail.com"));
        divy4B.put(25, new Student(25, "Dipali",     "Mechanical", 4, "B", 9200004125L, "dipali@gmail.com"));
        divy4B.put(26, new Student(26, "Kalyani",    "Mechanical", 4, "B", 9200004126L, "kalyani@gmail.com"));
        divy4B.put(27, new Student(27, "Rupali",     "Mechanical", 4, "B", 9200004127L, "rupali@gmail.com"));
        divy4B.put(28, new Student(28, "Aishwarya",  "Mechanical", 4, "B", 9200004128L, "aishwarya@gmail.com"));
        divy4B.put(29, new Student(29, "Shreya",     "Mechanical", 4, "B", 9200004129L, "shreya@gmail.com"));
        divy4B.put(30, new Student(30, "Anita",      "Mechanical", 4, "B", 9200004130L, "anita@gmail.com"));

        year4.put("A", divy4A);
        year4.put("B", divy4B);

        dept.put(4, year4);

        return dept;
    }

    // ================= ENTC =================
    private static Map<Integer, Map<String, Map<Integer, Student>>> createENTCDept() {
        Map<Integer, Map<String, Map<Integer, Student>>> dept = new HashMap<>();

        //================= Year 1 ENTC department =================

        Map<String, Map<Integer, Student>> year1 = new HashMap<>();
        
        Map<Integer, Student> divy1A = new HashMap<>();

        divy1A.put(1,  new Student(1,  "Adarsh",     "ENTC", 1, "A", 9300001001L, "adarsh@gmail.com"));
        divy1A.put(2,  new Student(2,  "Nikhil",     "ENTC", 1, "A", 9300001002L, "nikhil@gmail.com"));
        divy1A.put(3,  new Student(3,  "Karan",      "ENTC", 1, "A", 9300001003L, "karan@gmail.com"));
        divy1A.put(4,  new Student(4,  "Varun",      "ENTC", 1, "A", 9300001004L, "varun@gmail.com"));
        divy1A.put(5,  new Student(5,  "Mohit",      "ENTC", 1, "A", 9300001005L, "mohit@gmail.com"));
        divy1A.put(6,  new Student(6,  "Ritesh",     "ENTC", 1, "A", 9300001006L, "ritesh@gmail.com"));
        divy1A.put(7,  new Student(7,  "Sahil",      "ENTC", 1, "A", 9300001007L, "sahil@gmail.com"));
        divy1A.put(8,  new Student(8,  "Umesh",      "ENTC", 1, "A", 9300001008L, "umesh@gmail.com"));
        divy1A.put(9,  new Student(9,  "Vishal",     "ENTC", 1, "A", 9300001009L, "vishal@gmail.com"));
        divy1A.put(10, new Student(10, "Rohankumar","ENTC", 1, "A", 9300001010L, "rohankumar@gmail.com"));
        divy1A.put(11, new Student(11, "Snehal",     "ENTC", 1, "A", 9300001011L, "snehal@gmail.com"));
        divy1A.put(12, new Student(12, "Prajakta",   "ENTC", 1, "A", 9300001012L, "prajakta@gmail.com"));
        divy1A.put(13, new Student(13, "Sakshi",     "ENTC", 1, "A", 9300001013L, "sakshi@gmail.com"));
        divy1A.put(14, new Student(14, "Rutuja",     "ENTC", 1, "A", 9300001014L, "rutuja@gmail.com"));
        divy1A.put(15, new Student(15, "Kalyani",    "ENTC", 1, "A", 9300001015L, "kalyani@gmail.com"));
        divy1A.put(16, new Student(16, "Anushka",    "ENTC", 1, "A", 9300001016L, "anushka@gmail.com"));
        divy1A.put(17, new Student(17, "Ishwari",    "ENTC", 1, "A", 9300001017L, "ishwari@gmail.com"));
        divy1A.put(18, new Student(18, "Mrunal",     "ENTC", 1, "A", 9300001018L, "mrunal@gmail.com"));
        divy1A.put(19, new Student(19, "Pallavi",    "ENTC", 1, "A", 9300001019L, "pallavi@gmail.com"));
        divy1A.put(20, new Student(20, "Shivani",    "ENTC", 1, "A", 9300001020L, "shivani@gmail.com"));
        divy1A.put(21, new Student(21, "Aditi",      "ENTC", 1, "A", 9300001021L, "aditi@gmail.com"));
        divy1A.put(22, new Student(22, "Bhagyashree","ENTC", 1, "A", 9300001022L, "bhagyashree@gmail.com"));
        divy1A.put(23, new Student(23, "Tanvi",      "ENTC", 1, "A", 9300001023L, "tanvi@gmail.com"));
        divy1A.put(24, new Student(24, "Tejal",      "ENTC", 1, "A", 9300001024L, "tejal@gmail.com"));
        divy1A.put(25, new Student(25, "Pooja",      "ENTC", 1, "A", 9300001025L, "pooja@gmail.com"));
        divy1A.put(26, new Student(26, "Neha",       "ENTC", 1, "A", 9300001026L, "neha@gmail.com"));
        divy1A.put(27, new Student(27, "Shruti",     "ENTC", 1, "A", 9300001027L, "shruti@gmail.com"));
        divy1A.put(28, new Student(28, "Komal",      "ENTC", 1, "A", 9300001028L, "komal@gmail.com"));
        divy1A.put(29, new Student(29, "Riya",       "ENTC", 1, "A", 9300001029L, "riya@gmail.com"));
        divy1A.put(30, new Student(30, "Vaishnavi",  "ENTC", 1, "A", 9300001030L, "vaishnavi@gmail.com"));

        Map<Integer, Student> divy1B = new HashMap<>();

        divy1B.put(1,  new Student(1,  "Atharva",    "ENTC", 1, "B", 9300001101L, "atharva@gmail.com"));
        divy1B.put(2,  new Student(2,  "Shreyas",    "ENTC", 1, "B", 9300001102L, "shreyas@gmail.com"));
        divy1B.put(3,  new Student(3,  "Parth",      "ENTC", 1, "B", 9300001103L, "parth@gmail.com"));
        divy1B.put(4,  new Student(4,  "Hrishikesh", "ENTC", 1, "B", 9300001104L, "hrishikesh@gmail.com"));
        divy1B.put(5,  new Student(5,  "Mayur",      "ENTC", 1, "B", 9300001105L, "mayur@gmail.com"));
        divy1B.put(6,  new Student(6,  "Rohan",      "ENTC", 1, "B", 9300001106L, "rohan@gmail.com"));
        divy1B.put(7,  new Student(7,  "Omkar",      "ENTC", 1, "B", 9300001107L, "omkar@gmail.com"));
        divy1B.put(8,  new Student(8,  "Suyash",     "ENTC", 1, "B", 9300001108L, "suyash@gmail.com"));
        divy1B.put(9,  new Student(9,  "Abhishek",   "ENTC", 1, "B", 9300001109L, "abhishek@gmail.com"));
        divy1B.put(10, new Student(10, "Prathamesh","ENTC", 1, "B", 9300001110L, "prathamesh@gmail.com"));
        divy1B.put(11, new Student(11, "Aishwarya",  "ENTC", 1, "B", 9300001111L, "aishwarya@gmail.com"));
        divy1B.put(12, new Student(12, "Samruddhi",  "ENTC", 1, "B", 9300001112L, "samruddhi@gmail.com"));
        divy1B.put(13, new Student(13, "Rucha",      "ENTC", 1, "B", 9300001113L, "rucha@gmail.com"));
        divy1B.put(14, new Student(14, "Apurva",     "ENTC", 1, "B", 9300001114L, "apurva@gmail.com"));
        divy1B.put(15, new Student(15, "Nandini",    "ENTC", 1, "B", 9300001115L, "nandini@gmail.com"));
        divy1B.put(16, new Student(16, "Kavya",      "ENTC", 1, "B", 9300001116L, "kavya@gmail.com"));
        divy1B.put(17, new Student(17, "Rashmi",     "ENTC", 1, "B", 9300001117L, "rashmi@gmail.com"));
        divy1B.put(18, new Student(18, "Megha",      "ENTC", 1, "B", 9300001118L, "megha@gmail.com"));
        divy1B.put(19, new Student(19, "Sonam",      "ENTC", 1, "B", 9300001119L, "sonam@gmail.com"));
        divy1B.put(20, new Student(20, "Isha",       "ENTC", 1, "B", 9300001120L, "isha@gmail.com"));
        divy1B.put(21, new Student(21, "Priti",      "ENTC", 1, "B", 9300001121L, "priti@gmail.com"));
        divy1B.put(22, new Student(22, "Mansi",      "ENTC", 1, "B", 9300001122L, "mansi@gmail.com"));
        divy1B.put(23, new Student(23, "Sonal",      "ENTC", 1, "B", 9300001123L, "sonal@gmail.com"));
        divy1B.put(24, new Student(24, "Rupali",     "ENTC", 1, "B", 9300001124L, "rupali@gmail.com"));
        divy1B.put(25, new Student(25, "Dipali",     "ENTC", 1, "B", 9300001125L, "dipali@gmail.com"));
        divy1B.put(26, new Student(26, "Kalyani",    "ENTC", 1, "B", 9300001126L, "kalyani@gmail.com"));
        divy1B.put(27, new Student(27, "Shraddha",   "ENTC", 1, "B", 9300001127L, "shraddha@gmail.com"));
        divy1B.put(28, new Student(28, "Tejaswini",  "ENTC", 1, "B", 9300001128L, "tejaswini@gmail.com"));
        divy1B.put(29, new Student(29, "Aarti",      "ENTC", 1, "B", 9300001129L, "aarti@gmail.com"));
        divy1B.put(30, new Student(30, "Anita",      "ENTC", 1, "B", 9300001130L, "anita@gmail.com"));

        year1.put("A", divy1A);
        year1.put("B", divy1B);

        dept.put(1, year1);


        //================= Year 2 ENTC department ==================

        Map<String, Map<Integer, Student>> year2 = new HashMap<>();

        Map<Integer, Student> divy2A = new HashMap<>();

        divy2A.put(1,  new Student(1,  "Aman",        "ENTC", 2, "A", 9300002001L, "aman@gmail.com"));
        divy2A.put(2,  new Student(2,  "Rohit",       "ENTC", 2, "A", 9300002002L, "rohit@gmail.com"));
        divy2A.put(3,  new Student(3,  "Saurabh",     "ENTC", 2, "A", 9300002003L, "saurabh@gmail.com"));
        divy2A.put(4,  new Student(4,  "Kunal",       "ENTC", 2, "A", 9300002004L, "kunal@gmail.com"));
        divy2A.put(5,  new Student(5,  "Aditya",      "ENTC", 2, "A", 9300002005L, "aditya@gmail.com"));
        divy2A.put(6,  new Student(6,  "Nitin",       "ENTC", 2, "A", 9300002006L, "nitin@gmail.com"));
        divy2A.put(7,  new Student(7,  "Swapnil",     "ENTC", 2, "A", 9300002007L, "swapnil@gmail.com"));
        divy2A.put(8,  new Student(8,  "Prasad",      "ENTC", 2, "A", 9300002008L, "prasad@gmail.com"));
        divy2A.put(9,  new Student(9,  "Yash",        "ENTC", 2, "A", 9300002009L, "yash@gmail.com"));
        divy2A.put(10, new Student(10, "Omkar",       "ENTC", 2, "A", 9300002010L, "omkar@gmail.com"));
        divy2A.put(11, new Student(11, "Sneha",       "ENTC", 2, "A", 9300002011L, "sneha@gmail.com"));
        divy2A.put(12, new Student(12, "Neha",        "ENTC", 2, "A", 9300002012L, "neha@gmail.com"));
        divy2A.put(13, new Student(13, "Prachi",      "ENTC", 2, "A", 9300002013L, "prachi@gmail.com"));
        divy2A.put(14, new Student(14, "Rutuja",      "ENTC", 2, "A", 9300002014L, "rutuja@gmail.com"));
        divy2A.put(15, new Student(15, "Kiran",       "ENTC", 2, "A", 9300002015L, "kiran@gmail.com"));
        divy2A.put(16, new Student(16, "Madhuri",     "ENTC", 2, "A", 9300002016L, "madhuri@gmail.com"));
        divy2A.put(17, new Student(17, "Ankita",      "ENTC", 2, "A", 9300002017L, "ankita@gmail.com"));
        divy2A.put(18, new Student(18, "Ishwari",     "ENTC", 2, "A", 9300002018L, "ishwari@gmail.com"));
        divy2A.put(19, new Student(19, "Pallavi",     "ENTC", 2, "A", 9300002019L, "pallavi@gmail.com"));
        divy2A.put(20, new Student(20, "Shivani",     "ENTC", 2, "A", 9300002020L, "shivani@gmail.com"));
        divy2A.put(21, new Student(21, "Aditi",       "ENTC", 2, "A", 9300002021L, "aditi@gmail.com"));
        divy2A.put(22, new Student(22, "Bhagyashree", "ENTC", 2, "A", 9300002022L, "bhagyashree@gmail.com"));
        divy2A.put(23, new Student(23, "Tanvi",       "ENTC", 2, "A", 9300002023L, "tanvi@gmail.com"));
        divy2A.put(24, new Student(24, "Tejal",       "ENTC", 2, "A", 9300002024L, "tejal@gmail.com"));
        divy2A.put(25, new Student(25, "Pooja",       "ENTC", 2, "A", 9300002025L, "pooja@gmail.com"));
        divy2A.put(26, new Student(26, "Riya",        "ENTC", 2, "A", 9300002026L, "riya@gmail.com"));
        divy2A.put(27, new Student(27, "Vaishnavi",   "ENTC", 2, "A", 9300002027L, "vaishnavi@gmail.com"));
        divy2A.put(28, new Student(28, "Shruti",      "ENTC", 2, "A", 9300002028L, "shruti@gmail.com"));
        divy2A.put(29, new Student(29, "Komal",       "ENTC", 2, "A", 9300002029L, "komal@gmail.com"));
        divy2A.put(30, new Student(30, "Anita",       "ENTC", 2, "A", 9300002030L, "anita@gmail.com"));

        Map<Integer, Student> divy2B = new HashMap<>();

        divy2B.put(1,  new Student(1,  "Atharva",     "ENTC", 2, "B", 9300002101L, "atharva@gmail.com"));
        divy2B.put(2,  new Student(2,  "Shreyas",     "ENTC", 2, "B", 9300002102L, "shreyas@gmail.com"));
        divy2B.put(3,  new Student(3,  "Parth",       "ENTC", 2, "B", 9300002103L, "parth@gmail.com"));
        divy2B.put(4,  new Student(4,  "Hrishikesh",  "ENTC", 2, "B", 9300002104L, "hrishikesh@gmail.com"));
        divy2B.put(5,  new Student(5,  "Mayur",       "ENTC", 2, "B", 9300002105L, "mayur@gmail.com"));
        divy2B.put(6,  new Student(6,  "Rohan",       "ENTC", 2, "B", 9300002106L, "rohan@gmail.com"));
        divy2B.put(7,  new Student(7,  "Suyash",      "ENTC", 2, "B", 9300002107L, "suyash@gmail.com"));
        divy2B.put(8,  new Student(8,  "Abhishek",    "ENTC", 2, "B", 9300002108L, "abhishek@gmail.com"));
        divy2B.put(9,  new Student(9,  "Prathamesh",  "ENTC", 2, "B", 9300002109L, "prathamesh@gmail.com"));
        divy2B.put(10, new Student(10, "Ameya",       "ENTC", 2, "B", 9300002110L, "ameya@gmail.com"));
        divy2B.put(11, new Student(11, "Aishwarya",   "ENTC", 2, "B", 9300002111L, "aishwarya@gmail.com"));
        divy2B.put(12, new Student(12, "Samruddhi",   "ENTC", 2, "B", 9300002112L, "samruddhi@gmail.com"));
        divy2B.put(13, new Student(13, "Rucha",       "ENTC", 2, "B", 9300002113L, "rucha@gmail.com"));
        divy2B.put(14, new Student(14, "Apurva",      "ENTC", 2, "B", 9300002114L, "apurva@gmail.com"));
        divy2B.put(15, new Student(15, "Nandini",     "ENTC", 2, "B", 9300002115L, "nandini@gmail.com"));
        divy2B.put(16, new Student(16, "Kavya",       "ENTC", 2, "B", 9300002116L, "kavya@gmail.com"));
        divy2B.put(17, new Student(17, "Rashmi",      "ENTC", 2, "B", 9300002117L, "rashmi@gmail.com"));
        divy2B.put(18, new Student(18, "Megha",       "ENTC", 2, "B", 9300002118L, "megha@gmail.com"));
        divy2B.put(19, new Student(19, "Sonam",       "ENTC", 2, "B", 9300002119L, "sonam@gmail.com"));
        divy2B.put(20, new Student(20, "Isha",        "ENTC", 2, "B", 9300002120L, "isha@gmail.com"));
        divy2B.put(21, new Student(21, "Priti",       "ENTC", 2, "B", 9300002121L, "priti@gmail.com"));
        divy2B.put(22, new Student(22, "Mansi",       "ENTC", 2, "B", 9300002122L, "mansi@gmail.com"));
        divy2B.put(23, new Student(23, "Sonal",       "ENTC", 2, "B", 9300002123L, "sonal@gmail.com"));
        divy2B.put(24, new Student(24, "Rupali",      "ENTC", 2, "B", 9300002124L, "rupali@gmail.com"));
        divy2B.put(25, new Student(25, "Dipali",      "ENTC", 2, "B", 9300002125L, "dipali@gmail.com"));
        divy2B.put(26, new Student(26, "Kalyani",     "ENTC", 2, "B", 9300002126L, "kalyani@gmail.com"));
        divy2B.put(27, new Student(27, "Shraddha",    "ENTC", 2, "B", 9300002127L, "shraddha@gmail.com"));
        divy2B.put(28, new Student(28, "Tejaswini",   "ENTC", 2, "B", 9300002128L, "tejaswini@gmail.com"));
        divy2B.put(29, new Student(29, "Aarti",       "ENTC", 2, "B", 9300002129L, "aarti@gmail.com"));
        divy2B.put(30, new Student(30, "Ananya",      "ENTC", 2, "B", 9300002130L, "ananya@gmail.com"));

        year2.put("A", divy2A);
        year2.put("B", divy2B);

        dept.put(2, year2);
    
        //================= Year 3 ENTC department ==================

        Map<String, Map<Integer, Student>> year3 = new HashMap<>();

        Map<Integer, Student> divy3A = new HashMap<>();

        divy3A.put(1,  new Student(1,  "Rohan",      "ENTC", 3, "A", 9300003001L, "rohan@gmail.com"));
        divy3A.put(2,  new Student(2,  "Saurabh",    "ENTC", 3, "A", 9300003002L, "saurabh@gmail.com"));
        divy3A.put(3,  new Student(3,  "Kunal",      "ENTC", 3, "A", 9300003003L, "kunal@gmail.com"));
        divy3A.put(4,  new Student(4,  "Aditya",     "ENTC", 3, "A", 9300003004L, "aditya@gmail.com"));
        divy3A.put(5,  new Student(5,  "Swapnil",    "ENTC", 3, "A", 9300003005L, "swapnil@gmail.com"));
        divy3A.put(6,  new Student(6,  "Nikhil",     "ENTC", 3, "A", 9300003006L, "nikhil@gmail.com"));
        divy3A.put(7,  new Student(7,  "Prasad",     "ENTC", 3, "A", 9300003007L, "prasad@gmail.com"));
        divy3A.put(8,  new Student(8,  "Omkar",      "ENTC", 3, "A", 9300003008L, "omkar@gmail.com"));
        divy3A.put(9,  new Student(9,  "Yash",       "ENTC", 3, "A", 9300003009L, "yash@gmail.com"));
        divy3A.put(10, new Student(10, "Ameya",      "ENTC", 3, "A", 9300003010L, "ameya@gmail.com"));
        divy3A.put(11, new Student(11, "Sneha",      "ENTC", 3, "A", 9300003011L, "sneha@gmail.com"));
        divy3A.put(12, new Student(12, "Neha",       "ENTC", 3, "A", 9300003012L, "neha@gmail.com"));
        divy3A.put(13, new Student(13, "Prachi",     "ENTC", 3, "A", 9300003013L, "prachi@gmail.com"));
        divy3A.put(14, new Student(14, "Rutuja",     "ENTC", 3, "A", 9300003014L, "rutuja@gmail.com"));
        divy3A.put(15, new Student(15, "Ankita",     "ENTC", 3, "A", 9300003015L, "ankita@gmail.com"));
        divy3A.put(16, new Student(16, "Ishwari",    "ENTC", 3, "A", 9300003016L, "ishwari@gmail.com"));
        divy3A.put(17, new Student(17, "Mrunal",     "ENTC", 3, "A", 9300003017L, "mrunal@gmail.com"));
        divy3A.put(18, new Student(18, "Pallavi",    "ENTC", 3, "A", 9300003018L, "pallavi@gmail.com"));
        divy3A.put(19, new Student(19, "Shivani",    "ENTC", 3, "A", 9300003019L, "shivani@gmail.com"));
        divy3A.put(20, new Student(20, "Aditi",      "ENTC", 3, "A", 9300003020L, "aditi@gmail.com"));
        divy3A.put(21, new Student(21, "Bhagyashree","ENTC", 3, "A", 9300003021L, "bhagyashree@gmail.com"));
        divy3A.put(22, new Student(22, "Tanvi",      "ENTC", 3, "A", 9300003022L, "tanvi@gmail.com"));
        divy3A.put(23, new Student(23, "Tejal",      "ENTC", 3, "A", 9300003023L, "tejal@gmail.com"));
        divy3A.put(24, new Student(24, "Pooja",      "ENTC", 3, "A", 9300003024L, "pooja@gmail.com"));
        divy3A.put(25, new Student(25, "Riya",       "ENTC", 3, "A", 9300003025L, "riya@gmail.com"));
        divy3A.put(26, new Student(26, "Vaishnavi",  "ENTC", 3, "A", 9300003026L, "vaishnavi@gmail.com"));
        divy3A.put(27, new Student(27, "Shruti",     "ENTC", 3, "A", 9300003027L, "shruti@gmail.com"));
        divy3A.put(28, new Student(28, "Komal",      "ENTC", 3, "A", 9300003028L, "komal@gmail.com"));
        divy3A.put(29, new Student(29, "Anita",      "ENTC", 3, "A", 9300003029L, "anita@gmail.com"));
        divy3A.put(30, new Student(30, "Kalyani",    "ENTC", 3, "A", 9300003030L, "kalyani@gmail.com"));

        Map<Integer, Student> divy3B = new HashMap<>();

        divy3B.put(1,  new Student(1,  "Atharva",    "ENTC", 3, "B", 9300003101L, "atharva@gmail.com"));
        divy3B.put(2,  new Student(2,  "Shreyas",    "ENTC", 3, "B", 9300003102L, "shreyas@gmail.com"));
        divy3B.put(3,  new Student(3,  "Parth",      "ENTC", 3, "B", 9300003103L, "parth@gmail.com"));
        divy3B.put(4,  new Student(4,  "Hrishikesh", "ENTC", 3, "B", 9300003104L, "hrishikesh@gmail.com"));
        divy3B.put(5,  new Student(5,  "Mayur",      "ENTC", 3, "B", 9300003105L, "mayur@gmail.com"));
        divy3B.put(6,  new Student(6,  "Ritesh",     "ENTC", 3, "B", 9300003106L, "ritesh@gmail.com"));
        divy3B.put(7,  new Student(7,  "Suyash",     "ENTC", 3, "B", 9300003107L, "suyash@gmail.com"));
        divy3B.put(8,  new Student(8,  "Abhishek",   "ENTC", 3, "B", 9300003108L, "abhishek@gmail.com"));
        divy3B.put(9,  new Student(9,  "Prathamesh","ENTC", 3, "B", 9300003109L, "prathamesh@gmail.com"));
        divy3B.put(10, new Student(10, "Amol",       "ENTC", 3, "B", 9300003110L, "amol@gmail.com"));
        divy3B.put(11, new Student(11, "Aishwarya",  "ENTC", 3, "B", 9300003111L, "aishwarya@gmail.com"));
        divy3B.put(12, new Student(12, "Samruddhi",  "ENTC", 3, "B", 9300003112L, "samruddhi@gmail.com"));
        divy3B.put(13, new Student(13, "Rucha",      "ENTC", 3, "B", 9300003113L, "rucha@gmail.com"));
        divy3B.put(14, new Student(14, "Apurva",     "ENTC", 3, "B", 9300003114L, "apurva@gmail.com"));
        divy3B.put(15, new Student(15, "Nandini",    "ENTC", 3, "B", 9300003115L, "nandini@gmail.com"));
        divy3B.put(16, new Student(16, "Kavya",      "ENTC", 3, "B", 9300003116L, "kavya@gmail.com"));
        divy3B.put(17, new Student(17, "Rashmi",     "ENTC", 3, "B", 9300003117L, "rashmi@gmail.com"));
        divy3B.put(18, new Student(18, "Megha",      "ENTC", 3, "B", 9300003118L, "megha@gmail.com"));
        divy3B.put(19, new Student(19, "Sonam",      "ENTC", 3, "B", 9300003119L, "sonam@gmail.com"));
        divy3B.put(20, new Student(20, "Isha",       "ENTC", 3, "B", 9300003120L, "isha@gmail.com"));
        divy3B.put(21, new Student(21, "Priti",      "ENTC", 3, "B", 9300003121L, "priti@gmail.com"));
        divy3B.put(22, new Student(22, "Mansi",      "ENTC", 3, "B", 9300003122L, "mansi@gmail.com"));
        divy3B.put(23, new Student(23, "Sonal",      "ENTC", 3, "B", 9300003123L, "sonal@gmail.com"));
        divy3B.put(24, new Student(24, "Rupali",     "ENTC", 3, "B", 9300003124L, "rupali@gmail.com"));
        divy3B.put(25, new Student(25, "Dipali",     "ENTC", 3, "B", 9300003125L, "dipali@gmail.com"));
        divy3B.put(26, new Student(26, "Shraddha",   "ENTC", 3, "B", 9300003126L, "shraddha@gmail.com"));
        divy3B.put(27, new Student(27, "Tejaswini",  "ENTC", 3, "B", 9300003127L, "tejaswini@gmail.com"));
        divy3B.put(28, new Student(28, "Aarti",      "ENTC", 3, "B", 9300003128L, "aarti@gmail.com"));
        divy3B.put(29, new Student(29, "Ananya",     "ENTC", 3, "B", 9300003129L, "ananya@gmail.com"));
        divy3B.put(30, new Student(30, "Snehal",     "ENTC", 3, "B", 9300003130L, "snehal@gmail.com"));

        year3.put("A", divy3A);
        year3.put("B", divy3B);

        dept.put(3, year3);

        //================= Year 4 ENTC department ==================
        Map<String, Map<Integer, Student>> year4 = new HashMap<>();

        Map<Integer, Student> divy4A = new HashMap<>();

        divy4A.put(1,  new Student(1,  "Rajat",        "ENTC", 4, "A", 9300004001L, "rajat@gmail.com"));
        divy4A.put(2,  new Student(2,  "Ketan",        "ENTC", 4, "A", 9300004002L, "ketan@gmail.com"));
        divy4A.put(3,  new Student(3,  "Siddhesh",     "ENTC", 4, "A", 9300004003L, "siddhesh@gmail.com"));
        divy4A.put(4,  new Student(4,  "Pratik",       "ENTC", 4, "A", 9300004004L, "pratik@gmail.com"));
        divy4A.put(5,  new Student(5,  "Amogh",        "ENTC", 4, "A", 9300004005L, "amogh@gmail.com"));
        divy4A.put(6,  new Student(6,  "Suyog",        "ENTC", 4, "A", 9300004006L, "suyog@gmail.com"));
        divy4A.put(7,  new Student(7,  "Tejas",        "ENTC", 4, "A", 9300004007L, "tejas@gmail.com"));
        divy4A.put(8,  new Student(8,  "Atharv",       "ENTC", 4, "A", 9300004008L, "atharv@gmail.com"));
        divy4A.put(9,  new Student(9,  "Nishant",      "ENTC", 4, "A", 9300004009L, "nishant@gmail.com"));
        divy4A.put(10, new Student(10, "Yogesh",       "ENTC", 4, "A", 9300004010L, "yogesh@gmail.com"));
        divy4A.put(11, new Student(11, "Sneha",        "ENTC", 4, "A", 9300004011L, "sneha@gmail.com"));
        divy4A.put(12, new Student(12, "Neelam",       "ENTC", 4, "A", 9300004012L, "neelam@gmail.com"));
        divy4A.put(13, new Student(13, "Pallavi",      "ENTC", 4, "A", 9300004013L, "pallavi@gmail.com"));
        divy4A.put(14, new Student(14, "Rucha",        "ENTC", 4, "A", 9300004014L, "rucha@gmail.com"));
        divy4A.put(15, new Student(15, "Ankita",       "ENTC", 4, "A", 9300004015L, "ankita@gmail.com"));
        divy4A.put(16, new Student(16, "Mrunal",       "ENTC", 4, "A", 9300004016L, "mrunal@gmail.com"));
        divy4A.put(17, new Student(17, "Kiran",        "ENTC", 4, "A", 9300004017L, "kiran@gmail.com"));
        divy4A.put(18, new Student(18, "Prachi",       "ENTC", 4, "A", 9300004018L, "prachi@gmail.com"));
        divy4A.put(19, new Student(19, "Shivani",      "ENTC", 4, "A", 9300004019L, "shivani@gmail.com"));
        divy4A.put(20, new Student(20, "Aditi",        "ENTC", 4, "A", 9300004020L, "aditi@gmail.com"));
        divy4A.put(21, new Student(21, "Tanvi",        "ENTC", 4, "A", 9300004021L, "tanvi@gmail.com"));
        divy4A.put(22, new Student(22, "Tejal",        "ENTC", 4, "A", 9300004022L, "tejal@gmail.com"));
        divy4A.put(23, new Student(23, "Riya",         "ENTC", 4, "A", 9300004023L, "riya@gmail.com"));
        divy4A.put(24, new Student(24, "Vaishnavi",    "ENTC", 4, "A", 9300004024L, "vaishnavi@gmail.com"));
        divy4A.put(25, new Student(25, "Shruti",       "ENTC", 4, "A", 9300004025L, "shruti@gmail.com"));
        divy4A.put(26, new Student(26, "Komal",        "ENTC", 4, "A", 9300004026L, "komal@gmail.com"));
        divy4A.put(27, new Student(27, "Anita",        "ENTC", 4, "A", 9300004027L, "anita@gmail.com"));
        divy4A.put(28, new Student(28, "Kalyani",      "ENTC", 4, "A", 9300004028L, "kalyani@gmail.com"));
        divy4A.put(29, new Student(29, "Pooja",        "ENTC", 4, "A", 9300004029L, "pooja@gmail.com"));
        divy4A.put(30, new Student(30, "Bhagyashree",  "ENTC", 4, "A", 9300004030L, "bhagyashree@gmail.com"));

        Map<Integer, Student> divy4B = new HashMap<>();

        divy4B.put(1,  new Student(1,  "Shubham",      "ENTC", 4, "B", 9300004101L, "shubham@gmail.com"));
        divy4B.put(2,  new Student(2,  "Hrishikesh",   "ENTC", 4, "B", 9300004102L, "hrishikesh@gmail.com"));
        divy4B.put(3,  new Student(3,  "Mayur",        "ENTC", 4, "B", 9300004103L, "mayur@gmail.com"));
        divy4B.put(4,  new Student(4,  "Rohit",        "ENTC", 4, "B", 9300004104L, "rohit@gmail.com"));
        divy4B.put(5,  new Student(5,  "Abhishek",     "ENTC", 4, "B", 9300004105L, "abhishek@gmail.com"));
        divy4B.put(6,  new Student(6,  "Parth",        "ENTC", 4, "B", 9300004106L, "parth@gmail.com"));
        divy4B.put(7,  new Student(7,  "Suyash",       "ENTC", 4, "B", 9300004107L, "suyash@gmail.com"));
        divy4B.put(8,  new Student(8,  "Ritesh",       "ENTC", 4, "B", 9300004108L, "ritesh@gmail.com"));
        divy4B.put(9,  new Student(9,  "Prathamesh",  "ENTC", 4, "B", 9300004109L, "prathamesh@gmail.com"));
        divy4B.put(10, new Student(10, "Ameya",        "ENTC", 4, "B", 9300004110L, "ameya@gmail.com"));
        divy4B.put(11, new Student(11, "Aishwarya",    "ENTC", 4, "B", 9300004111L, "aishwarya@gmail.com"));
        divy4B.put(12, new Student(12, "Samruddhi",    "ENTC", 4, "B", 9300004112L, "samruddhi@gmail.com"));
        divy4B.put(13, new Student(13, "Rashmi",       "ENTC", 4, "B", 9300004113L, "rashmi@gmail.com"));
        divy4B.put(14, new Student(14, "Kavya",        "ENTC", 4, "B", 9300004114L, "kavya@gmail.com"));
        divy4B.put(15, new Student(15, "Nandini",      "ENTC", 4, "B", 9300004115L, "nandini@gmail.com"));
        divy4B.put(16, new Student(16, "Isha",         "ENTC", 4, "B", 9300004116L, "isha@gmail.com"));
        divy4B.put(17, new Student(17, "Mansi",        "ENTC", 4, "B", 9300004117L, "mansi@gmail.com"));
        divy4B.put(18, new Student(18, "Sonal",        "ENTC", 4, "B", 9300004118L, "sonal@gmail.com"));
        divy4B.put(19, new Student(19, "Rupali",       "ENTC", 4, "B", 9300004119L, "rupali@gmail.com"));
        divy4B.put(20, new Student(20, "Dipali",       "ENTC", 4, "B", 9300004120L, "dipali@gmail.com"));
        divy4B.put(21, new Student(21, "Shraddha",     "ENTC", 4, "B", 9300004121L, "shraddha@gmail.com"));
        divy4B.put(22, new Student(22, "Tejaswini",    "ENTC", 4, "B", 9300004122L, "tejaswini@gmail.com"));
        divy4B.put(23, new Student(23, "Aarti",        "ENTC", 4, "B", 9300004123L, "aarti@gmail.com"));
        divy4B.put(24, new Student(24, "Ananya",       "ENTC", 4, "B", 9300004124L, "ananya@gmail.com"));
        divy4B.put(25, new Student(25, "Snehal",       "ENTC", 4, "B", 9300004125L, "snehal@gmail.com"));
        divy4B.put(26, new Student(26, "Kalyani",      "ENTC", 4, "B", 9300004126L, "kalyani@gmail.com"));
        divy4B.put(27, new Student(27, "Priti",        "ENTC", 4, "B", 9300004127L, "priti@gmail.com"));
        divy4B.put(28, new Student(28, "Riya",         "ENTC", 4, "B", 9300004128L, "riya@gmail.com"));
        divy4B.put(29, new Student(29, "Anushka",      "ENTC", 4, "B", 9300004129L, "anushka@gmail.com"));
        divy4B.put(30, new Student(30, "Megha",        "ENTC", 4, "B", 9300004130L, "megha@gmail.com"));

        year4.put("A", divy4A);
        year4.put("B", divy4B);

        dept.put(4, year4);

        return dept;
    }

    // ================= ELECTRICAL =================
    private static Map<Integer, Map<String, Map<Integer, Student>>> createElectricalDept() {
        Map<Integer, Map<String, Map<Integer, Student>>> dept = new HashMap<>();

        Map<String, Map<Integer, Student>> year1 = new HashMap<>();
        
        Map<Integer, Student> divy1A = new HashMap<>();

        divy1A.put(1,  new Student(1,  "Aakash",     "Electrical", 1, "A", 9400001001L, "aakash@gmail.com"));
        divy1A.put(2,  new Student(2,  "Rahul",      "Electrical", 1, "A", 9400001002L, "rahul@gmail.com"));
        divy1A.put(3,  new Student(3,  "Nitin",      "Electrical", 1, "A", 9400001003L, "nitin@gmail.com"));
        divy1A.put(4,  new Student(4,  "Pranay",     "Electrical", 1, "A", 9400001004L, "pranay@gmail.com"));
        divy1A.put(5,  new Student(5,  "Sandeep",    "Electrical", 1, "A", 9400001005L, "sandeep@gmail.com"));
        divy1A.put(6,  new Student(6,  "Rohit",      "Electrical", 1, "A", 9400001006L, "rohit@gmail.com"));
        divy1A.put(7,  new Student(7,  "Amit",       "Electrical", 1, "A", 9400001007L, "amit@gmail.com"));
        divy1A.put(8,  new Student(8,  "Kunal",      "Electrical", 1, "A", 9400001008L, "kunal@gmail.com"));
        divy1A.put(9,  new Student(9,  "Shubham",    "Electrical", 1, "A", 9400001009L, "shubham@gmail.com"));
        divy1A.put(10, new Student(10, "Sagar",      "Electrical", 1, "A", 9400001010L, "sagar@gmail.com"));
        divy1A.put(11, new Student(11, "Pooja",      "Electrical", 1, "A", 9400001011L, "pooja@gmail.com"));
        divy1A.put(12, new Student(12, "Sneha",      "Electrical", 1, "A", 9400001012L, "sneha@gmail.com"));
        divy1A.put(13, new Student(13, "Neha",       "Electrical", 1, "A", 9400001013L, "neha@gmail.com"));
        divy1A.put(14, new Student(14, "Prachi",     "Electrical", 1, "A", 9400001014L, "prachi@gmail.com"));
        divy1A.put(15, new Student(15, "Rutuja",     "Electrical", 1, "A", 9400001015L, "rutuja@gmail.com"));
        divy1A.put(16, new Student(16, "Kiran",      "Electrical", 1, "A", 9400001016L, "kiran@gmail.com"));
        divy1A.put(17, new Student(17, "Ankita",     "Electrical", 1, "A", 9400001017L, "ankita@gmail.com"));
        divy1A.put(18, new Student(18, "Madhuri",    "Electrical", 1, "A", 9400001018L, "madhuri@gmail.com"));
        divy1A.put(19, new Student(19, "Shivani",    "Electrical", 1, "A", 9400001019L, "shivani@gmail.com"));
        divy1A.put(20, new Student(20, "Aditi",      "Electrical", 1, "A", 9400001020L, "aditi@gmail.com"));
        divy1A.put(21, new Student(21, "Tanvi",      "Electrical", 1, "A", 9400001021L, "tanvi@gmail.com"));
        divy1A.put(22, new Student(22, "Tejal",      "Electrical", 1, "A", 9400001022L, "tejal@gmail.com"));
        divy1A.put(23, new Student(23, "Riya",       "Electrical", 1, "A", 9400001023L, "riya@gmail.com"));
        divy1A.put(24, new Student(24, "Vaishnavi",  "Electrical", 1, "A", 9400001024L, "vaishnavi@gmail.com"));
        divy1A.put(25, new Student(25, "Shruti",     "Electrical", 1, "A", 9400001025L, "shruti@gmail.com"));
        divy1A.put(26, new Student(26, "Komal",      "Electrical", 1, "A", 9400001026L, "komal@gmail.com"));
        divy1A.put(27, new Student(27, "Anita",      "Electrical", 1, "A", 9400001027L, "anita@gmail.com"));
        divy1A.put(28, new Student(28, "Kalyani",    "Electrical", 1, "A", 9400001028L, "kalyani@gmail.com"));
        divy1A.put(29, new Student(29, "Pallavi",    "Electrical", 1, "A", 9400001029L, "pallavi@gmail.com"));
        divy1A.put(30, new Student(30, "Bhagyashree","Electrical", 1, "A", 9400001030L, "bhagyashree@gmail.com"));


        Map<Integer, Student> divy1B = new HashMap<>();

        divy1B.put(1,  new Student(1,  "Atharva",    "Electrical", 1, "B", 9400001101L, "atharva@gmail.com"));
        divy1B.put(2,  new Student(2,  "Shreyas",    "Electrical", 1, "B", 9400001102L, "shreyas@gmail.com"));
        divy1B.put(3,  new Student(3,  "Parth",      "Electrical", 1, "B", 9400001103L, "parth@gmail.com"));
        divy1B.put(4,  new Student(4,  "Hrishikesh", "Electrical", 1, "B", 9400001104L, "hrishikesh@gmail.com"));
        divy1B.put(5,  new Student(5,  "Mayur",      "Electrical", 1, "B", 9400001105L, "mayur@gmail.com"));
        divy1B.put(6,  new Student(6,  "Ritesh",     "Electrical", 1, "B", 9400001106L, "ritesh@gmail.com"));
        divy1B.put(7,  new Student(7,  "Suyash",     "Electrical", 1, "B", 9400001107L, "suyash@gmail.com"));
        divy1B.put(8,  new Student(8,  "Abhishek",   "Electrical", 1, "B", 9400001108L, "abhishek@gmail.com"));
        divy1B.put(9,  new Student(9,  "Prathamesh","Electrical", 1, "B", 9400001109L, "prathamesh@gmail.com"));
        divy1B.put(10, new Student(10, "Ameya",      "Electrical", 1, "B", 9400001110L, "ameya@gmail.com"));
        divy1B.put(11, new Student(11, "Aishwarya",  "Electrical", 1, "B", 9400001111L, "aishwarya@gmail.com"));
        divy1B.put(12, new Student(12, "Samruddhi",  "Electrical", 1, "B", 9400001112L, "samruddhi@gmail.com"));
        divy1B.put(13, new Student(13, "Rucha",      "Electrical", 1, "B", 9400001113L, "rucha@gmail.com"));
        divy1B.put(14, new Student(14, "Apurva",     "Electrical", 1, "B", 9400001114L, "apurva@gmail.com"));
        divy1B.put(15, new Student(15, "Nandini",    "Electrical", 1, "B", 9400001115L, "nandini@gmail.com"));
        divy1B.put(16, new Student(16, "Kavya",      "Electrical", 1, "B", 9400001116L, "kavya@gmail.com"));
        divy1B.put(17, new Student(17, "Rashmi",     "Electrical", 1, "B", 9400001117L, "rashmi@gmail.com"));
        divy1B.put(18, new Student(18, "Megha",      "Electrical", 1, "B", 9400001118L, "megha@gmail.com"));
        divy1B.put(19, new Student(19, "Sonam",      "Electrical", 1, "B", 9400001119L, "sonam@gmail.com"));
        divy1B.put(20, new Student(20, "Isha",       "Electrical", 1, "B", 9400001120L, "isha@gmail.com"));
        divy1B.put(21, new Student(21, "Priti",      "Electrical", 1, "B", 9400001121L, "priti@gmail.com"));
        divy1B.put(22, new Student(22, "Mansi",      "Electrical", 1, "B", 9400001122L, "mansi@gmail.com"));
        divy1B.put(23, new Student(23, "Sonal",      "Electrical", 1, "B", 9400001123L, "sonal@gmail.com"));
        divy1B.put(24, new Student(24, "Rupali",     "Electrical", 1, "B", 9400001124L, "rupali@gmail.com"));
        divy1B.put(25, new Student(25, "Dipali",     "Electrical", 1, "B", 9400001125L, "dipali@gmail.com"));
        divy1B.put(26, new Student(26, "Shraddha",   "Electrical", 1, "B", 9400001126L, "shraddha@gmail.com"));
        divy1B.put(27, new Student(27, "Tejaswini",  "Electrical", 1, "B", 9400001127L, "tejaswini@gmail.com"));
        divy1B.put(28, new Student(28, "Aarti",      "Electrical", 1, "B", 9400001128L, "aarti@gmail.com"));
        divy1B.put(29, new Student(29, "Ananya",     "Electrical", 1, "B", 9400001129L, "ananya@gmail.com"));
        divy1B.put(30, new Student(30, "Snehal",     "Electrical", 1, "B", 9400001130L, "snehal@gmail.com"));

        year1.put("A", divy1A);
        year1.put("B", divy1B);

        dept.put(1, year1);


        //================= Year 2 Electrical department ==================
        Map<String, Map<Integer, Student>> year2 = new HashMap<>();

        Map<Integer, Student> divy2A = new HashMap<>();

        divy2A.put(1,  new Student(1,  "Ramesh",      "Electrical", 2, "A", 9400002001L, "ramesh@gmail.com"));
        divy2A.put(2,  new Student(2,  "Suresh",      "Electrical", 2, "A", 9400002002L, "suresh@gmail.com"));
        divy2A.put(3,  new Student(3,  "Mahesh",      "Electrical", 2, "A", 9400002003L, "mahesh@gmail.com"));
        divy2A.put(4,  new Student(4,  "Nilesh",      "Electrical", 2, "A", 9400002004L, "nilesh@gmail.com"));
        divy2A.put(5,  new Student(5,  "Dhananjay",   "Electrical", 2, "A", 9400002005L, "dhananjay@gmail.com"));
        divy2A.put(6,  new Student(6,  "Gaurav",      "Electrical", 2, "A", 9400002006L, "gaurav@gmail.com"));
        divy2A.put(7,  new Student(7,  "Pratik",      "Electrical", 2, "A", 9400002007L, "pratik@gmail.com"));
        divy2A.put(8,  new Student(8,  "Vikram",      "Electrical", 2, "A", 9400002008L, "vikram@gmail.com"));
        divy2A.put(9,  new Student(9,  "Harshal",     "Electrical", 2, "A", 9400002009L, "harshal@gmail.com"));
        divy2A.put(10, new Student(10, "Ketan",       "Electrical", 2, "A", 9400002010L, "ketan@gmail.com"));
        divy2A.put(11, new Student(11, "Sneha",       "Electrical", 2, "A", 9400002011L, "sneha@gmail.com"));
        divy2A.put(12, new Student(12, "Pooja",       "Electrical", 2, "A", 9400002012L, "pooja@gmail.com"));
        divy2A.put(13, new Student(13, "Neha",        "Electrical", 2, "A", 9400002013L, "neha@gmail.com"));
        divy2A.put(14, new Student(14, "Rutuja",      "Electrical", 2, "A", 9400002014L, "rutuja@gmail.com"));
        divy2A.put(15, new Student(15, "Prachi",      "Electrical", 2, "A", 9400002015L, "prachi@gmail.com"));
        divy2A.put(16, new Student(16, "Ankita",      "Electrical", 2, "A", 9400002016L, "ankita@gmail.com"));
        divy2A.put(17, new Student(17, "Madhuri",     "Electrical", 2, "A", 9400002017L, "madhuri@gmail.com"));
        divy2A.put(18, new Student(18, "Shivani",     "Electrical", 2, "A", 9400002018L, "shivani@gmail.com"));
        divy2A.put(19, new Student(19, "Aditi",       "Electrical", 2, "A", 9400002019L, "aditi@gmail.com"));
        divy2A.put(20, new Student(20, "Tanvi",       "Electrical", 2, "A", 9400002020L, "tanvi@gmail.com"));
        divy2A.put(21, new Student(21, "Tejal",       "Electrical", 2, "A", 9400002021L, "tejal@gmail.com"));
        divy2A.put(22, new Student(22, "Riya",        "Electrical", 2, "A", 9400002022L, "riya@gmail.com"));
        divy2A.put(23, new Student(23, "Vaishnavi",   "Electrical", 2, "A", 9400002023L, "vaishnavi@gmail.com"));
        divy2A.put(24, new Student(24, "Shruti",      "Electrical", 2, "A", 9400002024L, "shruti@gmail.com"));
        divy2A.put(25, new Student(25, "Komal",       "Electrical", 2, "A", 9400002025L, "komal@gmail.com"));
        divy2A.put(26, new Student(26, "Anita",       "Electrical", 2, "A", 9400002026L, "anita@gmail.com"));
        divy2A.put(27, new Student(27, "Kalyani",     "Electrical", 2, "A", 9400002027L, "kalyani@gmail.com"));
        divy2A.put(28, new Student(28, "Pallavi",     "Electrical", 2, "A", 9400002028L, "pallavi@gmail.com"));
        divy2A.put(29, new Student(29, "Bhagyashree", "Electrical", 2, "A", 9400002029L, "bhagyashree@gmail.com"));
        divy2A.put(30, new Student(30, "Sonali",      "Electrical", 2, "A", 9400002030L, "sonali@gmail.com"));


        Map<Integer, Student> divy2B = new HashMap<>();

        divy2B.put(1,  new Student(1,  "Akash",       "Electrical", 2, "B", 9400002101L, "akash@gmail.com"));
        divy2B.put(2,  new Student(2,  "Rohit",       "Electrical", 2, "B", 9400002102L, "rohit@gmail.com"));
        divy2B.put(3,  new Student(3,  "Mayur",       "Electrical", 2, "B", 9400002103L, "mayur@gmail.com"));
        divy2B.put(4,  new Student(4,  "Suyash",      "Electrical", 2, "B", 9400002104L, "suyash@gmail.com"));
        divy2B.put(5,  new Student(5,  "Hrishikesh",  "Electrical", 2, "B", 9400002105L, "hrishikesh@gmail.com"));
        divy2B.put(6,  new Student(6,  "Abhishek",    "Electrical", 2, "B", 9400002106L, "abhishek@gmail.com"));
        divy2B.put(7,  new Student(7,  "Parth",       "Electrical", 2, "B", 9400002107L, "parth@gmail.com"));
        divy2B.put(8,  new Student(8,  "Prathamesh",  "Electrical", 2, "B", 9400002108L, "prathamesh@gmail.com"));
        divy2B.put(9,  new Student(9,  "Ameya",       "Electrical", 2, "B", 9400002109L, "ameya@gmail.com"));
        divy2B.put(10, new Student(10, "Atharva",     "Electrical", 2, "B", 9400002110L, "atharva@gmail.com"));
        divy2B.put(11, new Student(11, "Aishwarya",   "Electrical", 2, "B", 9400002111L, "aishwarya@gmail.com"));
        divy2B.put(12, new Student(12, "Samruddhi",   "Electrical", 2, "B", 9400002112L, "samruddhi@gmail.com"));
        divy2B.put(13, new Student(13, "Rucha",       "Electrical", 2, "B", 9400002113L, "rucha@gmail.com"));
        divy2B.put(14, new Student(14, "Apurva",      "Electrical", 2, "B", 9400002114L, "apurva@gmail.com"));
        divy2B.put(15, new Student(15, "Nandini",     "Electrical", 2, "B", 9400002115L, "nandini@gmail.com"));
        divy2B.put(16, new Student(16, "Kavya",       "Electrical", 2, "B", 9400002116L, "kavya@gmail.com"));
        divy2B.put(17, new Student(17, "Rashmi",      "Electrical", 2, "B", 9400002117L, "rashmi@gmail.com"));
        divy2B.put(18, new Student(18, "Megha",       "Electrical", 2, "B", 9400002118L, "megha@gmail.com"));
        divy2B.put(19, new Student(19, "Sonam",       "Electrical", 2, "B", 9400002119L, "sonam@gmail.com"));
        divy2B.put(20, new Student(20, "Isha",        "Electrical", 2, "B", 9400002120L, "isha@gmail.com"));
        divy2B.put(21, new Student(21, "Priti",       "Electrical", 2, "B", 9400002121L, "priti@gmail.com"));
        divy2B.put(22, new Student(22, "Mansi",       "Electrical", 2, "B", 9400002122L, "mansi@gmail.com"));
        divy2B.put(23, new Student(23, "Sonal",       "Electrical", 2, "B", 9400002123L, "sonal@gmail.com"));
        divy2B.put(24, new Student(24, "Rupali",      "Electrical", 2, "B", 9400002124L, "rupali@gmail.com"));
        divy2B.put(25, new Student(25, "Dipali",      "Electrical", 2, "B", 9400002125L, "dipali@gmail.com"));
        divy2B.put(26, new Student(26, "Shraddha",    "Electrical", 2, "B", 9400002126L, "shraddha@gmail.com"));
        divy2B.put(27, new Student(27, "Tejaswini",   "Electrical", 2, "B", 9400002127L, "tejaswini@gmail.com"));
        divy2B.put(28, new Student(28, "Aarti",       "Electrical", 2, "B", 9400002128L, "aarti@gmail.com"));
        divy2B.put(29, new Student(29, "Ananya",      "Electrical", 2, "B", 9400002129L, "ananya@gmail.com"));
        divy2B.put(30, new Student(30, "Snehal",      "Electrical", 2, "B", 9400002130L, "snehal@gmail.com"));

        year2.put("A", divy2A);
        year2.put("B", divy2B);

        dept.put(2, year2);

        //================= Year 3 Electrical department ==================
        Map<String, Map<Integer, Student>> year3 = new HashMap<>();

        Map<Integer, Student> divy3A = new HashMap<>();

        divy3A.put(1,  new Student(1,  "Vishal",      "Electrical", 3, "A", 9400003001L, "vishal@gmail.com"));
        divy3A.put(2,  new Student(2,  "Rahul",       "Electrical", 3, "A", 9400003002L, "rahul@gmail.com"));
        divy3A.put(3,  new Student(3,  "Nikhil",      "Electrical", 3, "A", 9400003003L, "nikhil@gmail.com"));
        divy3A.put(4,  new Student(4,  "Pranav",      "Electrical", 3, "A", 9400003004L, "pranav@gmail.com"));
        divy3A.put(5,  new Student(5,  "Saurabh",     "Electrical", 3, "A", 9400003005L, "saurabh@gmail.com"));
        divy3A.put(6,  new Student(6,  "Ketan",       "Electrical", 3, "A", 9400003006L, "ketan@gmail.com"));
        divy3A.put(7,  new Student(7,  "Amol",        "Electrical", 3, "A", 9400003007L, "amol@gmail.com"));
        divy3A.put(8,  new Student(8,  "Yogesh",      "Electrical", 3, "A", 9400003008L, "yogesh@gmail.com"));
        divy3A.put(9,  new Student(9,  "Harshal",     "Electrical", 3, "A", 9400003009L, "harshal@gmail.com"));
        divy3A.put(10, new Student(10, "Abhijit",     "Electrical", 3, "A", 9400003010L, "abhijit@gmail.com"));
        divy3A.put(11, new Student(11, "Sneha",       "Electrical", 3, "A", 9400003011L, "sneha@gmail.com"));
        divy3A.put(12, new Student(12, "Pooja",       "Electrical", 3, "A", 9400003012L, "pooja@gmail.com"));
        divy3A.put(13, new Student(13, "Neha",        "Electrical", 3, "A", 9400003013L, "neha@gmail.com"));
        divy3A.put(14, new Student(14, "Prachi",      "Electrical", 3, "A", 9400003014L, "prachi@gmail.com"));
        divy3A.put(15, new Student(15, "Rutuja",      "Electrical", 3, "A", 9400003015L, "rutuja@gmail.com"));
        divy3A.put(16, new Student(16, "Ankita",      "Electrical", 3, "A", 9400003016L, "ankita@gmail.com"));
        divy3A.put(17, new Student(17, "Madhuri",     "Electrical", 3, "A", 9400003017L, "madhuri@gmail.com"));
        divy3A.put(18, new Student(18, "Shivani",     "Electrical", 3, "A", 9400003018L, "shivani@gmail.com"));
        divy3A.put(19, new Student(19, "Aditi",       "Electrical", 3, "A", 9400003019L, "aditi@gmail.com"));
        divy3A.put(20, new Student(20, "Tanvi",       "Electrical", 3, "A", 9400003020L, "tanvi@gmail.com"));
        divy3A.put(21, new Student(21, "Tejal",       "Electrical", 3, "A", 9400003021L, "tejal@gmail.com"));
        divy3A.put(22, new Student(22, "Riya",        "Electrical", 3, "A", 9400003022L, "riya@gmail.com"));
        divy3A.put(23, new Student(23, "Vaishnavi",   "Electrical", 3, "A", 9400003023L, "vaishnavi@gmail.com"));
        divy3A.put(24, new Student(24, "Shruti",      "Electrical", 3, "A", 9400003024L, "shruti@gmail.com"));
        divy3A.put(25, new Student(25, "Komal",       "Electrical", 3, "A", 9400003025L, "komal@gmail.com"));
        divy3A.put(26, new Student(26, "Anita",       "Electrical", 3, "A", 9400003026L, "anita@gmail.com"));
        divy3A.put(27, new Student(27, "Kalyani",     "Electrical", 3, "A", 9400003027L, "kalyani@gmail.com"));
        divy3A.put(28, new Student(28, "Pallavi",     "Electrical", 3, "A", 9400003028L, "pallavi@gmail.com"));
        divy3A.put(29, new Student(29, "Bhagyashree", "Electrical", 3, "A", 9400003029L, "bhagyashree@gmail.com"));
        divy3A.put(30, new Student(30, "Sonali",      "Electrical", 3, "A", 9400003030L, "sonali@gmail.com"));

        Map<Integer, Student> divy3B = new HashMap<>();

        divy3B.put(1,  new Student(1,  "Akshay",      "Electrical", 3, "B", 9400003101L, "akshay@gmail.com"));
        divy3B.put(2,  new Student(2,  "Rohit",       "Electrical", 3, "B", 9400003102L, "rohit@gmail.com"));
        divy3B.put(3,  new Student(3,  "Mayur",       "Electrical", 3, "B", 9400003103L, "mayur@gmail.com"));
        divy3B.put(4,  new Student(4,  "Suyash",      "Electrical", 3, "B", 9400003104L, "suyash@gmail.com"));
        divy3B.put(5,  new Student(5,  "Hrishikesh",  "Electrical", 3, "B", 9400003105L, "hrishikesh@gmail.com"));
        divy3B.put(6,  new Student(6,  "Abhishek",    "Electrical", 3, "B", 9400003106L, "abhishek@gmail.com"));
        divy3B.put(7,  new Student(7,  "Parth",       "Electrical", 3, "B", 9400003107L, "parth@gmail.com"));
        divy3B.put(8,  new Student(8,  "Prathamesh",  "Electrical", 3, "B", 9400003108L, "prathamesh@gmail.com"));
        divy3B.put(9,  new Student(9,  "Ameya",       "Electrical", 3, "B", 9400003109L, "ameya@gmail.com"));
        divy3B.put(10, new Student(10, "Atharva",     "Electrical", 3, "B", 9400003110L, "atharva@gmail.com"));
        divy3B.put(11, new Student(11, "Aishwarya",   "Electrical", 3, "B", 9400003111L, "aishwarya@gmail.com"));
        divy3B.put(12, new Student(12, "Samruddhi",   "Electrical", 3, "B", 9400003112L, "samruddhi@gmail.com"));
        divy3B.put(13, new Student(13, "Rucha",       "Electrical", 3, "B", 9400003113L, "rucha@gmail.com"));
        divy3B.put(14, new Student(14, "Apurva",      "Electrical", 3, "B", 9400003114L, "apurva@gmail.com"));
        divy3B.put(15, new Student(15, "Nandini",     "Electrical", 3, "B", 9400003115L, "nandini@gmail.com"));
        divy3B.put(16, new Student(16, "Kavya",       "Electrical", 3, "B", 9400003116L, "kavya@gmail.com"));
        divy3B.put(17, new Student(17, "Rashmi",      "Electrical", 3, "B", 9400003117L, "rashmi@gmail.com"));
        divy3B.put(18, new Student(18, "Megha",       "Electrical", 3, "B", 9400003118L, "megha@gmail.com"));
        divy3B.put(19, new Student(19, "Sonam",       "Electrical", 3, "B", 9400003119L, "sonam@gmail.com"));
        divy3B.put(20, new Student(20, "Isha",        "Electrical", 3, "B", 9400003120L, "isha@gmail.com"));
        divy3B.put(21, new Student(21, "Priti",       "Electrical", 3, "B", 9400003121L, "priti@gmail.com"));
        divy3B.put(22, new Student(22, "Mansi",       "Electrical", 3, "B", 9400003122L, "mansi@gmail.com"));
        divy3B.put(23, new Student(23, "Sonal",       "Electrical", 3, "B", 9400003123L, "sonal@gmail.com"));
        divy3B.put(24, new Student(24, "Rupali",      "Electrical", 3, "B", 9400003124L, "rupali@gmail.com"));
        divy3B.put(25, new Student(25, "Dipali",      "Electrical", 3, "B", 9400003125L, "dipali@gmail.com"));
        divy3B.put(26, new Student(26, "Shraddha",    "Electrical", 3, "B", 9400003126L, "shraddha@gmail.com"));
        divy3B.put(27, new Student(27, "Tejaswini",   "Electrical", 3, "B", 9400003127L, "tejaswini@gmail.com"));
        divy3B.put(28, new Student(28, "Aarti",       "Electrical", 3, "B", 9400003128L, "aarti@gmail.com"));
        divy3B.put(29, new Student(29, "Ananya",      "Electrical", 3, "B", 9400003129L, "ananya@gmail.com"));
        divy3B.put(30, new Student(30, "Snehal",      "Electrical", 3, "B", 9400003130L, "snehal@gmail.com"));

        year3.put("A", divy3A);
        year3.put("B", divy3B);

        dept.put(3, year3);

        //================= Year 4 Electrical department ==================
        Map<String, Map<Integer, Student>> year4 = new HashMap<>();

        Map<Integer, Student> divy4A = new HashMap<>();

        divy4A.put(1,  new Student(1,  "Sanket",      "Electrical", 4, "A", 9400004001L, "sanket@gmail.com"));
        divy4A.put(2,  new Student(2,  "Ravindra",    "Electrical", 4, "A", 9400004002L, "ravindra@gmail.com"));
        divy4A.put(3,  new Student(3,  "Chaitanya",   "Electrical", 4, "A", 9400004003L, "chaitanya@gmail.com"));
        divy4A.put(4,  new Student(4,  "Sameer",      "Electrical", 4, "A", 9400004004L, "sameer@gmail.com"));
        divy4A.put(5,  new Student(5,  "Prashant",    "Electrical", 4, "A", 9400004005L, "prashant@gmail.com"));
        divy4A.put(6,  new Student(6,  "Naveen",      "Electrical", 4, "A", 9400004006L, "naveen@gmail.com"));
        divy4A.put(7,  new Student(7,  "Ajay",        "Electrical", 4, "A", 9400004007L, "ajay@gmail.com"));
        divy4A.put(8,  new Student(8,  "Siddharth",   "Electrical", 4, "A", 9400004008L, "siddharth@gmail.com"));
        divy4A.put(9,  new Student(9,  "Gaurav",      "Electrical", 4, "A", 9400004009L, "gaurav@gmail.com"));
        divy4A.put(10, new Student(10, "Aniket",      "Electrical", 4, "A", 9400004010L, "aniket@gmail.com"));
        divy4A.put(11, new Student(11, "Pooja",       "Electrical", 4, "A", 9400004011L, "pooja@gmail.com"));
        divy4A.put(12, new Student(12, "Sneha",       "Electrical", 4, "A", 9400004012L, "sneha@gmail.com"));
        divy4A.put(13, new Student(13, "Neha",        "Electrical", 4, "A", 9400004013L, "neha@gmail.com"));
        divy4A.put(14, new Student(14, "Rutuja",      "Electrical", 4, "A", 9400004014L, "rutuja@gmail.com"));
        divy4A.put(15, new Student(15, "Prachi",      "Electrical", 4, "A", 9400004015L, "prachi@gmail.com"));
        divy4A.put(16, new Student(16, "Ankita",      "Electrical", 4, "A", 9400004016L, "ankita@gmail.com"));
        divy4A.put(17, new Student(17, "Madhavi",     "Electrical", 4, "A", 9400004017L, "madhavi@gmail.com"));
        divy4A.put(18, new Student(18, "Shivani",     "Electrical", 4, "A", 9400004018L, "shivani@gmail.com"));
        divy4A.put(19, new Student(19, "Aditi",       "Electrical", 4, "A", 9400004019L, "aditi@gmail.com"));
        divy4A.put(20, new Student(20, "Tanvi",       "Electrical", 4, "A", 9400004020L, "tanvi@gmail.com"));
        divy4A.put(21, new Student(21, "Tejal",       "Electrical", 4, "A", 9400004021L, "tejal@gmail.com"));
        divy4A.put(22, new Student(22, "Riya",        "Electrical", 4, "A", 9400004022L, "riya@gmail.com"));
        divy4A.put(23, new Student(23, "Vaishnavi",   "Electrical", 4, "A", 9400004023L, "vaishnavi@gmail.com"));
        divy4A.put(24, new Student(24, "Shruti",      "Electrical", 4, "A", 9400004024L, "shruti@gmail.com"));
        divy4A.put(25, new Student(25, "Komal",       "Electrical", 4, "A", 9400004025L, "komal@gmail.com"));
        divy4A.put(26, new Student(26, "Anita",       "Electrical", 4, "A", 9400004026L, "anita@gmail.com"));
        divy4A.put(27, new Student(27, "Kalyani",     "Electrical", 4, "A", 9400004027L, "kalyani@gmail.com"));
        divy4A.put(28, new Student(28, "Pallavi",     "Electrical", 4, "A", 9400004028L, "pallavi@gmail.com"));
        divy4A.put(29, new Student(29, "Bhagyashree", "Electrical", 4, "A", 9400004029L, "bhagyashree@gmail.com"));
        divy4A.put(30, new Student(30, "Sonali",      "Electrical", 4, "A", 9400004030L, "sonali@gmail.com"));


        Map<Integer, Student> divy4B = new HashMap<>();

        divy4B.put(1,  new Student(1,  "Akshay",      "Electrical", 4, "B", 9400004101L, "akshay@gmail.com"));
        divy4B.put(2,  new Student(2,  "Rohit",       "Electrical", 4, "B", 9400004102L, "rohit@gmail.com"));
        divy4B.put(3,  new Student(3,  "Mayur",       "Electrical", 4, "B", 9400004103L, "mayur@gmail.com"));
        divy4B.put(4,  new Student(4,  "Suyash",      "Electrical", 4, "B", 9400004104L, "suyash@gmail.com"));
        divy4B.put(5,  new Student(5,  "Hrishikesh",  "Electrical", 4, "B", 9400004105L, "hrishikesh@gmail.com"));
        divy4B.put(6,  new Student(6,  "Abhishek",    "Electrical", 4, "B", 9400004106L, "abhishek@gmail.com"));
        divy4B.put(7,  new Student(7,  "Parth",       "Electrical", 4, "B", 9400004107L, "parth@gmail.com"));
        divy4B.put(8,  new Student(8,  "Prathamesh",  "Electrical", 4, "B", 9400004108L, "prathamesh@gmail.com"));
        divy4B.put(9,  new Student(9,  "Ameya",       "Electrical", 4, "B", 9400004109L, "ameya@gmail.com"));
        divy4B.put(10, new Student(10, "Atharva",     "Electrical", 4, "B", 9400004110L, "atharva@gmail.com"));
        divy4B.put(11, new Student(11, "Aishwarya",   "Electrical", 4, "B", 9400004111L, "aishwarya@gmail.com"));
        divy4B.put(12, new Student(12, "Samruddhi",   "Electrical", 4, "B", 9400004112L, "samruddhi@gmail.com"));
        divy4B.put(13, new Student(13, "Rucha",       "Electrical", 4, "B", 9400004113L, "rucha@gmail.com"));
        divy4B.put(14, new Student(14, "Apurva",      "Electrical", 4, "B", 9400004114L, "apurva@gmail.com"));
        divy4B.put(15, new Student(15, "Nandini",     "Electrical", 4, "B", 9400004115L, "nandini@gmail.com"));
        divy4B.put(16, new Student(16, "Kavya",       "Electrical", 4, "B", 9400004116L, "kavya@gmail.com"));
        divy4B.put(17, new Student(17, "Rashmi",      "Electrical", 4, "B", 9400004117L, "rashmi@gmail.com"));
        divy4B.put(18, new Student(18, "Megha",       "Electrical", 4, "B", 9400004118L, "megha@gmail.com"));
        divy4B.put(19, new Student(19, "Sonam",       "Electrical", 4, "B", 9400004119L, "sonam@gmail.com"));
        divy4B.put(20, new Student(20, "Isha",        "Electrical", 4, "B", 9400004120L, "isha@gmail.com"));
        divy4B.put(21, new Student(21, "Priti",       "Electrical", 4, "B", 9400004121L, "priti@gmail.com"));
        divy4B.put(22, new Student(22, "Mansi",       "Electrical", 4, "B", 9400004122L, "mansi@gmail.com"));
        divy4B.put(23, new Student(23, "Sonal",       "Electrical", 4, "B", 9400004123L, "sonal@gmail.com"));
        divy4B.put(24, new Student(24, "Rupali",      "Electrical", 4, "B", 9400004124L, "rupali@gmail.com"));
        divy4B.put(25, new Student(25, "Dipali",      "Electrical", 4, "B", 9400004125L, "dipali@gmail.com"));
        divy4B.put(26, new Student(26, "Shraddha",    "Electrical", 4, "B", 9400004126L, "shraddha@gmail.com"));
        divy4B.put(27, new Student(27, "Tejaswini",   "Electrical", 4, "B", 9400004127L, "tejaswini@gmail.com"));
        divy4B.put(28, new Student(28, "Aarti",       "Electrical", 4, "B", 9400004128L, "aarti@gmail.com"));
        divy4B.put(29, new Student(29, "Ananya",      "Electrical", 4, "B", 9400004129L, "ananya@gmail.com"));
        divy4B.put(30, new Student(30, "Snehal",      "Electrical", 4, "B", 9400004130L, "snehal@gmail.com"));

        year4.put("A", divy4A);
        year4.put("B", divy4B);

        dept.put(4, year4);

        return dept;
    }

    // ================= AIDS =================
    private static Map<Integer, Map<String, Map<Integer, Student>>> createAIDSDept() {
        Map<Integer, Map<String, Map<Integer, Student>>> dept = new HashMap<>();

        Map<String, Map<Integer, Student>> year1 = new HashMap<>();
        
        Map<Integer, Student> divy1A = new HashMap<>();

        divy1A.put(1,  new Student(1,  "Aryan",      "AIDS", 1, "A", 9500001001L, "aryan@gmail.com"));
        divy1A.put(2,  new Student(2,  "Ritik",      "AIDS", 1, "A", 9500001002L, "ritik@gmail.com"));
        divy1A.put(3,  new Student(3,  "Kunal",      "AIDS", 1, "A", 9500001003L, "kunal@gmail.com"));
        divy1A.put(4,  new Student(4,  "Devansh",    "AIDS", 1, "A", 9500001004L, "devansh@gmail.com"));
        divy1A.put(5,  new Student(5,  "Aman",       "AIDS", 1, "A", 9500001005L, "aman@gmail.com"));
        divy1A.put(6,  new Student(6,  "Nikhil",     "AIDS", 1, "A", 9500001006L, "nikhil@gmail.com"));
        divy1A.put(7,  new Student(7,  "Sahil",      "AIDS", 1, "A", 9500001007L, "sahil@gmail.com"));
        divy1A.put(8,  new Student(8,  "Harsh",      "AIDS", 1, "A", 9500001008L, "harsh@gmail.com"));
        divy1A.put(9,  new Student(9,  "Yuvraj",     "AIDS", 1, "A", 9500001009L, "yuvraj@gmail.com"));
        divy1A.put(10, new Student(10, "Pranav",     "AIDS", 1, "A", 9500001010L, "pranav@gmail.com"));
        divy1A.put(11, new Student(11, "Aishwarya",  "AIDS", 1, "A", 9500001011L, "aishwarya@gmail.com"));
        divy1A.put(12, new Student(12, "Sneha",      "AIDS", 1, "A", 9500001012L, "sneha@gmail.com"));
        divy1A.put(13, new Student(13, "Neha",       "AIDS", 1, "A", 9500001013L, "neha@gmail.com"));
        divy1A.put(14, new Student(14, "Prachi",     "AIDS", 1, "A", 9500001014L, "prachi@gmail.com"));
        divy1A.put(15, new Student(15, "Rutuja",     "AIDS", 1, "A", 9500001015L, "rutuja@gmail.com"));
        divy1A.put(16, new Student(16, "Ankita",     "AIDS", 1, "A", 9500001016L, "ankita@gmail.com"));
        divy1A.put(17, new Student(17, "Mrunal",     "AIDS", 1, "A", 9500001017L, "mrunal@gmail.com"));
        divy1A.put(18, new Student(18, "Pallavi",    "AIDS", 1, "A", 9500001018L, "pallavi@gmail.com"));
        divy1A.put(19, new Student(19, "Shivani",    "AIDS", 1, "A", 9500001019L, "shivani@gmail.com"));
        divy1A.put(20, new Student(20, "Aditi",      "AIDS", 1, "A", 9500001020L, "aditi@gmail.com"));
        divy1A.put(21, new Student(21, "Tanvi",      "AIDS", 1, "A", 9500001021L, "tanvi@gmail.com"));
        divy1A.put(22, new Student(22, "Tejal",      "AIDS", 1, "A", 9500001022L, "tejal@gmail.com"));
        divy1A.put(23, new Student(23, "Riya",       "AIDS", 1, "A", 9500001023L, "riya@gmail.com"));
        divy1A.put(24, new Student(24, "Vaishnavi",  "AIDS", 1, "A", 9500001024L, "vaishnavi@gmail.com"));
        divy1A.put(25, new Student(25, "Shruti",     "AIDS", 1, "A", 9500001025L, "shruti@gmail.com"));
        divy1A.put(26, new Student(26, "Komal",      "AIDS", 1, "A", 9500001026L, "komal@gmail.com"));
        divy1A.put(27, new Student(27, "Anita",      "AIDS", 1, "A", 9500001027L, "anita@gmail.com"));
        divy1A.put(28, new Student(28, "Kalyani",    "AIDS", 1, "A", 9500001028L, "kalyani@gmail.com"));
        divy1A.put(29, new Student(29, "Bhagyashree","AIDS", 1, "A", 9500001029L, "bhagyashree@gmail.com"));
        divy1A.put(30, new Student(30, "Sonali",     "AIDS", 1, "A", 9500001030L, "sonali@gmail.com"));


        Map<Integer, Student> divy1B = new HashMap<>();

        divy1B.put(1,  new Student(1,  "Atharva",    "AIDS", 1, "B", 9500001101L, "atharva@gmail.com"));
        divy1B.put(2,  new Student(2,  "Shreyas",    "AIDS", 1, "B", 9500001102L, "shreyas@gmail.com"));
        divy1B.put(3,  new Student(3,  "Parth",      "AIDS", 1, "B", 9500001103L, "parth@gmail.com"));
        divy1B.put(4,  new Student(4,  "Hrishikesh", "AIDS", 1, "B", 9500001104L, "hrishikesh@gmail.com"));
        divy1B.put(5,  new Student(5,  "Mayur",      "AIDS", 1, "B", 9500001105L, "mayur@gmail.com"));
        divy1B.put(6,  new Student(6,  "Ritesh",     "AIDS", 1, "B", 9500001106L, "ritesh@gmail.com"));
        divy1B.put(7,  new Student(7,  "Suyash",     "AIDS", 1, "B", 9500001107L, "suyash@gmail.com"));
        divy1B.put(8,  new Student(8,  "Abhishek",   "AIDS", 1, "B", 9500001108L, "abhishek@gmail.com"));
        divy1B.put(9,  new Student(9,  "Prathamesh","AIDS", 1, "B", 9500001109L, "prathamesh@gmail.com"));
        divy1B.put(10, new Student(10, "Ameya",      "AIDS", 1, "B", 9500001110L, "ameya@gmail.com"));
        divy1B.put(11, new Student(11, "Aishwarya",  "AIDS", 1, "B", 9500001111L, "aishwarya@gmail.com"));
        divy1B.put(12, new Student(12, "Samruddhi",  "AIDS", 1, "B", 9500001112L, "samruddhi@gmail.com"));
        divy1B.put(13, new Student(13, "Rucha",      "AIDS", 1, "B", 9500001113L, "rucha@gmail.com"));
        divy1B.put(14, new Student(14, "Apurva",     "AIDS", 1, "B", 9500001114L, "apurva@gmail.com"));
        divy1B.put(15, new Student(15, "Nandini",    "AIDS", 1, "B", 9500001115L, "nandini@gmail.com"));
        divy1B.put(16, new Student(16, "Kavya",      "AIDS", 1, "B", 9500001116L, "kavya@gmail.com"));
        divy1B.put(17, new Student(17, "Rashmi",     "AIDS", 1, "B", 9500001117L, "rashmi@gmail.com"));
        divy1B.put(18, new Student(18, "Megha",      "AIDS", 1, "B", 9500001118L, "megha@gmail.com"));
        divy1B.put(19, new Student(19, "Sonam",      "AIDS", 1, "B", 9500001119L, "sonam@gmail.com"));
        divy1B.put(20, new Student(20, "Isha",       "AIDS", 1, "B", 9500001120L, "isha@gmail.com"));
        divy1B.put(21, new Student(21, "Priti",      "AIDS", 1, "B", 9500001121L, "priti@gmail.com"));
        divy1B.put(22, new Student(22, "Mansi",      "AIDS", 1, "B", 9500001122L, "mansi@gmail.com"));
        divy1B.put(23, new Student(23, "Sonal",      "AIDS", 1, "B", 9500001123L, "sonal@gmail.com"));
        divy1B.put(24, new Student(24, "Rupali",     "AIDS", 1, "B", 9500001124L, "rupali@gmail.com"));
        divy1B.put(25, new Student(25, "Dipali",     "AIDS", 1, "B", 9500001125L, "dipali@gmail.com"));
        divy1B.put(26, new Student(26, "Shraddha",   "AIDS", 1, "B", 9500001126L, "shraddha@gmail.com"));
        divy1B.put(27, new Student(27, "Tejaswini",  "AIDS", 1, "B", 9500001127L, "tejaswini@gmail.com"));
        divy1B.put(28, new Student(28, "Aarti",      "AIDS", 1, "B", 9500001128L, "aarti@gmail.com"));
        divy1B.put(29, new Student(29, "Ananya",     "AIDS", 1, "B", 9500001129L, "ananya@gmail.com"));
        divy1B.put(30, new Student(30, "Snehal",     "AIDS", 1, "B", 9500001130L, "snehal@gmail.com"));

        year1.put("A", divy1A);
        year1.put("B", divy1B);

        dept.put(1, year1);

        //================= Year 2 AIDS department ==================

        Map<String, Map<Integer, Student>> year2 = new HashMap<>();

        Map<Integer, Student> divy2A = new HashMap<>();

        divy2A.put(1,  new Student(1,  "Rohit",      "AIDS", 2, "A", 9500002001L, "rohit@gmail.com"));
        divy2A.put(2,  new Student(2,  "Aman",       "AIDS", 2, "A", 9500002002L, "aman@gmail.com"));
        divy2A.put(3,  new Student(3,  "Kunal",      "AIDS", 2, "A", 9500002003L, "kunal@gmail.com"));
        divy2A.put(4,  new Student(4,  "Saurabh",    "AIDS", 2, "A", 9500002004L, "saurabh@gmail.com"));
        divy2A.put(5,  new Student(5,  "Nikhil",     "AIDS", 2, "A", 9500002005L, "nikhil@gmail.com"));
        divy2A.put(6,  new Student(6,  "Pranav",     "AIDS", 2, "A", 9500002006L, "pranav@gmail.com"));
        divy2A.put(7,  new Student(7,  "Yash",       "AIDS", 2, "A", 9500002007L, "yash@gmail.com"));
        divy2A.put(8,  new Student(8,  "Aditya",     "AIDS", 2, "A", 9500002008L, "aditya@gmail.com"));
        divy2A.put(9,  new Student(9,  "Swapnil",    "AIDS", 2, "A", 9500002009L, "swapnil@gmail.com"));
        divy2A.put(10, new Student(10, "Omkar",      "AIDS", 2, "A", 9500002010L, "omkar@gmail.com"));
        divy2A.put(11, new Student(11, "Sneha",      "AIDS", 2, "A", 9500002011L, "sneha@gmail.com"));
        divy2A.put(12, new Student(12, "Neha",       "AIDS", 2, "A", 9500002012L, "neha@gmail.com"));
        divy2A.put(13, new Student(13, "Prachi",     "AIDS", 2, "A", 9500002013L, "prachi@gmail.com"));
        divy2A.put(14, new Student(14, "Rutuja",     "AIDS", 2, "A", 9500002014L, "rutuja@gmail.com"));
        divy2A.put(15, new Student(15, "Ankita",     "AIDS", 2, "A", 9500002015L, "ankita@gmail.com"));
        divy2A.put(16, new Student(16, "Mrunal",     "AIDS", 2, "A", 9500002016L, "mrunal@gmail.com"));
        divy2A.put(17, new Student(17, "Pallavi",    "AIDS", 2, "A", 9500002017L, "pallavi@gmail.com"));
        divy2A.put(18, new Student(18, "Shivani",    "AIDS", 2, "A", 9500002018L, "shivani@gmail.com"));
        divy2A.put(19, new Student(19, "Aditi",      "AIDS", 2, "A", 9500002019L, "aditi@gmail.com"));
        divy2A.put(20, new Student(20, "Tanvi",      "AIDS", 2, "A", 9500002020L, "tanvi@gmail.com"));
        divy2A.put(21, new Student(21, "Tejal",      "AIDS", 2, "A", 9500002021L, "tejal@gmail.com"));
        divy2A.put(22, new Student(22, "Riya",       "AIDS", 2, "A", 9500002022L, "riya@gmail.com"));
        divy2A.put(23, new Student(23, "Vaishnavi",  "AIDS", 2, "A", 9500002023L, "vaishnavi@gmail.com"));
        divy2A.put(24, new Student(24, "Shruti",     "AIDS", 2, "A", 9500002024L, "shruti@gmail.com"));
        divy2A.put(25, new Student(25, "Komal",      "AIDS", 2, "A", 9500002025L, "komal@gmail.com"));
        divy2A.put(26, new Student(26, "Anita",      "AIDS", 2, "A", 9500002026L, "anita@gmail.com"));
        divy2A.put(27, new Student(27, "Kalyani",    "AIDS", 2, "A", 9500002027L, "kalyani@gmail.com"));
        divy2A.put(28, new Student(28, "Bhagyashree","AIDS", 2, "A", 9500002028L, "bhagyashree@gmail.com"));
        divy2A.put(29, new Student(29, "Sonali",     "AIDS", 2, "A", 9500002029L, "sonali@gmail.com"));
        divy2A.put(30, new Student(30, "Pooja",      "AIDS", 2, "A", 9500002030L, "pooja@gmail.com"));


        Map<Integer, Student> divy2B = new HashMap<>();

        divy2B.put(1,  new Student(1,  "Atharva",    "AIDS", 2, "B", 9500002101L, "atharva@gmail.com"));
        divy2B.put(2,  new Student(2,  "Shreyas",    "AIDS", 2, "B", 9500002102L, "shreyas@gmail.com"));
        divy2B.put(3,  new Student(3,  "Parth",      "AIDS", 2, "B", 9500002103L, "parth@gmail.com"));
        divy2B.put(4,  new Student(4,  "Hrishikesh", "AIDS", 2, "B", 9500002104L, "hrishikesh@gmail.com"));
        divy2B.put(5,  new Student(5,  "Mayur",      "AIDS", 2, "B", 9500002105L, "mayur@gmail.com"));
        divy2B.put(6,  new Student(6,  "Ritesh",     "AIDS", 2, "B", 9500002106L, "ritesh@gmail.com"));
        divy2B.put(7,  new Student(7,  "Suyash",     "AIDS", 2, "B", 9500002107L, "suyash@gmail.com"));
        divy2B.put(8,  new Student(8,  "Abhishek",   "AIDS", 2, "B", 9500002108L, "abhishek@gmail.com"));
        divy2B.put(9,  new Student(9,  "Prathamesh","AIDS", 2, "B", 9500002109L, "prathamesh@gmail.com"));
        divy2B.put(10, new Student(10, "Ameya",      "AIDS", 2, "B", 9500002110L, "ameya@gmail.com"));
        divy2B.put(11, new Student(11, "Aishwarya",  "AIDS", 2, "B", 9500002111L, "aishwarya@gmail.com"));
        divy2B.put(12, new Student(12, "Samruddhi",  "AIDS", 2, "B", 9500002112L, "samruddhi@gmail.com"));
        divy2B.put(13, new Student(13, "Rucha",      "AIDS", 2, "B", 9500002113L, "rucha@gmail.com"));
        divy2B.put(14, new Student(14, "Apurva",     "AIDS", 2, "B", 9500002114L, "apurva@gmail.com"));
        divy2B.put(15, new Student(15, "Nandini",    "AIDS", 2, "B", 9500002115L, "nandini@gmail.com"));
        divy2B.put(16, new Student(16, "Kavya",      "AIDS", 2, "B", 9500002116L, "kavya@gmail.com"));
        divy2B.put(17, new Student(17, "Rashmi",     "AIDS", 2, "B", 9500002117L, "rashmi@gmail.com"));
        divy2B.put(18, new Student(18, "Megha",      "AIDS", 2, "B", 9500002118L, "megha@gmail.com"));
        divy2B.put(19, new Student(19, "Sonam",      "AIDS", 2, "B", 9500002119L, "sonam@gmail.com"));
        divy2B.put(20, new Student(20, "Isha",       "AIDS", 2, "B", 9500002120L, "isha@gmail.com"));
        divy2B.put(21, new Student(21, "Priti",      "AIDS", 2, "B", 9500002121L, "priti@gmail.com"));
        divy2B.put(22, new Student(22, "Mansi",      "AIDS", 2, "B", 9500002122L, "mansi@gmail.com"));
        divy2B.put(23, new Student(23, "Sonal",      "AIDS", 2, "B", 9500002123L, "sonal@gmail.com"));
        divy2B.put(24, new Student(24, "Rupali",     "AIDS", 2, "B", 9500002124L, "rupali@gmail.com"));
        divy2B.put(25, new Student(25, "Dipali",     "AIDS", 2, "B", 9500002125L, "dipali@gmail.com"));
        divy2B.put(26, new Student(26, "Shraddha",   "AIDS", 2, "B", 9500002126L, "shraddha@gmail.com"));
        divy2B.put(27, new Student(27, "Tejaswini",  "AIDS", 2, "B", 9500002127L, "tejaswini@gmail.com"));
        divy2B.put(28, new Student(28, "Aarti",      "AIDS", 2, "B", 9500002128L, "aarti@gmail.com"));
        divy2B.put(29, new Student(29, "Ananya",     "AIDS", 2, "B", 9500002129L, "ananya@gmail.com"));
        divy2B.put(30, new Student(30, "Snehal",     "AIDS", 2, "B", 9500002130L, "snehal@gmail.com"));

        year2.put("A", divy2A);
        year2.put("B", divy2B);

        dept.put(2, year2);

        //================= Year 3 AIDS department ==================

        Map<String, Map<Integer, Student>> year3 = new HashMap<>();

        Map<Integer, Student> divy3A = new HashMap<>();

        divy3A.put(1,  new Student(1,  "Aditya",     "AIDS", 3, "A", 9500003001L, "aditya@gmail.com"));
        divy3A.put(2,  new Student(2,  "Rohan",      "AIDS", 3, "A", 9500003002L, "rohan@gmail.com"));
        divy3A.put(3,  new Student(3,  "Kunal",      "AIDS", 3, "A", 9500003003L, "kunal@gmail.com"));
        divy3A.put(4,  new Student(4,  "Siddhesh",   "AIDS", 3, "A", 9500003004L, "siddhesh@gmail.com"));
        divy3A.put(5,  new Student(5,  "Nikhil",     "AIDS", 3, "A", 9500003005L, "nikhil@gmail.com"));
        divy3A.put(6,  new Student(6,  "Omkar",      "AIDS", 3, "A", 9500003006L, "omkar@gmail.com"));
        divy3A.put(7,  new Student(7,  "Swapnil",    "AIDS", 3, "A", 9500003007L, "swapnil@gmail.com"));
        divy3A.put(8,  new Student(8,  "Yash",       "AIDS", 3, "A", 9500003008L, "yash@gmail.com"));
        divy3A.put(9,  new Student(9,  "Akash",      "AIDS", 3, "A", 9500003009L, "akash@gmail.com"));
        divy3A.put(10, new Student(10, "Saurabh",    "AIDS", 3, "A", 9500003010L, "saurabh@gmail.com"));
        divy3A.put(11, new Student(11, "Sneha",      "AIDS", 3, "A", 9500003011L, "sneha@gmail.com"));
        divy3A.put(12, new Student(12, "Neha",       "AIDS", 3, "A", 9500003012L, "neha@gmail.com"));
        divy3A.put(13, new Student(13, "Prachi",     "AIDS", 3, "A", 9500003013L, "prachi@gmail.com"));
        divy3A.put(14, new Student(14, "Rutuja",     "AIDS", 3, "A", 9500003014L, "rutuja@gmail.com"));
        divy3A.put(15, new Student(15, "Ankita",     "AIDS", 3, "A", 9500003015L, "ankita@gmail.com"));
        divy3A.put(16, new Student(16, "Mrunal",     "AIDS", 3, "A", 9500003016L, "mrunal@gmail.com"));
        divy3A.put(17, new Student(17, "Pallavi",    "AIDS", 3, "A", 9500003017L, "pallavi@gmail.com"));
        divy3A.put(18, new Student(18, "Shivani",    "AIDS", 3, "A", 9500003018L, "shivani@gmail.com"));
        divy3A.put(19, new Student(19, "Aditi",      "AIDS", 3, "A", 9500003019L, "aditi@gmail.com"));
        divy3A.put(20, new Student(20, "Tanvi",      "AIDS", 3, "A", 9500003020L, "tanvi@gmail.com"));
        divy3A.put(21, new Student(21, "Tejal",      "AIDS", 3, "A", 9500003021L, "tejal@gmail.com"));
        divy3A.put(22, new Student(22, "Riya",       "AIDS", 3, "A", 9500003022L, "riya@gmail.com"));
        divy3A.put(23, new Student(23, "Vaishnavi",  "AIDS", 3, "A", 9500003023L, "vaishnavi@gmail.com"));
        divy3A.put(24, new Student(24, "Shruti",     "AIDS", 3, "A", 9500003024L, "shruti@gmail.com"));
        divy3A.put(25, new Student(25, "Komal",      "AIDS", 3, "A", 9500003025L, "komal@gmail.com"));
        divy3A.put(26, new Student(26, "Anita",      "AIDS", 3, "A", 9500003026L, "anita@gmail.com"));
        divy3A.put(27, new Student(27, "Kalyani",    "AIDS", 3, "A", 9500003027L, "kalyani@gmail.com"));
        divy3A.put(28, new Student(28, "Bhagyashree","AIDS", 3, "A", 9500003028L, "bhagyashree@gmail.com"));
        divy3A.put(29, new Student(29, "Sonali",     "AIDS", 3, "A", 9500003029L, "sonali@gmail.com"));
        divy3A.put(30, new Student(30, "Pooja",      "AIDS", 3, "A", 9500003030L, "pooja@gmail.com"));

        Map<Integer, Student> divy3B = new HashMap<>();

        divy3B.put(1,  new Student(1,  "Atharva",    "AIDS", 3, "B", 9500003101L, "atharva@gmail.com"));
        divy3B.put(2,  new Student(2,  "Shreyas",    "AIDS", 3, "B", 9500003102L, "shreyas@gmail.com"));
        divy3B.put(3,  new Student(3,  "Parth",      "AIDS", 3, "B", 9500003103L, "parth@gmail.com"));
        divy3B.put(4,  new Student(4,  "Hrishikesh", "AIDS", 3, "B", 9500003104L, "hrishikesh@gmail.com"));
        divy3B.put(5,  new Student(5,  "Mayur",      "AIDS", 3, "B", 9500003105L, "mayur@gmail.com"));
        divy3B.put(6,  new Student(6,  "Ritesh",     "AIDS", 3, "B", 9500003106L, "ritesh@gmail.com"));
        divy3B.put(7,  new Student(7,  "Suyash",     "AIDS", 3, "B", 9500003107L, "suyash@gmail.com"));
        divy3B.put(8,  new Student(8,  "Abhishek",   "AIDS", 3, "B", 9500003108L, "abhishek@gmail.com"));
        divy3B.put(9,  new Student(9,  "Prathamesh","AIDS", 3, "B", 9500003109L, "prathamesh@gmail.com"));
        divy3B.put(10, new Student(10, "Ameya",      "AIDS", 3, "B", 9500003110L, "ameya@gmail.com"));
        divy3B.put(11, new Student(11, "Aishwarya",  "AIDS", 3, "B", 9500003111L, "aishwarya@gmail.com"));
        divy3B.put(12, new Student(12, "Samruddhi",  "AIDS", 3, "B", 9500003112L, "samruddhi@gmail.com"));
        divy3B.put(13, new Student(13, "Rucha",      "AIDS", 3, "B", 9500003113L, "rucha@gmail.com"));
        divy3B.put(14, new Student(14, "Apurva",     "AIDS", 3, "B", 9500003114L, "apurva@gmail.com"));
        divy3B.put(15, new Student(15, "Nandini",    "AIDS", 3, "B", 9500003115L, "nandini@gmail.com"));
        divy3B.put(16, new Student(16, "Kavya",      "AIDS", 3, "B", 9500003116L, "kavya@gmail.com"));
        divy3B.put(17, new Student(17, "Rashmi",     "AIDS", 3, "B", 9500003117L, "rashmi@gmail.com"));
        divy3B.put(18, new Student(18, "Megha",      "AIDS", 3, "B", 9500003118L, "megha@gmail.com"));
        divy3B.put(19, new Student(19, "Sonam",      "AIDS", 3, "B", 9500003119L, "sonam@gmail.com"));
        divy3B.put(20, new Student(20, "Isha",       "AIDS", 3, "B", 9500003120L, "isha@gmail.com"));
        divy3B.put(21, new Student(21, "Priti",      "AIDS", 3, "B", 9500003121L, "priti@gmail.com"));
        divy3B.put(22, new Student(22, "Mansi",      "AIDS", 3, "B", 9500003122L, "mansi@gmail.com"));
        divy3B.put(23, new Student(23, "Sonal",      "AIDS", 3, "B", 9500003123L, "sonal@gmail.com"));
        divy3B.put(24, new Student(24, "Rupali",     "AIDS", 3, "B", 9500003124L, "rupali@gmail.com"));
        divy3B.put(25, new Student(25, "Dipali",     "AIDS", 3, "B", 9500003125L, "dipali@gmail.com"));
        divy3B.put(26, new Student(26, "Shraddha",   "AIDS", 3, "B", 9500003126L, "shraddha@gmail.com"));
        divy3B.put(27, new Student(27, "Tejaswini",  "AIDS", 3, "B", 9500003127L, "tejaswini@gmail.com"));
        divy3B.put(28, new Student(28, "Aarti",      "AIDS", 3, "B", 9500003128L, "aarti@gmail.com"));
        divy3B.put(29, new Student(29, "Ananya",     "AIDS", 3, "B", 9500003129L, "ananya@gmail.com"));
        divy3B.put(30, new Student(30, "Snehal",     "AIDS", 3, "B", 9500003130L, "snehal@gmail.com"));

        year3.put("A", divy3A);
        year3.put("B", divy3B);

        dept.put(3, year3);


        //================= Year 4 AIDS department ==================

        Map<String, Map<Integer, Student>> year4 = new HashMap<>();

        Map<Integer, Student> divy4A = new HashMap<>();

        divy4A.put(1,  new Student(1,  "Rishabh",     "AIDS", 4, "A", 9500004001L, "rishabh@gmail.com"));
        divy4A.put(2,  new Student(2,  "Siddhant",    "AIDS", 4, "A", 9500004002L, "siddhant@gmail.com"));
        divy4A.put(3,  new Student(3,  "Karan",       "AIDS", 4, "A", 9500004003L, "karan@gmail.com"));
        divy4A.put(4,  new Student(4,  "Manas",       "AIDS", 4, "A", 9500004004L, "manas@gmail.com"));
        divy4A.put(5,  new Student(5,  "Jayesh",      "AIDS", 4, "A", 9500004005L, "jayesh@gmail.com"));
        divy4A.put(6,  new Student(6,  "Vinit",       "AIDS", 4, "A", 9500004006L, "vinit@gmail.com"));
        divy4A.put(7,  new Student(7,  "Rohan",       "AIDS", 4, "A", 9500004007L, "rohan@gmail.com"));
        divy4A.put(8,  new Student(8,  "Niraj",       "AIDS", 4, "A", 9500004008L, "niraj@gmail.com"));
        divy4A.put(9,  new Student(9,  "Sankalp",     "AIDS", 4, "A", 9500004009L, "sankalp@gmail.com"));
        divy4A.put(10, new Student(10, "Abhinav",     "AIDS", 4, "A", 9500004010L, "abhinav@gmail.com"));
        divy4A.put(11, new Student(11, "Aarushi",     "AIDS", 4, "A", 9500004011L, "aarushi@gmail.com"));
        divy4A.put(12, new Student(12, "Ishita",      "AIDS", 4, "A", 9500004012L, "ishita@gmail.com"));
        divy4A.put(13, new Student(13, "Meenal",      "AIDS", 4, "A", 9500004013L, "meenal@gmail.com"));
        divy4A.put(14, new Student(14, "Poonam",      "AIDS", 4, "A", 9500004014L, "poonam@gmail.com"));
        divy4A.put(15, new Student(15, "Rashika",     "AIDS", 4, "A", 9500004015L, "rashika@gmail.com"));
        divy4A.put(16, new Student(16, "Shreya",      "AIDS", 4, "A", 9500004016L, "shreya@gmail.com"));
        divy4A.put(17, new Student(17, "Lavanya",     "AIDS", 4, "A", 9500004017L, "lavanya@gmail.com"));
        divy4A.put(18, new Student(18, "Nikita",      "AIDS", 4, "A", 9500004018L, "nikita@gmail.com"));
        divy4A.put(19, new Student(19, "Trupti",      "AIDS", 4, "A", 9500004019L, "trupti@gmail.com"));
        divy4A.put(20, new Student(20, "Sayali",      "AIDS", 4, "A", 9500004020L, "sayali@gmail.com"));
        divy4A.put(21, new Student(21, "Prajwal",     "AIDS", 4, "A", 9500004021L, "prajwal@gmail.com"));
        divy4A.put(22, new Student(22, "Tanishq",     "AIDS", 4, "A", 9500004022L, "tanishq@gmail.com"));
        divy4A.put(23, new Student(23, "Yogesh",      "AIDS", 4, "A", 9500004023L, "yogesh@gmail.com"));
        divy4A.put(24, new Student(24, "Akshay",      "AIDS", 4, "A", 9500004024L, "akshay@gmail.com"));
        divy4A.put(25, new Student(25, "Nilesh",      "AIDS", 4, "A", 9500004025L, "nilesh@gmail.com"));
        divy4A.put(26, new Student(26, "Seema",       "AIDS", 4, "A", 9500004026L, "seema@gmail.com"));
        divy4A.put(27, new Student(27, "Kritika",     "AIDS", 4, "A", 9500004027L, "kritika@gmail.com"));
        divy4A.put(28, new Student(28, "Aishani",     "AIDS", 4, "A", 9500004028L, "aishani@gmail.com"));
        divy4A.put(29, new Student(29, "Bhavika",     "AIDS", 4, "A", 9500004029L, "bhavika@gmail.com"));
        divy4A.put(30, new Student(30, "Sonam",       "AIDS", 4, "A", 9500004030L, "sonam@gmail.com"));

        Map<Integer, Student> divy4B = new HashMap<>();

        divy4B.put(1,  new Student(1,  "Atharv",      "AIDS", 4, "B", 9500004101L, "atharv@gmail.com"));
        divy4B.put(2,  new Student(2,  "Shlok",       "AIDS", 4, "B", 9500004102L, "shlok@gmail.com"));
        divy4B.put(3,  new Student(3,  "Pratik",      "AIDS", 4, "B", 9500004103L, "pratik@gmail.com"));
        divy4B.put(4,  new Student(4,  "Suyog",       "AIDS", 4, "B", 9500004104L, "suyog@gmail.com"));
        divy4B.put(5,  new Student(5,  "Anurag",      "AIDS", 4, "B", 9500004105L, "anurag@gmail.com"));
        divy4B.put(6,  new Student(6,  "Ritesh",      "AIDS", 4, "B", 9500004106L, "ritesh@gmail.com"));
        divy4B.put(7,  new Student(7,  "Hemant",      "AIDS", 4, "B", 9500004107L, "hemant@gmail.com"));
        divy4B.put(8,  new Student(8,  "Varun",       "AIDS", 4, "B", 9500004108L, "varun@gmail.com"));
        divy4B.put(9,  new Student(9,  "Deepak",      "AIDS", 4, "B", 9500004109L, "deepak@gmail.com"));
        divy4B.put(10, new Student(10, "Sagar",       "AIDS", 4, "B", 9500004110L, "sagar@gmail.com"));
        divy4B.put(11, new Student(11, "Aastha",      "AIDS", 4, "B", 9500004111L, "aastha@gmail.com"));
        divy4B.put(12, new Student(12, "Pallavi",     "AIDS", 4, "B", 9500004112L, "pallavi@gmail.com"));
        divy4B.put(13, new Student(13, "Nandita",     "AIDS", 4, "B", 9500004113L, "nandita@gmail.com"));
        divy4B.put(14, new Student(14, "Rupali",      "AIDS", 4, "B", 9500004114L, "rupali@gmail.com"));
        divy4B.put(15, new Student(15, "Shravani",    "AIDS", 4, "B", 9500004115L, "shravani@gmail.com"));
        divy4B.put(16, new Student(16, "Madhura",     "AIDS", 4, "B", 9500004116L, "madhura@gmail.com"));
        divy4B.put(17, new Student(17, "Kiran",       "AIDS", 4, "B", 9500004117L, "kiran@gmail.com"));
        divy4B.put(18, new Student(18, "Rashmi",      "AIDS", 4, "B", 9500004118L, "rashmi@gmail.com"));
        divy4B.put(19, new Student(19, "Isha",        "AIDS", 4, "B", 9500004119L, "isha@gmail.com"));
        divy4B.put(20, new Student(20, "Tanisha",     "AIDS", 4, "B", 9500004120L, "tanisha@gmail.com"));
        divy4B.put(21, new Student(21, "Sonal",       "AIDS", 4, "B", 9500004121L, "sonal@gmail.com"));
        divy4B.put(22, new Student(22, "Aditi",       "AIDS", 4, "B", 9500004122L, "aditi@gmail.com"));
        divy4B.put(23, new Student(23, "Riya",        "AIDS", 4, "B", 9500004123L, "riya@gmail.com"));
        divy4B.put(24, new Student(24, "Komal",       "AIDS", 4, "B", 9500004124L, "komal@gmail.com"));
        divy4B.put(25, new Student(25, "Neelam",      "AIDS", 4, "B", 9500004125L, "neelam@gmail.com"));
        divy4B.put(26, new Student(26, "Priti",       "AIDS", 4, "B", 9500004126L, "priti@gmail.com"));
        divy4B.put(27, new Student(27, "Tejaswini",   "AIDS", 4, "B", 9500004127L, "tejaswini@gmail.com"));
        divy4B.put(28, new Student(28, "Ananya",      "AIDS", 4, "B", 9500004128L, "ananya@gmail.com"));
        divy4B.put(29, new Student(29, "Snehal",      "AIDS", 4, "B", 9500004129L, "snehal@gmail.com"));
        divy4B.put(30, new Student(30, "Bhavna",      "AIDS", 4, "B", 9500004130L, "bhavna@gmail.com"));

        year4.put("A", divy4A);
        year4.put("B", divy4B);

        dept.put(4, year4);

        return dept;
    }
}
