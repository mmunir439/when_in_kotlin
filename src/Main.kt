//when is a condition statement and it is alter native of mutiple if else if statments
//student age checker function
fun studentage(){
    println("please enter your age");
    var age=readLine()!!.toInt();
    when(age){
        0->println("your age is ${age}")
        in 1..9->println("your age ${age} is between 1..9")
        in 10..18->println("your age ${age} is between 10..18")
        in 19..25->println("your age ${age} is between 19..25")
        else->println("your age ${age} is above 25")
    }
}
//student grade
fun studentGrade(){
    println("enter your obtained marks");
    var mad_obtained_marks=readLine()!!.toInt();
    println("enter your total marks");
    var mad_total_marks=readLine()!!.toInt();
    when(mad_obtained_marks){
        in 80..100->println("A Grade")
        in 75..79->println("B+ Grade")
        in 70..75->println("B Grade")
        in 65..69->println("C+ Grade")
        in 60..65->println("C Grade")
        in 55..59->println("D+ Grade")
        in 50..55->println("D Grade")
        else->println("F Grade because your marks are below 50")
    }
}
fun main(){
    println("enter 1 for the age checker")
    println("enter 2 for the studentGrade")
    var choices=readLine()!!.toInt();
    when(choices){
        1->studentage();
        2-> studentGrade();
        else->println("your entered value is wrong")
    }


}