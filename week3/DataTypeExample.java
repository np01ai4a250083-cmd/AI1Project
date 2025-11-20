package week3;


/**
 * Write a description of class DataTypeExample here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DataTypeExample
{
    public static void main(String[]args)
    {
        System.out.println(Float.MAX_VALUE);
        System.out.println(Float.MIN_VALUE);
        System.out.println(Float.BYTES);
        System.out.println(Float.SIZE);
        
        byte b=13;
        byte c=15;
        byte d=(byte)(b+c);//paila b+c calculation huncha which will be in int and ball changed into byte, use bracket in calculation
        long l=233; // int is directly converted into long; implicit
        
        int a=8;
        float j=9.888f;
        double p=5.69;
        
        float x=(int)(a+j+p);
        System.out.println(x);
        
        int y=30;
        float u=7f;
        float result=((float) y/u);//esari nai garnu pardaina normally use float=y by u
        float resulty=(y/u);
        System.out.println(resulty);
        
       
         
    }
}