package com.nwd.can.service.util;

import android.content.Context;
import android.text.format.DateFormat;
import com.android.tools.r8.GeneratedOutlineSupport;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

/* loaded from: classes2.dex */
public class DateUtil {
    public static DateUtil instance;
    public Context context;

    public DateUtil(Context context) {
        this.context = context;
    }

    public static long getDifferMonth(Date date, Date date2) {
        int abs;
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTime(date);
        calendar2.setTime(date2);
        int i = calendar.get(1);
        int i2 = calendar2.get(1);
        if (i == i2) {
            abs = Math.abs(calendar.get(2) - calendar2.get(2));
        } else {
            abs = (Math.abs((i2 - i) - 1) * 12) + (12 - (calendar.get(2) + 1)) + calendar2.get(2) + 1;
        }
        return abs;
    }

    public static DateUtil getInstance(Context context) {
        if (instance == null) {
            instance = new DateUtil(context);
        }
        return instance;
    }

    public int getAMPM() {
        return new GregorianCalendar().get(9);
    }

    public int getDayOfMonth() {
        return Calendar.getInstance().get(5);
    }

    public String getDayOfMonthStr() {
        Calendar calendar = Calendar.getInstance();
        if (calendar.get(5) < 10) {
            StringBuilder outline43 = GeneratedOutlineSupport.outline43("0");
            outline43.append(calendar.get(5));
            return outline43.toString();
        }
        return calendar.get(5) + "";
    }

    public int getDayOfWeek() {
        return Calendar.getInstance().get(7) - 1;
    }

    public int getHour() {
        int i = Calendar.getInstance().get(11);
        return (is24() || i <= 12) ? i : i - 12;
    }

    public int getHour24() {
        return Calendar.getInstance().get(11);
    }

    public String getHourStr() {
        Calendar calendar = Calendar.getInstance();
        if (calendar.get(11) < 10) {
            StringBuilder outline43 = GeneratedOutlineSupport.outline43("0");
            outline43.append(calendar.get(11));
            return outline43.toString();
        }
        return calendar.get(11) + "";
    }

    public int getMinute() {
        return Calendar.getInstance().get(12);
    }

    public String getMinuteStr() {
        Calendar calendar = Calendar.getInstance();
        if (calendar.get(12) < 10) {
            StringBuilder outline43 = GeneratedOutlineSupport.outline43("0");
            outline43.append(calendar.get(12));
            return outline43.toString();
        }
        return calendar.get(12) + "";
    }

    public int getMonth() {
        return Calendar.getInstance().get(2);
    }

    public String getMonthStr() {
        Calendar calendar = Calendar.getInstance();
        if (calendar.get(2) < 10) {
            StringBuilder outline43 = GeneratedOutlineSupport.outline43("0");
            outline43.append(calendar.get(2));
            return outline43.toString();
        }
        return calendar.get(2) + "";
    }

    public int getSecond() {
        return Calendar.getInstance().get(13);
    }

    public String getSecondStr() {
        Calendar calendar = Calendar.getInstance();
        if (calendar.get(13) < 10) {
            StringBuilder outline43 = GeneratedOutlineSupport.outline43("0");
            outline43.append(calendar.get(13));
            return outline43.toString();
        }
        return calendar.get(13) + "";
    }

    public int getYear() {
        return Calendar.getInstance().get(1);
    }

    public boolean is24() {
        return DateFormat.is24HourFormat(this.context);
    }
}
