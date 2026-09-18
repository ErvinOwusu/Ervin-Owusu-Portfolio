public class Index {
    
    // THIS METHOD IS OUTDATED. CHECK addEnglish2()
    public static String[][] addEnglish()
    {
        String[][] englishList = 
        {
            /*
            * ROW 0 - CORE
            * ROW 1 - COLLEGE
            * ROW 2 - HONORS, AP, ECE
            * ROW 3 - ELECTIVES
            */
            
            {"World Literature (9)", "Humanities II: American Liteature, part 1 (10)", "Humanities III, American Literautre, part 2 (11)", "Language & Literature Shorter Forms(12)"}, 
            {"World Literature (9)", "Humanities II: American Liteature, part 1 (10)", "Humanities III, American Literautre, part 2 (11)", "Language and Literature (12)"},
            {"World Literature (9)", "Humanities II: American Liteature, part 1 (10)", "Humanities III, American Literautre, part 2 (11)", "AP Language (11)", "UConn ECE 1007: On Beauty"},
            {"Journalism 1", "ADV Journalism", "Creative Writing", "ADV Creative Writing", "Interpreting Shakespeare", "Through Performance", "Visual Literature", "Mythology and You", "Communications English"}
        };

        return englishList;
    }
    
    public static Subjects[] addEnglish2()
    {
        Subjects[] englishList = 
        {
            new Subjects("World Literature", "core/honors/ap/ece", "Unknown", 9),
            new Subjects("Humanities II: American Literature, part 1", "core/honors/ap/ece", "Unknown", 10),
            new Subjects("Humanities III, American Literautre, part 2", "core/honors/ap/ece", "Uknown", 11),
            new Subjects("Language & Literature Shorter Forms", "core", "Unknown", 12),
            new Subjects("Language & Literature", "college", "Unknown", 12),
            
            new Subjects("Journalism 1", "elective", "Unknown"),
            new Subjects("ADV Journalism", "elective", "Unknown"),
            new Subjects("Creative Writing", "elective", "Unknown"),
            new Subjects("ADV Creative Writing", "elective", "Unknown"),
            new Subjects("Interpreting Shakespeare", "elective", "Unknown"),
            new Subjects("Through Performance", "elective", "Unknown"),
            new Subjects("Visual Literature", "elective", "Unknown"),
            new Subjects("Mythology and You", "elective", "Unknown"),
            new Subjects("Communications English", "elective", "Unknown")
        };
        
        return englishList;
    }
    
    public static Subjects[] addMath()
    {
        Subjects[] mathList = 
        {
            new Subjects("Basic Algebra 1", "basic", "Unknown", 9),
            new Subjects("Basic Geometry", "basic", "Unknown", 9),
            new Subjects("Basic Algebra 2", "basic", "Unknown", 9),
            new Subjects("Algebra 1", "cp", "Unknown", 9),
            new Subjects("Geometry", "cp", "Unknown", 10),
            new Subjects("Algebra 2", "cp", "Unknown", 10),
            new Subjects("Precalculus", "cp", "Unknown", 11),
            new Subjects("Trigonometry", "cp", "Unknown", 11),
            new Subjects("Advanced Algebra/Trigonometry", "cp", "Unknown", 12),
            new Subjects("Precalculus", "cp", "Unknown", 12),
            new Subjects("Calculus", "cp", "Unknown", 12),
            new Subjects("Algebra 1 Honors", "honors", "Unknown", 9),
            new Subjects("Geometry Honors", "honors", "Unknown", 10),
            new Subjects("Algebra 2 Honors", "honors", "Unknown", 10),
            new Subjects("Algebra 2 Honors", "honors", "Unknown", 11),
            new Subjects("Precalculus Honors", "honors", "Unknown"),
            new Subjects("AP Calculus", "ap", "Unknown", 12)
        };
        
        return mathList;
    }
    
    public static Subjects[] addSocialStudies()
    {
        Subjects[] socialStudiesList = 
        {
            new Subjects("World Civilizations", "core/cp/honor", "Unknown", 10),
            new Subjects("American History I Core", "core", "Unknown", 10),
            new Subjects("Psychology", "core", "Unknown", 10),
            new Subjects("Sociology", "core", "Unknown", 10),
            new Subjects("Student Government and Leadership", "core", "Unknown", 10),
            new Subjects("American History I CP", "cp", "Unknown", 10),
            new Subjects("Psychology", "cp", "Unknown", 10),
            new Subjects("CWI", "cp", "Unknown", 10),
            new Subjects("MES", "cp", "Unknown", 10),
            new Subjects("Sociology", "cp", "Unknown", 10),
            new Subjects("Student Government and Leadership", "cp", "Unknown", 10),
            new Subjects("American History I Honors or", "honors", "Unknown", 10),
            new Subjects("APWorld History", "honors", "Unknown", 10),
            new Subjects("CWI", "honors", "Unknown", 10),
            new Subjects("MES", "honors", "Unknown", 10),
            new Subjects("Sociology", "honors", "Unknown", 10),
            new Subjects("Student Government and Leadership", "honors", "Unknown", 10),
            new Subjects("ECEUSHistory I & II", "ap/ece", "Unknown", 10),
            new Subjects("APWorld History", "ap/ece", "Unknown", 10),
            new Subjects("ECEPsychology", "ap/ece", "Unknown", 10),
            new Subjects("CWI", "ap/ece", "Unknown", 10),
            new Subjects("MES", "ap/ece", "Unknown", 10),
            new Subjects("Sociology", "ap/ece", "Unknown", 10),
            new Subjects("Student Government and Leadership", "ap/ece", "Unknown", 10),
            new Subjects("", "ap/ece", "Unknown", 10),
            new Subjects("American History II Core", "core", "Unknown", 11),
            new Subjects("Civics", "core", "Unknown", 11),
            new Subjects("American History II CP", "cp", "Unknown", 11),
            new Subjects("Civics", "cp", "Unknown", 11),
            new Subjects("Vietnam", "cp", "Unknown", 11),
            new Subjects("Holocaust", "cp", "Unknown", 11),
            new Subjects("Philosophy of Man", "cp", "Unknown", 11),
            
        };
        
        return socialStudiesList;
    }
    
    public static Subjects[] addScience()
    {
        Subjects []scienceList = 
        {
            new Subjects("Earth Science (Conceptual)", "conceptual", "Unknown", 9),
            new Subjects("CP Earth Science", "cp", "Unknown", 9),
            new Subjects("Honors Earth Science", "honors ", "Unknown", 9),
            new Subjects("Honors Earth Science", "honors/accelerated", "Unknown", 9),
            new Subjects("Honors Biology", "honors/accelerated", "Unknown", 9),
            new Subjects("Biology (Conceptual)", "conceptual", "Unknown", 10),
            new Subjects("Semester Electives (except Anatomy & Forensics)", "conceptual", "Unknown", 10),
            new Subjects("CP Biology", "cp", "Unknown", 10),
            new Subjects("Semester Electives (except Anatomy & Forensics)", "cp", "Unknown", 10),
            new Subjects("Honors Biology", "honors", "Unknown", 10),
            new Subjects("Semester Electives (except Anatomy & Forensics)", "honors", "Unknown", 10),
            new Subjects("AP Biology", "ap", "Unknown", 10),
            new Subjects("Honors Chemistry", "honors", "Unknown", 10),
            new Subjects("Semester Electives (except Anatomy & Forensics)", "honors", "Unknown", 10),
            new Subjects("Consumer Chemistry", "conceptual", "Unknown", 11),
            new Subjects("Semester Electives", "conceptual", "Unknown", 11),
            new Subjects("CP Chemistry", "cp", "Unknown", 11),
            new Subjects("ECE Environmental Science", "ap", "Unknown", 11),
            new Subjects("Anatomy", "cp/honors", "Unknown", 11),
            new Subjects("Physics", "cp/honors", "Unknown", 11),
            new Subjects("Semester Electives", "cp/honors", "Unknown", 11)
        };
        
        return scienceList;
    }
    
    public static Subjects[] addFineArts()
    {
        Subjects []fineArtsList = 
        {
            new Subjects("Graphic Design 1", "graphic", "Unknown", 9),
            new Subjects("Graphic Design 2", "graphic", "Unknown", 9),
            new Subjects("Art Skills", "graphic/drawing/illustration", "Unknown", 9),
            new Subjects("Ceramics & Sculpture 1", "ceramics", "Unknown", 9),
            new Subjects("Ceramics & Sculpture 2", "ceramics", "Unknown", 9),
            new Subjects("Drawing & Painting 1", "ceramics", "Unknown", 9),
            new Subjects("Photography 1", "drawing", "Unknown", 9),
            new Subjects("Photography 2/SCSU", "drawing", "Unknown", 9),
            new Subjects("Digital Photography", "drawing", "Unknown", 9),
            new Subjects("Drawing and Painting 1", "drawing", "Unknown", 9),
            new Subjects("Art Peer tutors", "other", "Unknown", 9),
            new Subjects("Drawing & Painting 2", "drawing & painting", "Unknown", 10),
            new Subjects("Illustration", "illustration", "Unknown", 10),
            new Subjects("Graphic Design 3", "graphic", "Unknown", 11),
            new Subjects("Advanced Art (Ceramics & Sculpture)", "ceramics", "Unknown", 11),
            new Subjects("Advanced Art (Drawing & Painting)", "drawing", "Unknown", 11),
            new Subjects("Advanced Photography", "photography", "Unknown", 11),
            new Subjects("ECE DMD 1002", "photography", "Unknown", 11),
            new Subjects("AP Art History", "other", "Unknown", 11),
            new Subjects("AP Studio Art", "graphic/ceramics/drawing/photography/illustration", "Unknown", 12)
        };
        
        return fineArtsList;
    }
    
    public static void printer(String type)
    {
        if (type.equals("english"))
        {
            System.out.println("A: Print CORE classes");
            System.out.println("B: Print COLLEGE classes");
            System.out.println("C: Print HONORS, AP, and ECE classes");
            System.out.println("D: Print ELECTIVES");
            System.out.println("E: Print ALL");
        }
        else if (type.equals("all"))
        {
            System.out.println("What would you like to do? Enter \"exit\" to exit");
            System.out.println("A: English");
            System.out.println("B: Math");
            System.out.println("C: Social Studies");
            System.out.println("D: Natural/Physical Science");
            System.out.println("E: Fine Arts");
            System.out.println("F: Additional Core");
        }
        else if (type.equals("math"))
        {
            System.out.println("A: Print BASIC classes");
            System.out.println("B: Print CP classes");
            System.out.println("C: Print HONORS, AP, and ECE classes");
            System.out.println("D: Print ALL");
        }
        else if (type.equals("social studies"))
        {
            System.out.println("A: Print CORE classes");
            System.out.println("B: Print CP classes");
            System.out.println("C: Print HONORS classes");
            System.out.println("D: Print AP/ECE classes");
            System.out.println("E: Print ALL");
        }
        else if (type.equals("science"))
        {
            System.out.println("A: Print CONCEPTUAL classes");
            System.out.println("B: Print CP classes");
            System.out.println("C: Print HONORS/ACCELERATED HONORS classes");
            System.out.println("D: Print AP/ECE classes");
            System.out.println("E: Print ALL");
        }
        else if (type.equals("fine arts"))
        {
            System.out.println("A: Print GRAPHIC DESIGN classes");
            System.out.println("B: Print CERAMICS & SCULPTURE classes");
            System.out.println("C: Print DRAWING & PAINTING classes");
            System.out.println("D: Print PHOTOGRAPHY classes");
            System.out.println("E: Print ILLUSTRATION classes");
            System.out.println("F: Print OTHER classes");
            System.out.println("G: Print ALL");
        }
    }
}