import java.util.*;

public class Tester
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        
        whitespace();
        largeText(1);
        System.out.println("Bʏ Ervin Owusu");
        System.out.println("Input a number choice for the corresponding options: \n");
        largeText(3);
        
        while (true)
        {
            int start = input.nextInt();
            
            if (start == 1)
            {
                input.nextLine();
                
                Subjects[] englishList = Index.addEnglish2();
                Subjects[] mathList = Index.addMath();
                Subjects[] socialStudiesList = Index.addSocialStudies();
                Subjects[] scienceList = Index.addScience();
                Subjects[] fineArtsList = Index.addFineArts();
                
                System.out.println();
                System.out.println("WOODLAND PROGRAM OF STUDIES INDEX");
                System.out.println("What information would you like to find? Enter a letter for the corresponding choices below.");
                System.out.println("enter \"exit\" to quit");
                
                System.out.println();
                
                // These print statements only appear once. Every other time, the Index.printer() method is called
                System.out.println("A: English");
                System.out.println("B: Math");
                System.out.println("C: Social Studies");
                System.out.println("D: Natural/Physical Science");
                System.out.println("E: Fine Arts");
                while (true)
                {
                    String choiceA = input.nextLine();
                    choiceA = choiceA.toLowerCase();
                    
                    if (choiceA.equals("a"))
                    {
                        System.out.println();
                        System.out.println("ENGLISH COURSES");
                        System.out.println("What would you like to do?");
                        
                        Index.printer("english");
                        
                        
                        while (true)
                        {
                            String choiceC = input.nextLine();
                            choiceC = choiceC.toLowerCase();
                        
                            if (choiceC.equals("a"))
                            {
                                whitespace();
                                System.out.println("—————————————————————————————————");
                                print2DArray(englishList, "core");
                                System.out.println("—————————————————————————————————");
                                break;
                            }
                            else if (choiceC.equals("b"))
                            {
                                whitespace();
                                System.out.println("—————————————————————————————————");
                                print2DArray(englishList, "college");
                                System.out.println("—————————————————————————————————");
                                break;
                            }
                            else if (choiceC.equals("c"))
                            {
                                whitespace();
                                System.out.println("—————————————————————————————————");
                                print2DArray(englishList, "honors");
                                System.out.println("—————————————————————————————————");
                                break;
                            }
                            else if (choiceC.equals("d"))
                            {
                                whitespace();
                                System.out.println("—————————————————————————————————");
                                print2DArray(englishList, "elective");
                                System.out.println("—————————————————————————————————");
                                break;
                            }
                            else if (choiceC.equals("e"))
                            {
                                whitespace();
                                System.out.println("—————————————————————————————————");
                                print2DArray(englishList, "all");
                                System.out.println("—————————————————————————————————");
                                break;
                            }
                            else
                            {
                                System.out.println("Invalid choice, please try again.");
                            }
                        }
                        
                        System.out.println();
                        Index.printer("all");
                        
                    }
                    
                    else if (choiceA.equals("b"))
                    {
                        System.out.println();
                        System.out.println("MATH COURSES");
                        System.out.println("What would you like to do?");
                        
                        Index.printer("math");
                        
                        while (true)
                        {
                            String choiceC = input.nextLine();
                            choiceC = choiceC.toLowerCase();
                        
                            if (choiceC.equals("a"))
                            {
                                whitespace();
                                System.out.println("—————————————————————————————————");
                                print2DArray(mathList, "basic");
                                System.out.println("—————————————————————————————————");
                                break;
                            }
                            else if (choiceC.equals("b"))
                            {
                                whitespace();
                                System.out.println("—————————————————————————————————");
                                print2DArray(mathList, "cp");
                                System.out.println("—————————————————————————————————");
                                break;
                            }
                            else if (choiceC.equals("c"))
                            {
                                whitespace();
                                System.out.println("—————————————————————————————————");
                                print2DArray(mathList, "honors");
                                System.out.println("—————————————————————————————————");
                                break;
                            }
                            else if (choiceC.equals("d"))
                            {
                                whitespace();
                                System.out.println("—————————————————————————————————");
                                print2DArray(mathList, "all");
                                System.out.println("—————————————————————————————————");
                                break;
                            }
                            else
                            {
                                System.out.println("Invalid choice, please try again.");
                            }
                        }
                        
                        System.out.println();
                        Index.printer("all");
                    }
                    else if (choiceA.equals("c"))
                    {
                        System.out.println();
                        System.out.println("SOCIAL STUDIES COURSES");
                        System.out.println("What would you like to do?");
                        
                        Index.printer("social studies");
                        
                        while (true)
                        {
                            String choiceC = input.nextLine();
                            choiceC = choiceC.toLowerCase();
                        
                            if (choiceC.equals("a"))
                            {
                                whitespace();
                                System.out.println("—————————————————————————————————");
                                print2DArray(socialStudiesList, "core");
                                System.out.println("—————————————————————————————————");
                                break;
                            }
                            else if (choiceC.equals("b"))
                            {
                                whitespace();
                                System.out.println("—————————————————————————————————");
                                print2DArray(socialStudiesList, "cp");
                                System.out.println("—————————————————————————————————");
                                break;
                            }
                            else if (choiceC.equals("c"))
                            {
                                whitespace();
                                System.out.println("—————————————————————————————————");
                                print2DArray(socialStudiesList, "honors");
                                System.out.println("—————————————————————————————————");
                                break;
                            }
                            else if (choiceC.equals("d"))
                            {
                                whitespace();
                                System.out.println("—————————————————————————————————");
                                print2DArray(socialStudiesList, "ap");
                                System.out.println("—————————————————————————————————");
                                break;
                            }
                            else if (choiceC.equals("e"))
                            {
                                whitespace();
                                System.out.println("—————————————————————————————————");
                                print2DArray(socialStudiesList, "all");
                                System.out.println("—————————————————————————————————");
                                break;
                            }
                            else
                            {
                                System.out.println("Invalid choice, please try again.");
                            }
                        }
                        
                        System.out.println();
                        Index.printer("all");
                    }
                    else if (choiceA.equals("d"))
                    {
                        System.out.println();
                        System.out.println("SCIENCE COURSES");
                        System.out.println("What would you like to do?");
                        
                        Index.printer("science");
                        
                         while (true)
                        {
                            String choiceC = input.nextLine();
                            choiceC = choiceC.toLowerCase();
                        
                            if (choiceC.equals("a"))
                            {
                                whitespace();
                                System.out.println("—————————————————————————————————");
                                print2DArray(scienceList, "conceptual");
                                System.out.println("—————————————————————————————————");
                                break;
                            }
                            else if (choiceC.equals("b"))
                            {
                                whitespace();
                                System.out.println("—————————————————————————————————");
                                print2DArray(scienceList, "cp");
                                System.out.println("—————————————————————————————————");
                                break;
                            }
                            else if (choiceC.equals("c"))
                            {
                                whitespace();
                                System.out.println("—————————————————————————————————");
                                print2DArray(scienceList, "honors");
                                System.out.println("—————————————————————————————————");
                                break;
                            }
                            else if (choiceC.equals("d"))
                            {
                                whitespace();
                                System.out.println("—————————————————————————————————");
                                print2DArray(scienceList, "ap");
                                System.out.println("—————————————————————————————————");
                                break;
                            }
                            else if (choiceC.equals("e"))
                            {
                                whitespace();
                                System.out.println("—————————————————————————————————");
                                print2DArray(scienceList, "all");
                                System.out.println("—————————————————————————————————");
                                break;
                            }
                            else
                            {
                                System.out.println("Invalid choice, please try again.");
                            }
                        }
                        
                        
                        System.out.println();
                        Index.printer("all");
                    }
                    else if (choiceA.equals("e"))
                    {
                        System.out.println();
                        System.out.println("FINE ARTS COURSES");
                        System.out.println("What would you like to do?");
                        
                        Index.printer("fine arts");
                        
                         while (true)
                        {
                            String choiceC = input.nextLine();
                            choiceC = choiceC.toLowerCase();
                        
                            if (choiceC.equals("a"))
                            {
                                whitespace();
                                System.out.println("—————————————————————————————————");
                                print2DArray(fineArtsList, "graphic");
                                System.out.println("—————————————————————————————————");
                                break;
                            }
                            else if (choiceC.equals("b"))
                            {
                                whitespace();
                                System.out.println("—————————————————————————————————");
                                print2DArray(fineArtsList, "ceramics");
                                System.out.println("—————————————————————————————————");
                                break;
                            }
                            else if (choiceC.equals("c"))
                            {
                                whitespace();
                                System.out.println("—————————————————————————————————");
                                print2DArray(fineArtsList, "drawing");
                                System.out.println("—————————————————————————————————");
                                break;
                            }
                            else if (choiceC.equals("d"))
                            {
                                whitespace();
                                System.out.println("—————————————————————————————————");
                                print2DArray(fineArtsList, "photography");
                                System.out.println("—————————————————————————————————");
                                break;
                            }
                            else if (choiceC.equals("e"))
                            {
                                whitespace();
                                System.out.println("—————————————————————————————————");
                                print2DArray(fineArtsList, "illustration");
                                System.out.println("—————————————————————————————————");
                                break;
                            }
                            else if (choiceC.equals("f"))
                            {
                                whitespace();
                                System.out.println("—————————————————————————————————");
                                print2DArray(fineArtsList, "other");
                                System.out.println("—————————————————————————————————");
                                break;
                            }
                            else if (choiceC.equals("g"))
                            {
                                whitespace();
                                System.out.println("—————————————————————————————————");
                                print2DArray(fineArtsList, "all");
                                System.out.println("—————————————————————————————————");
                                break;
                            }
                            else
                            {
                                System.out.println("Invalid choice, please try again.");
                            }
                        }
                        
                        System.out.println();
                        Index.printer("all");
                    }
                    else if (choiceA.equals("exit"))
                    {
                        System.out.println("Exting . . .");
                        System.out.println();
                        
                        whitespace();
                        System.out.println("Welcome Back!");
                        System.out.println();
                        
                        largeText(3);
                        
                        break;
                    }
                    else
                    {
                        System.out.println("invalid choice. Please try again.");
                    }
            
            }
                }
                else if (start == 2)
                {
                    /* =========================================================== SCHEDULE ORGANIZER START =========================================================== */
                    /* =========================================================== SCHEDULE ORGANIZER START =========================================================== */
                    /* =========================================================== SCHEDULE ORGANIZER START =========================================================== */
                    
                    Classes[] aDay = new Classes[4]; 
                    Classes[] bDay = new Classes[4];
                    
                    input.nextLine();
                    
                    System.out.println();
                    System.out.println("A DAY INFORMATION");
                    line();
                    
                    System.out.println("Enter your schedule in THIS FORMAT: \n \"Class Name - Teacher\" \nExclude lunch and advisory");
                    for (int i = 0; i < aDay.length; i++)
                    {
                        String choice;
                        
                        while (true)
                        {
                            choice = input.nextLine();

                            if (choice.indexOf(" - ") >= 0)
                            {
                                break;
                            }
                            else if (choice.indexOf("-") >= 0)
                            {
                                String temp = choice.substring(0, choice.indexOf("-")) + " - " + choice.substring(choice.indexOf("-")+1);
                                choice = temp;
                                break;
                            }
                            else if (choice.indexOf("- ") >= 0)
                            {
                                String temp = choice.substring(0, choice.indexOf("-")) + " - " + choice.substring(choice.indexOf("-")+2);
                                choice = temp;
                                break;
                            }
                            else
                            {
                                System.out.println("Invalid choice. Please make sure your input is informatted exactly as it is above, with appropriate spacing.");
                            }
                        }
                        
                        int index = choice.indexOf("-");
                        String final1 = choice.substring(0, index-1);
                        String final2 = choice.substring(index+2);
                        
                        aDay[i] = new Classes(final1, final2);
                    }
                    System.out.println();
                    System.out.println("B DAY INFORMATION");
                    line();
                    
                    for (int i = 0; i < bDay.length; i++)
                    {
                        String choice;
                        
                        while (true)
                        {
                            choice = input.nextLine();
                            
                            if (choice.indexOf(" - ") >= 0)
                            {
                                break;
                            }
                            else if (choice.indexOf("-") >= 0)
                            {
                                String temp = choice.substring(0, choice.indexOf("-")) + " - " + choice.substring(choice.indexOf("-")+1);
                                choice = temp;
                                break;
                            }
                            else if (choice.indexOf("- ") >= 0)
                            {
                                String temp = choice.substring(0, choice.indexOf("-")) + " - " + choice.substring(choice.indexOf("-")+2);
                                choice = temp;
                                break;
                            }
                            else
                            {
                                System.out.println("Invalid choice. Please make sure your input is informatted exactly as it is above, with appropriate spacing.");
                            }
                        }
                        
                        int index = choice.indexOf("-");
                        String final1 = choice.substring(0, index-1);
                        String final2 = choice.substring(index+2);
                        
                        bDay[i] = new Classes(final1, final2);
                    }
                    
                    System.out.println();
                    System.out.println("What lunch block do you have on A day? \n1: First \n2: Second \n3: Third");
                    int choiceADay = 0;
                    
                    while (true)
                    {
                        choiceADay = input.nextInt();
                        
                        if (choiceADay < 1 || choiceADay > 3)
                        {
                            System.out.println("Invalid choice, please enter either 1, 2, or 3");
                        }
                        else
                        {
                            break;
                        }
                    }
                    
                    System.out.println();
                    System.out.println("What lunch block do you have on B day? \n1: First \n2: Second \n3: Third");
                    int choiceBDay = 0;
                    
                    while (true)
                    {
                        choiceBDay = input.nextInt();
                        
                        if (choiceBDay < 1 || choiceBDay > 3)
                        {
                            System.out.println("Invalid choice, please enter either 1, 2, or 3");
                        }
                        else
                        {
                            break;
                        }
                    }
                    
                     while (true)
                    {
                        System.out.println();
                        System.out.println("What would you like to do? Enter an int for the following:");
                        System.out.println("1. Print schedule for a certain day \n2. Print a list of teachers \n3. Print a list of classes \n4. Amend list \n5. Exit");
                        int choiceC = input.nextInt();
                        
                        if (choiceC == 1)
                        {
                            input.nextLine();
                            System.out.println("What day? (a/b)");
                            String choiceD = input.nextLine();
                            
                            if (choiceD.equals("a"))
                            {
                                whitespace();
                                line();
                                Classes.printSchedule(aDay, choiceADay);
                                line();
                                /* OLD VERSION
                                System.out.println();
                                for (int i = 0; i < aDay.length; i++)
                                {
                                    System.out.println("Block " + i+1 + ": " +  aDay[i]);
                                }
                                line();
                                System.out.println();
                                */
                            }
                            else
                            {
                                whitespace();
                                line();
                                Classes.printSchedule(bDay, choiceBDay);
                                line();
                            }
                        }
                        else if (choiceC == 2)
                        {
                            whitespace();
                            line();
                            System.out.println("A Day Teachers: ");
                            printTeachers(aDay);
                            
                            System.out.println();
                            
                            System.out.println("B Day Teachers: ");
                            printTeachers(bDay);
                            
                            line();
                        }
                        else if (choiceC == 3)
                        {
                            whitespace();
                            line();
                            System.out.println("A Day Classes: ");
                            printClasses(aDay);
                            
                            System.out.println();
                            
                            System.out.println("B Day Classes: ");
                            printClasses(bDay);
                            
                            line();
                        }
                        else if (choiceC == 4)
                        {
                            input.nextLine();
                            whitespace();
                            System.out.println("Which day is the schedule in? (a/b)");
                            
                            while (true)
                            {
                                String choiceD = input.nextLine();
                                choiceD = choiceD.toLowerCase();
                                
                                if (choiceD.equals("a"))
                                {
                                    System.out.println("Which A DAY class do you want to change? Enter an int for the following: ");
                                    
                                    for (int i = 0; i < aDay.length; i++)
                                    {
                                        System.out.println(i+1 + ": " + aDay[i]);
                                    }
                                    
                                    int classChoice = 0;
                                    
                                    while (true)
                                    {
                                        classChoice = input.nextInt();
                                        
                                        if (classChoice > aDay.length || classChoice < 1)
                                        {
                                            System.out.println("Invalid choice. Please select a range within the number of classes.");
                                        }
                                        else
                                        {
                                            break;
                                        }
                                    }
                                    
                                    input.nextLine();
                                    
                                    System.out.println("Enter the class name");
                                    String name = input.nextLine();
                                    System.out.println("Enter the teacher's name");
                                    String teacher = input.nextLine();
                                    
                                    aDay[classChoice-1] = new Classes(name, teacher);
                                    
                                    System.out.println();
                                    System.out.println("Class amended successfully! \nCurrent Schedule for A Day:");
                                    for (int i = 0; i < aDay.length; i++)
                                    {
                                        System.out.println(i+1 + ": " + aDay[i]);
                                    }
                                    break;
                                }
                                else if (choiceD.equals("b"))
                                {
                                    System.out.println("Which B DAY class do you want to change? Enter an int for the following: ");
                                    
                                    for (int i = 0; i < bDay.length; i++)
                                    {
                                        System.out.println(i+1 + ": " + bDay[i]);
                                    }
                                    
                                    int classChoice = 0;
                                    
                                    while (true)
                                    {
                                        classChoice = input.nextInt();
                                        
                                        if (classChoice > aDay.length || classChoice < 1)
                                        {
                                            System.out.println("Invalid choice. Please select a range within the number of classes.");
                                        }
                                        else
                                        {
                                            break;
                                        }
                                    }
                                    
                                    input.nextLine();
                                    
                                    System.out.println("Enter the class name");
                                    String name = input.nextLine();
                                    System.out.println("Enter the teacher's name");
                                    String teacher = input.nextLine();
                                    
                                    bDay[classChoice-1] = new Classes(name, teacher);
                                    
                                    System.out.println();
                                    System.out.println("Class amended successfully! \nCurrent Schedule for B Day:");
                                    for (int i = 0; i < bDay.length; i++)
                                    {
                                        System.out.println(i+1 + ": " + bDay[i]);
                                    }
                                    break;
                                }
                                else
                                {
                                    System.out.println("Invalid choice. Please enter a or b");
                                }
                            }
                        }
                        else if (choiceC == 5)
                        {
                            
                            System.out.println("Exting . . .");
                            System.out.println();
                            
                            System.out.println();
                            System.out.println("Welcome Back!");
                            System.out.println();
                            
                            largeText(3);
                            input.nextLine();
                            break;
                        }
                        else
                        {
                            System.out.println("Not a valid choice, please try again.");
                        }
                    }
                    
                }
                else if (start == 7)
                {
                    System.out.println("Exiting System . . .");
                    break;
                }
                else if (start == 3)
                {
                    System.out.println("Enter your vocabulary in THIS FORMAT: \n \"Term - Definition\"");
                    System.out.println("enter \"exit\" to finish");
                    input.nextLine();
                    ArrayList<String> vocabArrayList = new ArrayList<String>();
                    
                    while (true)
                    {
                        String choice = input.nextLine();
                        
                        if (choice.equals("exit"))
                        {
                            break;
                        }
                        else if (choice.indexOf(" - ") >= 0)
                        {
                            vocabArrayList.add(choice);
                        }
                        else if (choice.indexOf("-") >= 0)
                        {
                            String temp = choice.substring(0, choice.indexOf("-")) + " - " + choice.substring(choice.indexOf("-")+1);
                            vocabArrayList.add(temp);
                        }
                        else if (choice.indexOf("- ") >= 0)
                        {
                            String temp = choice.substring(0, choice.indexOf("-")) + " - " + choice.substring(choice.indexOf("-")+2);
                            vocabArrayList.add(temp);
                        }
                        else
                        {
                            System.out.println("Invalid choice. Please make sure your input is informatted exactly as it is above, with appropriate spacing.");
                        }
                        /*
                        if (choice.equals("exit"))
                        {
                            break;
                        }
                        else if (choice.indexOf(" - ") <= -1)
                        {
                            System.out.println("Invalid choice. Please make sure your input is informatted exactly as it is above, with appropriate spacing.");
                        }
                        else
                        {
                            vocabArrayList.add(choice);
                        }
                        */
                    }
                    
                    String[][] vocabList = new String[2][vocabArrayList.size()];
                    
                    for (int i = 0; i < vocabList[0].length; i++)
                    {
                        int index = vocabArrayList.get(i).indexOf("-");
                        String final1 = vocabArrayList.get(i).substring(0, index-1);
                        String final2 = vocabArrayList.get(i).substring(index+2);
                        
                        vocabList[0][i] = final1.toLowerCase();
                        vocabList[1][i] = final2;
                    }
                    
                    whitespace();
                    System.out.println("Your final vocab list");
                    line();
                    for (int i = 0; i < vocabList[0].length; i++)
                    {
                        System.out.println(i+1 + ": " + vocabList[0][i] + " - " + vocabList[1][i]);
                    }
                    
                    System.out.println();

                    while (true)
                    {
                        System.out.println();
                        System.out.println("Would you like to make any changes? (y/n)");
                        
                        String choiceB = input.nextLine();
                        
                        if (choiceB.equals("y") || choiceB.equals("yes"))
                        {
                            int choiceC = 0;
                            
                            System.out.println("Enter the line number that you want to change (refer to the list above)");
                            
                            while (true)
                            {
                                choiceC = input.nextInt();
                            
                                if (choiceC > vocabList[0].length || choiceC < 1)
                                {
                                    System.out.println("Invalid choice. PLease select a number within the range.");
                                }
                                else
                                {
                                    break;
                                }
                            }
                            
                            System.out.println("Enter your NEW vocabulary in the SAME FORMAT as before: \n \"Term - Definition \"");
                            input.nextLine();
                            while (true)
                            {
                                String choiceD = input.nextLine();
                                
                                if (choiceD.indexOf(" - ") <= -1)
                                {
                                    System.out.println("Invalid choice. Please make sure your input is formatted exactly as it is above, with appropriate spacing.");
                                }
                                else
                                {
                                    int index = choiceD.indexOf("-");
                                    String final1 = choiceD.substring(0, index-1);
                                    String final2 = choiceD.substring(index+2);
                            
                                    vocabList[0][choiceC-1] = final1.toLowerCase();
                                    vocabList[1][choiceC-1] = final2;
                                    
                                    break;
                                }
                            }
                            
                            System.out.println();
                            System.out.println("CHANGE SUCCESSFULLY MADE!");
                            line();
                            for (int i = 0; i < vocabList[0].length; i++)
                            {
                                if (i == choiceC-1)
                                {
                                    System.out.println("(new) " + (i + 1) + ": " + vocabList[0][i] + " - " + vocabList[1][i]);
                                }
                                else
                                {
                                    System.out.println(i+1 + ": " + vocabList[0][i] + " - " + vocabList[1][i]);
                                }
                            }
                            line();
                        }
                        else
                        {
                            break;
                        }
                    }
                    
                    System.out.println("Choose a study type, or exit: \n1: Flashcards \n2: exit");
                    
                    while (true)
                    {
                        int choice1 = input.nextInt();

                        if (choice1 == 2)
                        {
                            input.nextLine();
                            System.out.println("Welcome Back!");
                            System.out.println();
                            
                            largeText(3);
                            break;
                        }
                        else if (choice1 == 1)
                        {
                            whitespace("none", vocabList, 0);
                            input.nextLine();
                            System.out.println("Type \"exit\", \"leave\", or \"-1\" at any time to quit");

                            while (true)
                            {
                                int random = (int)(Math.random() * (vocabList[0].length) + 1);
                                random--;
                                System.out.println(vocabList[1][random]);
                                String choice2 = input.nextLine().toLowerCase();
                                
                                if (choice2.equals(vocabList[0][random]))
                                {
                                    whitespace("correct", vocabList, 0);
                                }
                                else if (choice2.equals("exit") || choice2.equals("leave") || choice2.equals("-1"))
                                {
                                    System.out.println();
                                    System.out.println("Choose a study type, or exit: \n1: Flashcards \n2: exit");
                                    break;
                                }
                                else
                                {
                                    whitespace("incorrect", vocabList, random);
                                }
                            }
                        }
                        else
                        {
                            System.out.println("Invalid");
                        }
                    }
                    
                    
                    
                }
                if (start == 4)
                {
                    while (true)
                    {
                        System.out.println("Quadratic Equation Solver \nax^2 + bx + c");
                        System.out.println("Enter the value for a");
                        int valueA = input.nextInt();
                        System.out.println("Enter the value for b");
                        int valueB = input.nextInt();
                        System.out.println("Enter the value for c");
                        int valueC = input.nextInt();
                
                        // Equation ( x = -b ± √b^2 - 4ac ) / 2a
                        System.out.println("Step #1: Do " + valueB + "^2");
                        double step1 = Math.pow(valueB, 2);
                        System.out.println(step1);
                        
                        System.out.println("Step #2: Do -4(" + valueA + ")(" + valueC + ")");
                        double step2 = (-4 * valueA * valueC);
                        System.out.println(step2);
                        
                        System.out.println("Step #3: Combine these and square root it: √" + (step1 + step2));
                        double step3 = (step1 + step2);
                        step3 = Math.sqrt(step3);
                        
                        // checks to see if the discriminant is negative.
                        if (Double.isNaN(step3))
                        {
                            whitespace();
                            System.out.println("You can't square root a negative number. \nThere are no real solutions.");

                                System.out.println("(To use the calculator again, please select the 4th option again, or choose something else.");
                                System.out.println();
                                
                                largeText(3);
                                input.nextLine();
                                break;
                        }
                        System.out.println(step3);
                        
                        System.out.println("Step #4: Now, all we have left is (-" + valueB + "±" + step3 + ") / 2(" + valueC + ")");
                        valueA = valueA * 2;
                        valueB = valueB * -1;
                        System.out.println("(" + valueB + " + " + step3 + ") / " + valueC);
                        double answerA = (valueB + step3);
                        answerA = answerA / valueA;
                        System.out.println(answerA);
                        
                        System.out.println("(" + valueB + " - " + step3 + ") / " + valueC);
                        double answerB = (valueB - step3);
                        answerB = answerB / valueA;
                        System.out.println(answerB);
                        
                        System.out.println("The solution to the quation is: ");
                        System.out.println((int) answerA + " OR " + (int) answerB);
                        
                        input.nextLine();
                        
                        System.out.println("Would you like to use the calculator again? (y/n)");
                        String choice = input.nextLine();
                        
                        if (choice.equals("n") || choice.equals("no"))
                        {
                            System.out.println("Welcome back! What would you like to do?");
                            System.out.println();
                            
                            largeText(3);
                            break;
                        }
                    }
                }
                if (start == 5)
                {
                    System.out.println("Input each class grade. Enter -1 to finish");
                    ArrayList<Double> gradeList = new ArrayList<Double>();
                    
                    while (true)
                    {
                        double grade = input.nextDouble();
                        
                        if (grade == -1)
                        {
                            break;
                        }
                        else
                        {
                            gradeList.add(grade);
                        }
                    }
                    
                    double temp = 0;
                    
                    for (Double i : gradeList)
                    {
                        temp += i;
                    }
                    
                    temp = temp / gradeList.size();
                    
                    line();
                    System.out.println("Average for " + gradeList.size() + " grades: " + temp);
                    line();
                    
                    largeText(3);
                }
                else if (start == 6)
                {
                    whitespace();
                    largeText(2);
                    
                    System.out.println("Enter an int to play the corresponding game");
                    System.out.println("1: Wordle");
                    System.out.println("2: Trivia 36");
                    System.out.println("3: Back to main menu");
                    
                    while (true)
                    {
                        int start2 = input.nextInt();
                        
                        if (start2 == 1)
                        {
                            input.nextLine();
                            Game.whitespace("none");
                            Game.bigText("wordle");
                    
                            Game wordle = new Game();

                            Game.directions();
                            
                            wordle.printBoard();
                            
                            int tries = 5;
                            int counter = -1;
                            
                            while (tries >= 0)
                            {   
                                String choice;
                                
                                while (true)
                                {
                                    choice = input.nextLine();
                                    
                                    if (choice.equals("exit"))
                                    {
                                        break;
                                    }
                                    else if (choice.length() != 5)
                                    {
                                        System.out.println("Word must be 5 letters long. Try again.");
                                    }
                                    else if (wordle.isValid(choice) == false)
                                    {
                                        System.out.println("Word not found in the english dictionary. Try again");
                                    }
                                    else
                                    {
                                        break;
                                    }
                                }
                                
                                if (choice.equals("exit"))
                                {
                                    System.out.println("Enter an int to play the corresponding game");
                                    System.out.println("1: Wordle");
                                    System.out.println("2: Trivia 36");
                                    System.out.println("3: Back to main menu");
                                    break;
                                }
                                
                                counter++;
                                tries--;
                                
                                Game.whitespace("none");
                                Game.bigText("wordle");
                            
                                System.out.println();
                                Game.directions();
                            
                                wordle.update(choice, counter);
                                
                                if (counter != -1)
                                {
                                    if (counter == 5)
                                    {
                                        wordle.printBoard();
                                        if (wordle.isSolved(choice))
                                        {
                                            System.out.println("CORRECT!\n");
                                            
                                            System.out.println("Enter an int to play the corresponding game");
                                            System.out.println("1: Wordle");
                                            System.out.println("2: Trivia 36");
                                            System.out.println("3: Back to main menu");
                                            
                                            break;
                                        }
                                        else
                                        {
                                            System.out.println("YOU LOSE. \nThe corret word was: " + wordle.getWord().toUpperCase());
                                            System.out.println();
                                            
                                            System.out.println("Enter an int to play the corresponding game");
                                            System.out.println("1: Wordle");
                                            System.out.println("2: Trivia 36");
                                            System.out.println("3: Back to main menu");
                                        }
                                        break;
                                    }
                                    else
                                    {
                                        wordle.checkLetter(choice, counter);
                                    }
                                }
                                
                                wordle.printBoard();
                                
                                if (wordle.isSolved(choice))
                                {
                                    System.out.println("CORRECT!");
                                    System.out.println();
                                            
                                    System.out.println("Enter an int to play the corresponding game");
                                    System.out.println("1: Wordle");
                                    System.out.println("2: Trivia 36");
                                    System.out.println("3: Back to main menu");
                                    
                                    break;
                                }
                                
                            }
                        }
                        else if (start2 == 2)
                        {
                            String playerA;
                            String playerB;
                            
                            String[][] trivia = triviaQuestions();
                            whitespace();

                            input.nextLine();
                            System.out.println("Player vs Player");
                            System.out.println("Enter Player A's username...");
                            playerA = input.nextLine();
                            
                            System.out.println("Enter Player B's username...");
                            playerB = input.nextLine();
                            whitespace();
                            
                            System.out.println(playerA + " vs " + playerB + "\n");
                            System.out.println("HOW TO PLAY: \nEach player starts out with 36 spaces, and will take turns rolling a dice and answering trivia questions.");
                            System.out.println("The goal is to run out of spaces before the other player does. Answering a question correctly will remove the amount of spaces that you rolled.");
                            System.out.println("Answering incorrectly will cause you to add the amount of spaces you rolled + 1. \n");
                            System.out.println("Important: \nBlank responses count as incorrect answers\nYou lose once you go over 70 points");
                            System.out.println();
                            
                            int counter = (int)(Math.random() * ((2 - 1) + 1)) + 1;
                            int aScore = 36;
                            int bScore = 36;
                            int dice = 0;
                            int random = 0;
                            
                            while (true)
                            {
                                dice = (int)(Math.random() * ((6 - 1) + 1)) + 1;
                                random = (int)(Math.random() * ((trivia[0].length-1 + 0) + 0));

                                if (aScore <= 0)
                                {
                                    int x = playerA.length() + 6;
                                    String line = "👑";
                                    while (x > 0)
                                    {
                                        line += " - 👑";
                                        x--;
                                    }
                                    
                                    System.out.println(line + "\n" + playerA + " WINS! \n" + line);
                                    System.out.println();
                                            
                                    System.out.println("Play again?");
                                    System.out.println("1: Wordle");
                                    System.out.println("2: Trivia 36");
                                    System.out.println("3: Back to main menu");
                                    break;
                                }
                                if (bScore <= 0)
                                {
                                    int x = playerB.length() + 6;
                                    String line = "👑";
                                    while (x > 0)
                                    {
                                        line += " - 👑";
                                        x--;
                                    }
                                    
                                    System.out.println(line + "\n" + playerB + " WINS! \n" + line);
                                    System.out.println();
                                            
                                    System.out.println("Play again?");
                                    System.out.println("1: Wordle");
                                    System.out.println("2: Trivia 36");
                                    System.out.println("3: Back to main menu");
                                    break;
                                }
                                if (aScore > 70)
                                {
                                    int x = playerB.length() + 6;
                                    String line = "👑";
                                    while (x > 0)
                                    {
                                        line += " - 👑";
                                        x--;
                                    }
                                    
                                    System.out.println(playerA + " gained over 70 points.");
                                    System.out.println(line + "\n" + playerB + " WINS! \n" + line);
                                    System.out.println();
                                            
                                    System.out.println("Play again?");
                                    System.out.println("1: Wordle");
                                    System.out.println("2: Trivia 36");
                                    System.out.println("3: Back to main menu");
                                    break;
                                }
                                if (bScore > 70)
                                {
                                    int x = playerB.length() + 6;
                                    String line = "👑";
                                    while (x > 0)
                                    {
                                        line += " - 👑";
                                        x--;
                                    }
                                    
                                    System.out.println(playerB + " gained over 70 points.");
                                    System.out.println(line + "\n" + playerA + " WINS! \n" + line);
                                    System.out.println();
                                            
                                    System.out.println("Play again?");
                                    System.out.println("1: Wordle");
                                    System.out.println("2: Trivia 36");
                                    System.out.println("3: Back to main menu");
                                    break;
                                }
                                
                                if (counter % 2 == 0)
                                {
                                    System.out.println(playerA + " is up");
                                    System.out.println("Press ENTER to roll");
                                    input.nextLine();
                                    
                                    System.out.println(playerA + " rolled a " + dice);
                                    
                                    System.out.println(trivia[0][random]);
                                    String answer = input.nextLine();
                                    answer = answer.toLowerCase();
                                    
                                    if (answer.equals("") || answer.equals(" "))
                                    {
                                        dice++;
                                        aScore += dice;
                                        gameWhitespaceA(false, playerA, aScore, dice, playerB, bScore);
                                        System.out.println();
                                        counter++;
                                    }
                                    else if (trivia[1][random].indexOf(answer) >= 0)
                                    {
                                        aScore -= dice;
                                        gameWhitespaceA(true, playerA, aScore, dice, playerB, bScore);
                                        System.out.println();
                                        counter++;
                                    }
                                    else
                                    {
                                        dice++;
                                        aScore += dice;
                                        gameWhitespaceA(false, playerA, aScore, dice, playerB, bScore);
                                        System.out.println();
                                        counter++;
                                    }
                                }
                                else
                                {
                                    System.out.println(playerB + " is up");
                                    
                                    System.out.println("Press ENTER to roll");
                                    input.nextLine();
                                    
                                    System.out.println(playerB + " rolled a " + dice);
                                    
                                    System.out.println(trivia[0][random]);
                                    String answer = input.nextLine();
                                    answer = answer.toLowerCase();
                                    
                                    if (answer.equals("") || answer.equals(" "))
                                    {
                                        dice++;
                                        bScore += dice;
                                        gameWhitespaceB(false, playerB, bScore, dice, playerA, aScore);
                                        System.out.println();
                                        counter++;
                                    }
                                    else if (trivia[1][random].indexOf(answer) >= 0)
                                    {
                                        bScore -= dice;
                                        gameWhitespaceB(true, playerB, bScore, dice, playerA, aScore);
                                        System.out.println();
                                        counter++;
                                    }
                                    else
                                    {
                                        dice++;
                                        bScore += dice;
                                        gameWhitespaceB(false, playerB, bScore, dice, playerA, aScore);
                                        System.out.println();
                                        counter++;
                                    }
                                }
                            }
                        }
                        else if (start2 == 3)
                        {
                            whitespace();
                            System.out.println("Welcome Back!\n");
                            largeText(3);
                            break;
                        }
                        else
                        {
                            System.out.println("Not valid. Try again");
                        }
                    }
                }
                else
                {
                    System.out.println("Invalid choice. Please try again");
                }
            }
    }
    /* =========================================================== METHODS =========================================================== */
    /* =========================================================== METHODS =========================================================== */
    /* =========================================================== METHODS =========================================================== */
   
    public static String[][] triviaQuestions()
    {
        String[][] arr = new String[][]
        {
            {
                "How many METERS is ONE lap on the Woodland Track? (enter a number)", 
                "What is the largest ocean?", 
                "What is often seen as the smallest unit of memory?",
                "Which planet is the hottest in the solar system?",
                "When was Woodland Regional High School founded?",
                "What’s the hardest rock?",
                "Which chess piece can only move diagonally?",
                "What is the most common vowel in the English alphabet?",
                "What is a community of ants called?",
                "What is the full name of the first element on the Periodic Table?",
                "What unit measures spiciness?",
                "What is the only fruit that has its seeds on the outside?",
                "What is the longest bone in the human body?",
                "Who was the first human to step on the Moon?",
                "Name one planet that is smaller than Earth",
                "Name one of phases on the Moon",
                "How many legs does a lobster have?",
                "Which is the smallest ocean in the world?",
                "Which continent has the most countries?",
                "Which is the continent on Earth?",
                "What is the imaginary line that divides Earth into the Western Hemisphere and the Eastern Hemisphere?",
                "Who was the first US president to get impeached",
                "Where did the olympic games originate?",
                "What comes after million, billion, and trillion? ",
                "What is the basic unit of all living things?",
                "Who wrote the novel ‘The Great Gatsby’?",
                "First president of the United States?"
            },
            
            {
                "400 400m four hundred fourhundred", 
                "pacific the pacific thepacific pacificocean thepacificocean pacific ocean the pacific ocean",
                "kilobyte",
                "veuns",
                "2001 01",
                "diamond",
                "bishop",
                "e",
                "colony",
                "hydrogen",
                "scoville",
                "strawberry",
                "femur",
                "neil armstrong",
                "mercury venus mars",
                "new moon waxing crescent first quarter waxing gibbous full moon waning gibbous third quarter waning crescent",
                "10 ten",
                "arctic the arctic thearctic",
                "africa",
                "asia",
                "prime meridian primemeridian",
                "andrew johnson",
                "greece",
                "quadrillion",
                "cell",
                "scott fitzgerald",
                "george washington"
            }
        };
        
        return arr;
    }
    
    public static void gameWhitespaceA(boolean type, String playerA, int scoreA, int incrementA, String playerB, int scoreB)
    {
        if (type == true)
        {
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("𝕊ℂ𝕆ℝ𝔼𝔹𝕆𝔸ℝ𝔻");
            System.out.println("-------------------");
            System.out.println(playerA + ": " + scoreA + " (-" + incrementA + ")");
            System.out.println(playerB + ": " + scoreB);
            System.out.println("​");
            System.out.println("​");
            System.out.println(playerA + " Answered CORRECTLY!");
        }
        else
        {
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("𝕊ℂ𝕆ℝ𝔼𝔹𝕆𝔸ℝ𝔻");
            System.out.println("-------------------");
            System.out.println(playerA + ": " + scoreA + " (+" + incrementA + ")");
            System.out.println(playerB + ": " + scoreB);
            System.out.println("​");
            System.out.println("​");
            System.out.println(playerB + " Answered INCORRECTLY!");
        }
    }
    
    public static void gameWhitespaceB(boolean type, String playerB, int scoreB, int incrementB, String playerA, int scoreA)
    {
        if (type == true)
        {
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("𝕊ℂ𝕆ℝ𝔼𝔹𝕆𝔸ℝ𝔻");
            System.out.println("-------------------");
            System.out.println(playerA + ": " + scoreA);
            System.out.println(playerB + ": " + scoreB + " (-" + incrementB + ")");
            System.out.println("​");
            System.out.println("​");
            System.out.println(playerB + " Answered CORRECTLY!");
        }
        else
        {
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("𝕊ℂ𝕆ℝ𝔼𝔹𝕆𝔸ℝ𝔻");
            System.out.println("-------------------");
            System.out.println(playerA + ": " + scoreA);
            System.out.println(playerB + ": " + scoreB + " (+" + incrementB + ")");
            System.out.println("​");
            System.out.println("​");
            System.out.println(playerB + " Answered INCORRECTLY!");
        }
    }
    
    public static void  largeText(int type)
    {
        if (type == 1)
        {
            System.out.println("░█████╗░░██████╗░█████╗░  ███████╗██╗███╗░░██╗░█████╗░██╗░░░░░");
            System.out.println("██╔══██╗██╔════╝██╔══██╗  ██╔════╝██║████╗░██║██╔══██╗██║░░░░░");
            System.out.println("██║░░╚═╝╚█████╗░███████║  █████╗░░██║██╔██╗██║███████║██║░░░░░");
            System.out.println("██║░░██╗░╚═══██╗██╔══██║  ██╔══╝░░██║██║╚████║██╔══██║██║░░░░░");
            System.out.println("╚█████╔╝██████╔╝██║░░██║  ██║░░░░░██║██║░╚███║██║░░██║███████╗");
            System.out.println("░╚════╝░╚═════╝░╚═╝░░╚═╝  ╚═╝░░░░░╚═╝╚═╝░░╚══╝╚═╝░░╚═╝╚══════╝");
        }
        else if (type == 2)
        {
            System.out.println("");
            System.out.println("░█████╗░██████╗░░█████╗░░█████╗░██████╗░███████╗");
            System.out.println("██╔══██╗██╔══██╗██╔══██╗██╔══██╗██╔══██╗██╔════╝");
            System.out.println("███████║██████╔╝██║░░╚═╝███████║██║░░██║█████╗░░");
            System.out.println("██╔══██║██╔══██╗██║░░██╗██╔══██║██║░░██║██╔══╝░░");
            System.out.println("██║░░██║██║░░██║╚█████╔╝██║░░██║██████╔╝███████╗");
            System.out.println("╚═╝░░╚═╝╚═╝░░╚═╝░╚════╝░╚═╝░░╚═╝╚═════╝░╚══════╝");
        }
        else if (type == 3)
        {
            System.out.println("𝗦𝗖𝗛𝗢𝗢𝗟 𝗥𝗘𝗟𝗔𝗧𝗘𝗗");
            System.out.println("1: Woodland Program of Studies Index");
            System.out.println("2: Schedule Organizer");
            System.out.println("3: Study Tool");
            System.out.println("4: Quadratic Caluclator");
            System.out.println("5: Grade Average Tool\n");
            
            System.out.println("𝗚𝗔𝗠𝗘𝗦");
            System.out.println("6: ARCADE\n");
            System.out.println("7: Exit Program.");
        }
    }
    
    public static void whitespace(String type, String[][] arr, int num)
    {
        if (type.equals("none"))
        {
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
        }
        else if (type.equals("correct"))
        {
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("Correct!");
        }
        else if (type.equals("incorrect"))
        {
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("Incorrect! The correct answer was: " + arr[0][num]);
        }
    }
    
    public static void whitespace()
    {
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
            System.out.println("​");
    }
    
    public static void printVocabList(String[][] arr)
    {
        for (int i = 0; i < arr.length; i++)
        {
            System.out.println(arr[0][i] + " - " + arr[1][i]);
        }
    }
    
    public static void print2DArray(Subjects[] arr, String type)
    {
        if (type.equals("all"))
        {
            for (int i = 0; i < arr.length; i++)
            {
                System.out.println(arr[i].getName());
            }
        }
        else if (type.equals("core"))
        {
            for (int i = 0; i < arr.length; i++)
            {
                if (arr[i].getType().indexOf("core") >= 0)
                {
                    System.out.println(arr[i].getName());
                }
            }
        }
        else if (type.equals("college"))
        {
            for (int i = 0; i < arr.length; i++)
            {
                if (arr[i].getType().indexOf("college") >= 0)
                {
                    System.out.println(arr[i].getName());
                }
            }
        }
        else if (type.equals("honors"))
        {
            for (int i = 0; i < arr.length; i++)
            {
                if (arr[i].getType().indexOf("honors") >= 0 )
                {
                    System.out.println(arr[i].getName());
                }
                else if (arr[i].getType().indexOf("ap") >= 0)
                {
                    System.out.println(arr[i].getName());
                }
                else if (arr[i].getType().indexOf("ece") >= 0)
                {
                    System.out.println(arr[i].getName());
                }
            }
        }
        else if (type.equals("basic"))
        {
            for (int i = 0; i < arr.length; i++)
            {
                if (arr[i].getType().indexOf("basic") >= 0)
                {
                    System.out.println(arr[i].getName());
                }
            }
        }
        else if (type.equals("cp"))
        {
            for (int i = 0; i < arr.length; i++)
            {
                if (arr[i].getType().indexOf("cp") >= 0)
                {
                    System.out.println(arr[i].getName());
                }
            }
        }
        else if (type.equals("conceptual"))
        {
            for (int i = 0; i < arr.length; i++)
            {
                if (arr[i].getType().indexOf("conceptual") >= 0)
                {
                    System.out.println(arr[i].getName());
                }
            }
        }
        else if (type.equals("ap"))
        {
            for (int i = 0; i < arr.length; i++)
            {
                if (arr[i].getType().indexOf("ap") >= 0)
                {
                    System.out.println(arr[i].getName());
                }
                else if (arr[i].getType().indexOf("ece") >= 0)
                {
                    System.out.println(arr[i].getName());
                }
            }
        }
        else if (type.equals("graphic"))
        {
            for (int i = 0; i < arr.length; i++)
            {
                if (arr[i].getType().indexOf("graphic") >= 0)
                {
                    System.out.println(arr[i].getName());
                }
            }
        }
        else if (type.equals("drawing"))
        {
            for (int i = 0; i < arr.length; i++)
            {
                if (arr[i].getType().indexOf("drawing") >= 0)
                {
                    System.out.println(arr[i].getName());
                }
            }
        }
        else if (type.equals("illustration"))
        {
            for (int i = 0; i < arr.length; i++)
            {
                if (arr[i].getType().indexOf("illustration") >= 0)
                {
                    System.out.println(arr[i].getName());
                }
            }
        }
        else if (type.equals("ceramics"))
        {
            for (int i = 0; i < arr.length; i++)
            {
                if (arr[i].getType().indexOf("ceramics") >= 0)
                {
                    System.out.println(arr[i].getName());
                }
            }
        }
        else if (type.equals("other"))
        {
            for (int i = 0; i < arr.length; i++)
            {
                if (arr[i].getType().indexOf("other") >= 0)
                {
                    System.out.println(arr[i].getName());
                }
            }
        }
        else if (type.equals("photography"))
        {
            for (int i = 0; i < arr.length; i++)
            {
                if (arr[i].getType().indexOf("photography") >= 0)
                {
                    System.out.println(arr[i].getName());
                }
            }
        }
        else if (type.equals("elective"))
        {
            for (int i = 0; i < arr.length; i++)
            {
                if (arr[i].getType().indexOf("elective") >= 0)
                {
                    System.out.println(arr[i].getName());
                }
            }
        }
    }
    
    public static void printTeachers(Classes[] array)
    {
        for (Classes teachers : array)
        {
            System.out.println(teachers.getTeacher());
        }
    }
    
    public static void printClasses(Classes[] array)
    {
        for (Classes classes : array)
        {
            System.out.println(classes.getName());
        }
    }
    public static void line()
    {
        System.out.println("—————————————————————————————");
    }
}