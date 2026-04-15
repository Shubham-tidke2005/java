// public class ppl {
//     public static void main(String[] args) {
//         System.out.println("hellow shubham");
//     }
// }


//array 1D and 2D

// public class ppl {
//     public static void main(String[] args) {
//         int arr[]={1,2,3,45,6};
//         int arr2[]=new int[2];
//         arr2[0]=1;
//         arr2[1]=2;
//         System.out.println(arr[0]);
//         System.out.println(arr2[1]);

//         //2D
//         int ar[][]=new int[2][2];
//         int val=1;
//         for(int i=0;i<2;i++){
//             for(int j=0;j<2;j++){
//                 ar[i][j]=val;
//                 val++;
//             }
//         }

//         System.out.println(ar[1][1]); //4
//     }
// }


//pasing array into fuction

// public class ppl {
//     //static function
//     public static void display(int arr[],int size){
//         for (int i=0;i<size;i++) {
//            System.out.println(arr[i]);
//         }
//     }
//     public static void main(String[] args) {
//             System.out.println("hellow shubham");
//             int a[]={1,2,3,4};
//             display(a,4);
//     }
// }


//Strings -baki ahe

// public class ppl {
//     public static void main(String[] args) {
//         //declaration of string
//          String str ="shubham";
//          //String h=new String("humble");
         
//         int l=str.length();
//         char c=str.charAt(1);
//         String sub=str.substring(1,5);
//         boolean co =str.contains(sub);
//         boolean st=str.startsWith("s");
//         boolean ed=str.endsWith("z");
//         System.out.println("string: "+str+" \nlen: "+l+" \nchat at: "+c+"\nsub str: "+sub+"\nc is: "+co+"\nstartwith: "+st+"\nendswith: "+ed);

//      }
//  }


//object of class


// class op{
//     float len;
//     float bth;
//     op(float l,float b){
//         len=l;
//         bth=b;
//     }
//     public void area_sq(){
//         System.out.println("area of square is: "+len*bth);
//     }

//     double area_tri(){
//         return 0.5*len*bth;
//     }

// }
// public class ppl {
//     public static void main(String[] args) {
//          op obj=new op(5,5);
//         obj.area_sq();
//         double i=obj.area_tri();
//         System.out.println("area of triange is: "+i);
//      }
//  }


//nested class

// class outer{
//     public int data=5;
//     class inner{
//         inner(){
//         System.out.println("data is: "+data);
//         }
//     }
// }
// public class ppl {
//     public static void main(String[] args) {
//         System.out.println("hellow shubham");
//         outer ob=new outer();
//         outer.inner obj=ob.new inner();
//     }
// }


//inheritance

//single inheritance 


// class base{
//     public int num1;
//     public int num2;
// }

// class derived extends  base{
//     derived(int n,int m){
//         num1=n;
//         num2=m;
//     }

//     void add(){
//         System.out.println(num1+num2);
//     }
// }
// public class ppl{
//     public static void main(String[] args){
//         System.out.println("hellow shubham");
//         derived obj=new derived(2,2);
//         obj.add();
//     }
// }


//multilevel inheritance

// class car{
//     car(){
//         System.out.println("constructor of car class");
//     }
// }
// class tata extends car{
//     tata(){
//         System.out.println("constructor of tata class");
//     }
// }
// class nano extends tata{
//     nano(){
//         System.out.println("constructor of nano class");
//     }
// }
// public class ppl {
//     public static void main(String[] args) {
//       nano ob=new nano();
//     }
// }


//hierarchical inheritance

// class car{
//     car(){
//         System.out.println("constructor of car class");
//     }
// }
// class tata extends car{
//         tata(){
//             System.out.println("constructor of tata class");
//         }
// }
// class audi extends car{
//     audi(){
//         System.out.println("constructor of audi class");
//     }
// }
// public class ppl {
//     public static void main(String[] args) {
//       tata ob=new tata();
//       audi obj=new audi();
//     }
// }

//multiple inheritance using implement keyword
// interface  tata{
    
// }
// interface  tvs{
   
// }

// class car implements tata,tvs{
//     car(){
//         System.out.println("constructor of car class");
//     }
// }
// public class ppl {
//     public static void main(String[] args) {
//       car ob=new car();
      
//     }
// }


//polymorphis in java
//overiding of function

// class A {
//     int i;
//     int j;
//     A(int a, int b) {
//         i = a;
//         j = b;
//     }
// }

// class B extends A {
//     int k;
//     B(int a, int b, int c) {
//         super(a, b);  // Calling parent class constructor
//         k = c;
//     }
// }

// public class ppl {
//     public static void main(String[] args) {
//         B ob = new B(1, 2, 3);  // Creating object of class B
//         // Optionally print the values to check if it works correctly
//         System.out.println("i = " + ob.i + ", j = " + ob.j + ", k = " + ob.k);
//     }
// }



