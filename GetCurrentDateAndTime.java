import java.util.*;

class GetcurrentDateAndTime {
    public static void main(String args[]) {

        int second, minute, hour,day,month;

GregorianCalendar date = new GregorianCalendar();



day = 
date.get (Calendar.DAY_OF_MONTH);

int year;

month = 
date.get (Calendar.MONTH);

year = date.get (Calendar.YEAR);

second =date.get (Calendar.SECOND);

minute = date.get (Calendar.MINUTE);

hour = date.get (Calendar.HOUR);

System.out.println("Currentdate is"+day+"/"+(month +1)+"/"+year);

System.out.println("Current time is "+hour+"  : "+minute +" : "+second);
    }
}
