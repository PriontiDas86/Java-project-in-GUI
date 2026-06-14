import java.util.*;

class QuestionBank {

    static ArrayList<Question> getJava() {
        ArrayList<Question> l = new ArrayList<>();
        l.add(new Question("Java is a __ language.",
            "Compiled", "Interpreted", "Both", "Neither", 3));
        l.add(new Question("Which keyword creates an object?",
            "class", "new", "this", "void", 2));
        l.add(new Question("OOP stands for?",
            "Object Oriented Programming", "Open Object Process",
            "Optimal Object Program", "None", 1));

        return l;
    }

    static ArrayList<Question> getMathematics() {
        ArrayList<Question> l = new ArrayList<>();

        l.add(new Question("Square root of 144?",
            "11", "12", "13", "14", 2));
        l.add(new Question("What is 15% of 200?",
            "25", "30", "35", "20", 2));
        l.add(new Question("Solve: 3x = 27, x = ?",
            "6", "7", "9", "8", 3));
        l.add(new Question("Area of circle = ?",
            "2πr", "πr²", "πd", "2πr²", 2));
        return l;
    }

    static ArrayList<Question> getWeb() {
        ArrayList<Question> l = new ArrayList<>();
        l.add(new Question("HTML stands for?",
            "Hyper Text Markup Language", "High Text Machine Language",
            "Hyper Tool Multi Language", "None", 1));
        l.add(new Question("Which tag is for paragraph?",
            "<h1>", "<p>", "<div>", "<span>", 2));
        l.add(new Question("CSS stands for?",
            "Creative Style Sheets", "Cascading Style Sheets",
            "Computer Style Syntax", "Color Style Sheets", 2));

        return l;
    }

    static ArrayList<Question> getDatabase() {
        ArrayList<Question> l = new ArrayList<>();
        l.add(new Question("SQL stands for?",
            "Simple Query Language", "Structured Query Language",
            "System Query Logic", "Server Query List", 2));
        l.add(new Question("Which command retrieves data?",
            "INSERT", "UPDATE", "SELECT", "DELETE", 3));
        l.add(new Question("Primary key must be?",
            "Null", "Unique & Not Null", "Duplicate", "Optional", 2));
        l.add(new Question("DBMS stands for?",
            "Data Base Machine System", "Database Management System",
            "Data Backup Multi Server", "None", 2));
        l.add(new Question("Which is a NoSQL database?",
            "MySQL", "Oracle", "MongoDB", "PostgreSQL", 3));
        return l;
    }

    static ArrayList<Question> getPhysics() {
        ArrayList<Question> l = new ArrayList<>();
        l.add(new Question("Speed of light?",
            "3×10⁶ m/s", "3×10⁸ m/s", "3×10¹⁰ m/s", "3×10⁴ m/s", 2));
        l.add(new Question("F = ma is?",
            "Newton's 1st Law", "Newton's 2nd Law",
            "Newton's 3rd Law", "Ohm's Law", 2));
        l.add(new Question("Unit of force?",
            "Watt", "Joule", "Newton", "Pascal", 3));

        return l;
    }

    static ArrayList<Question> getChemistry() {
        ArrayList<Question> l = new ArrayList<>();
        l.add(new Question("Chemical symbol of Water?",
            "HO", "H²O", "H2O", "OH", 3));
        l.add(new Question("Atomic number of Carbon?",
            "6", "8", "12", "14", 1));
        l.add(new Question("pH of pure water?",
            "5", "6", "7", "8", 3));
        return l;
    }

    static ArrayList<Question> getEnglish() {
        ArrayList<Question> l = new ArrayList<>();
        l.add(new Question("Synonym of 'Happy'?",
            "Sad", "Joyful", "Angry", "Tired", 2));
        l.add(new Question("Antonym of 'Hot'?",
            "Warm", "Cool", "Cold", "Mild", 3));
        l.add(new Question("'She ___ to school daily.' (go)",
            "go", "goes", "going", "gone", 2));
        return l;
    }

    static ArrayList<Question> getEconomics() {
        ArrayList<Question> l = new ArrayList<>();
        l.add(new Question("GDP stands for?",
            "Gross Domestic Product", "General Demand Price",
            "Global Development Plan", "None", 1));
        l.add(new Question("Inflation means prices?",
            "Fall", "Rise", "Stay same", "Disappear", 2));
        l.add(new Question("Supply curve slopes?",
            "Downward", "Upward", "Flat", "Vertical", 2));
        return l;
    }

    static ArrayList<Question> getByCategory(String cat) {
        switch (cat) {
            case "Java":        return getJava();
            case "Mathematics": return getMathematics();
            case "Web":         return getWeb();
            case "Database":    return getDatabase();
            case "Physics":     return getPhysics();
            case "Chemistry":   return getChemistry();
            case "English":     return getEnglish();
            case "Economics":   return getEconomics();
            default:            return new ArrayList<>();
        }
    }
}
