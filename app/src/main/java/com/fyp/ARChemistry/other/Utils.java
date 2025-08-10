package com.fyp.ARChemistry.other;

import android.content.Context;
import android.text.TextUtils;
import android.util.Patterns;

import com.fyp.ARChemistry.R;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Random;

public class Utils {

    public static boolean isValidEmail(CharSequence target) {
        return (!TextUtils.isEmpty(target) && Patterns.EMAIL_ADDRESS.matcher(target).matches());
    }
    public static String formatDate(long time){
        SimpleDateFormat formatter = null;
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.N) {
            formatter = new SimpleDateFormat(Constants.DATE_FORMAT, Locale.getDefault());
        }

        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(time);
        return formatter.format(calendar.getTime());
    }

    public static Map<String,Map<String,Boolean>> getClass7Questions(){
        HashMap<String,Map<String,Boolean>> questions = new HashMap<>();

        HashMap<String,Boolean> answer1 = new HashMap<>();
        answer1.put("Crystal",false);
        answer1.put("Solid",false);
        answer1.put("Liquid",false);
        answer1.put("Gaseous",true);
        questions.put("The______ substances do not have their own definite shape and volume",answer1);

        HashMap<String,Boolean> answer2 = new HashMap<>();
        answer2.put("Sulphur",false);
        answer2.put("Oxygen",false);
        answer2.put("Hydrogen",true);
        answer2.put("Chlorine",false);
        questions.put("Metals react with dilute acids to liberate ____ gas",answer2);

        HashMap<String,Boolean> answer3 = new HashMap<>();
        answer3.put("Unsaturated solution",false);
        answer3.put("Saturated solution",true);
        answer3.put("True solution",false);
        answer3.put("Colloid solution",false);
        questions.put("A solution which cannot dissolve more of solute at a given temperature is called___",answer3);

        HashMap<String,Boolean> answer4 = new HashMap<>();
        answer4.put("Equation",false);
        answer4.put("Chemical Reaction",true);
        answer4.put("Reactant",false);
        answer4.put("Product",false);
        questions.put("A process in which one or more substances, the reactants, are converted to one or more different substances, the products are known as ____",answer4);

        HashMap<String,Boolean> answer5 = new HashMap<>();
        answer5.put("HO2",false);
        answer5.put("HO",false);
        answer5.put("OH2",false);
        answer5.put("2H2O",true);
        questions.put("Complete the equation: H2 + O2   ___",answer5);

        HashMap<String,Boolean> answer6 = new HashMap<>();
        answer6.put("CaO2",true);
        answer6.put("CaO",false);
        answer6.put("2CaO",false);
        answer6.put("Ca2O",false);
        questions.put("Find the product: 2Ca + O2",answer6);

        HashMap<String,Boolean> answer7 = new HashMap<>();
        answer7.put("Reactant",true);
        answer7.put("Product",false);
        answer7.put("Chemical Reaction",false);
        answer7.put("Valency",false);
        questions.put("The substance which undergoes chemical change are called_____",answer7);

        HashMap<String,Boolean> answer8 = new HashMap<>();
        answer8.put("Calcium",false);
        answer8.put("Potassium",true);
        answer8.put("Silver",false);
        answer8.put("Copper",false);
        questions.put("Which from the following is the most reactive metal?",answer8);

        HashMap<String,Boolean> answer9 = new HashMap<>();
        answer9.put("ZnSO4 +H2",true);
        answer9.put("Zn +H2",false);
        answer9.put("5ZnSO4 +H2",false);
        answer9.put("2ZnSO4 +H2",false);
        questions.put("What do you get when zinc reacts with dil.H2SO4?",answer9);

        HashMap<String,Boolean> answer10 = new HashMap<>();
        answer10.put("Gallium",false);
        answer10.put("Rubidium",false);
        answer10.put("Francium",false);
        answer10.put("Mercury",true);
        questions.put("Which liquid metal is used for  making thermometers?",answer10);

        return questions;
    }

    public static Map<String,Map<String,Boolean>> getClass9Questions(){
        HashMap<String,Map<String,Boolean>> questions = new HashMap<>();

        HashMap<String,Boolean> answer1 = new HashMap<>();
        answer1.put("Si",false);
        answer1.put("S",false);
        answer1.put("Au",false);
        answer1.put("Ag",true);
        questions.put("The atomic symbol of silver is ———",answer1);

        HashMap<String,Boolean> answer2 = new HashMap<>();
        answer2.put("Sulfur - Su ",false);
        answer2.put("Potassium - P",false);
        answer2.put("Phosphorus - P",true);
        answer2.put("Sodium - S",false);
        questions.put("Which of the following is not the correct pair of atom and its atomic symbol?",answer2);

        HashMap<String,Boolean> answer3 = new HashMap<>();
        answer3.put("Stream delay",false);
        answer3.put("Playback Delay",false);
        answer3.put("Jitter",true);
        answer3.put("Event Delay",false);
        questions.put("The delay that occur during the playback of a stream is called",answer3);

        HashMap<String,Boolean> answer4 = new HashMap<>();
        answer4.put("I",false);
        answer4.put("Fe",true);
        answer4.put("Ir",false);
        answer4.put("Au",false);
        questions.put("The atomic symbol of Iron is ————",answer4);

        HashMap<String,Boolean> answer5 = new HashMap<>();
        answer5.put("sum of the number of electrons and protons",false);
        answer5.put("sum of the number of protons and neutrons",true);
        answer5.put("the number of neutrons",false);
        answer5.put("the number of protons",false);
        questions.put("The mass number of the element is ———",answer5);

        HashMap<String,Boolean> answer6 = new HashMap<>();
        answer6.put("Number of neutrons",false);
        answer6.put("Number of protons",false);
        answer6.put("Number of electrons",true);
        answer6.put("Number of neutrons + protons",false);
        questions.put("The atomic number of an element is equal to ——",answer6);

        HashMap<String,Boolean> answer7 = new HashMap<>();
        answer7.put("Goldstein",false);
        answer7.put("J.J Thomson",true);
        answer7.put("Chadwick",false);
        answer7.put("Eugen Goldstein",false);
        questions.put("Who discovered the electron?",answer7);

        HashMap<String,Boolean> answer8 = new HashMap<>();
        answer8.put("Air",false);
        answer8.put("Tincture of iodine",true);
        answer8.put("Sugar Solution",false);
        answer8.put("Milk",false);
        questions.put("Which of the following is not a homogeneous mixture?",answer8);

        HashMap<String,Boolean> answer9 = new HashMap<>();
        answer9.put("Solid-solid colloids",false);
        answer9.put("Sol is a solid-liquid colloid and gel is liquid-solid colloid",true);
        answer9.put("Sol is solid- solid colloid and gel is solid-liquid colloid",false);
        answer9.put("Sol is a liquid-solid colloid and gel is a solid-liquid colloid",false);
        questions.put("Sol and gel are examples of ————",answer9);

        HashMap<String,Boolean> answer10 = new HashMap<>();
        answer10.put("Copper dissolved in gold",false);
        answer10.put("Camphor in nitrogen gas",false);
        answer10.put("Solution of hydrogen in palladium",true);
        answer10.put("All of the above",false);
        questions.put("Solid solution in which the solute is gas ——",answer10);

        return questions;
    }

    public static Map<String,Map<String,Boolean>> getClass8Questions(){
        HashMap<String,Map<String,Boolean>> questions = new HashMap<>();

        HashMap<String,Boolean> answer1 = new HashMap<>();
        answer1.put("Good conductor",false);
        answer1.put("Poor Conductor",true);
        answer1.put("Both (a) and (b)",false);
        answer1.put("None of the above",false);
        questions.put("What is Pure or distilled water?",answer1);

        HashMap<String,Boolean> answer2 = new HashMap<>();
        answer2.put("Chlorine",true);
        answer2.put("Aluminum",false);
        answer2.put("Sodium",false);
        answer2.put("Fluorine",false);
        questions.put("Which non-metal is used to disinfect water",answer2);

        HashMap<String,Boolean> answer3 = new HashMap<>();
        answer3.put("Carbon Dioxide",false);
        answer3.put("Sulfur",false);
        answer3.put("Hydrogen",false);
        answer3.put("Oxygen",true);
        questions.put("Which non-metal is essential for our life and all living beings inhale it during breathing",answer3);

        HashMap<String,Boolean> answer4 = new HashMap<>();
        answer4.put("Bromine",false);
        answer4.put("Iodine",true);
        answer4.put("Boron",false);
        answer4.put("Chlorine",false);
        questions.put("A purple coloured non-metal forms a brown solution in alcohol which is applied on wounds as an antiseptic.Choose the correct non-metal",answer4);

        HashMap<String,Boolean> answer5 = new HashMap<>();
        answer5.put("Chromium",true);
        answer5.put("Sodium",false);
        answer5.put("Zinc",false);
        answer5.put("All of the above",false);
        questions.put("You can electroplate Iron objects with__ to protect them",answer5);

        HashMap<String,Boolean> answer6 = new HashMap<>();
        answer6.put("Zinc",false);
        answer6.put("Aluminum",false);
        answer6.put("Copper",false);
        answer6.put("Gold",true);
        questions.put("Name a metal from the following that is not corroded by air, water or acid",answer6);

        HashMap<String,Boolean> answer7 = new HashMap<>();
        answer7.put("Bromine",false);
        answer7.put("Calcium",false);
        answer7.put("Mercury",true);
        answer7.put("Sodium",false);
        questions.put("Which metal is liquid at room temperature?",answer7);

        HashMap<String,Boolean> answer8 = new HashMap<>();
        answer8.put("Calcium",false);
        answer8.put("Potassium",true);
        answer8.put("Silver",false);
        answer8.put("Copper",false);
        questions.put("Which from the following is the most reactive metal?",answer8);

        HashMap<String,Boolean> answer9 = new HashMap<>();
        answer9.put("Zinc",true);
        answer9.put("Iron",false);
        answer9.put("Copper",false);
        answer9.put("All of these",false);
        questions.put("Which of the following metals can displace the other two metals from their salt solutions?",answer9);

        HashMap<String,Boolean> answer10 = new HashMap<>();
        answer10.put("Gallium",false);
        answer10.put("Rubidium",false);
        answer10.put("Francium",false);
        answer10.put("Mercury",true);
        questions.put("Which liquid metal is used for  making thermometers?",answer10);

        return questions;
    }

    public static Map<String,Map<String,Boolean>> getClass10Questions(){
        HashMap<String,Map<String,Boolean>> questions = new HashMap<>();

        HashMap<String,Boolean> answer1 = new HashMap<>();
        answer1.put("Good conductor",false);
        answer1.put("Poor Conductor",true);
        answer1.put("Both (a) and (b)",false);
        answer1.put("None of the above",false);
        questions.put("What is Pure or distilled water?",answer1);

        HashMap<String,Boolean> answer2 = new HashMap<>();
        answer2.put("Chlorine",true);
        answer2.put("Aluminum",false);
        answer2.put("Sodium",false);
        answer2.put("Fluorine",false);
        questions.put("Which non-metal is used to disinfect water",answer2);

        HashMap<String,Boolean> answer3 = new HashMap<>();
        answer3.put("Carbon Dioxide",false);
        answer3.put("Sulfur",false);
        answer3.put("Hydrogen",false);
        answer3.put("Oxygen",true);
        questions.put("Which non-metal is essential for our life and all living beings inhale it during breathing",answer3);

        HashMap<String,Boolean> answer4 = new HashMap<>();
        answer4.put("Bromine",false);
        answer4.put("Iodine",true);
        answer4.put("Boron",false);
        answer4.put("Chlorine",false);
        questions.put("A purple coloured non-metal forms a brown solution in alcohol which is applied on wounds as an antiseptic.Choose the correct non-metal",answer4);

        HashMap<String,Boolean> answer5 = new HashMap<>();
        answer5.put("Chromium",true);
        answer5.put("Sodium",false);
        answer5.put("Zinc",false);
        answer5.put("All of the above",false);
        questions.put("You can electroplate Iron objects with__ to protect them",answer5);

        HashMap<String,Boolean> answer6 = new HashMap<>();
        answer6.put("Zinc",false);
        answer6.put("Aluminum",false);
        answer6.put("Copper",false);
        answer6.put("Gold",true);
        questions.put("Name a metal from the following that is not corroded by air, water or acid",answer6);

        HashMap<String,Boolean> answer7 = new HashMap<>();
        answer7.put("Bromine",false);
        answer7.put("Calcium",false);
        answer7.put("Mercury",true);
        answer7.put("Sodium",false);
        questions.put("Which metal is liquid at room temperature?",answer7);

        HashMap<String,Boolean> answer8 = new HashMap<>();
        answer8.put("Calcium",false);
        answer8.put("Potassium",true);
        answer8.put("Silver",false);
        answer8.put("Copper",false);
        questions.put("Which from the following is the most reactive metal?",answer8);

        HashMap<String,Boolean> answer9 = new HashMap<>();
        answer9.put("Zinc",true);
        answer9.put("Iron",false);
        answer9.put("Copper",false);
        answer9.put("All of these",false);
        questions.put("Which of the following metals can displace the other two metals from their salt solutions?",answer9);

        HashMap<String,Boolean> answer10 = new HashMap<>();
        answer10.put("Gallium",false);
        answer10.put("Rubidium",false);
        answer10.put("Francium",false);
        answer10.put("Mercury",true);
        questions.put("Which liquid metal is used for  making thermometers?",answer10);

        return questions;
    }

    public static Map<String,Map<String,Boolean>> getRandomQuizQuestions(Context context, String subject, int SIZE){
        Map<String,Map<String,Boolean>> questionsMap = new HashMap<>();
        Map<String, Map<String, Boolean>> originalQuestion = null;
        if (subject.equals(context.getString(R.string.class8))){
            originalQuestion = getClass8Questions();
        }else if(subject.equals(context.getString(R.string.class7))){
            originalQuestion = getClass7Questions();
        }else if (subject.equals(context.getString(R.string.class9))){
            originalQuestion = getClass9Questions();
        }else{
            originalQuestion = getClass10Questions();
        }

        int originalSize =  originalQuestion.size();
        ArrayList<String> keyList = new ArrayList<String>(originalQuestion.keySet());

        while (questionsMap.size()<=SIZE){
            Random random = new Random();
            int randomNumber = random.nextInt(originalSize);
            String question = keyList.get(randomNumber);
            if (!questionsMap.containsKey(question)){
                questionsMap.put(question,originalQuestion.get(question));
            }
        }
        return questionsMap;
    }

}
