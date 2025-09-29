package org.example;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        //Working with List - List of Students in a school
        List<String> students = new ArrayList<>(Arrays.asList("Judith", "Samson", "Theresa", "Judith", "Happiness", "Kate","Agnes"));
        System.out.println("List of Students: " + students);
        //Using iterator interface to remove Samson
        Iterator<String> removeStudentIterator= students.listIterator();
        while(removeStudentIterator.hasNext()){
            String student = removeStudentIterator.next();
            if(student.equalsIgnoreCase("Samson")){
                removeStudentIterator.remove();
            }
        }
        //students.removeIf(student->student.equalsIgnoreCase("Samson"));
        System.out.println("current students after removing Samson " +  students );

        //manipulating the list of students using available collection methods
        Collections.shuffle(students);
            System.out.println("shuffled" + students);
        Collections.sort(students);
        System.out.println("sorted outcome: " + students);
        Collections.replaceAll(students, "Judith", "Chiamaka");
        System.out.println("Replaced Judith with Chiamaka, so the updated record of students are: " + students);
        Collections.reverse(students);
        System.out.println("reverse order of student record: " + students);
        int frequency= Collections.frequency(students, "Chiamaka");
        System.out.println("The frequency of the name, Chiamaka is " + frequency);


        //Working with Set
        Set<Integer> Numbers = new HashSet<>(Arrays.asList(450,450,560,655,666,760,345,678,100,430));
        System.out.println("Original Numbers: " + Numbers);

        Iterator<Integer> numIterator = Numbers.iterator();
        while(numIterator.hasNext()){
            int num = numIterator.next();
            if(num % 10 != 0){
                numIterator.remove();
            }
        }
        //Numbers.removeIf(number -> number % 10 != 0);
        System.out.println("multiples of 10: "+ Numbers);

        Set<Integer>  treeSetNumbers = new TreeSet<>(Arrays.asList(1,2,3,4,5,6,7,8,9,9));
        System.out.println("Original TreeSet Numbers: " + treeSetNumbers);
        //Using collection methods to manipulate these tree set numbers
        System.out.println(Collections.frequency(treeSetNumbers, 9));

        //Working with Map
        Map<Integer, String> studentProfile = new HashMap<>();
        studentProfile.put(1,"Sarah");
        studentProfile.put(2,"Iyke");
        studentProfile.put(3,"Rita");
        studentProfile.put(4,"Sam");
        studentProfile.put(5,"Wisdom");

        System.out.println(studentProfile);
        
         studentProfile.entrySet().removeIf(mapIterator -> mapIterator.getKey() == 2);
        System.out.println("Key 2 removed: " + studentProfile);

        //Working with Arrays
        String[] cars = {"Toyota", "Mercedes", "Ferrari", "Bugatti", "Lamborghini"};

        System.out.println(Arrays.toString(cars));
        Arrays.sort(cars);
        System.out.println(Arrays.toString(cars));

        Arrays.sort(cars, Collections.reverseOrder());
        System.out.println(Arrays.toString(cars));

        System.out.println(Arrays.binarySearch(cars, "Ferrari"));

        String[] copiedArray = Arrays.copyOf(cars, cars.length);
        System.out.println("copied array: " + Arrays.toString(copiedArray));

        Arrays.fill(copiedArray,"cars");
        System.out.println(Arrays.toString(copiedArray));
        }
    }
