package com.techacademy;

import java.util.Calendar;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class KadaiFirstController {
    @GetMapping("/dayofweek/{val1}")
    public String dispDayOfWeek(@PathVariable String val1) {
        String year = val1.substring(0, 4);
        String month = val1.substring(4, 6);
        String date = val1.substring(6, 8);

        int y = Integer.parseInt(year);
        int m = Integer.parseInt(month);
        int d = Integer.parseInt(date);

        Calendar cal = Calendar.getInstance();
        cal.set(y, m - 1, d);

        String result = null;

        switch (cal.get(Calendar.DAY_OF_WEEK)) {
        case (Calendar.MONDAY):
            result = "Monday";
            break;
        case (Calendar.TUESDAY):
            result = "Tuesday";
            break;
        case (Calendar.WEDNESDAY):
            result = "Wednesday";
            break;
        case (Calendar.THURSDAY):
            result = "Thursday";
            break;
        case (Calendar.FRIDAY):
            result = "Friday";
            break;
        case (Calendar.SATURDAY):
            result = "Saturday";
            break;
        case (Calendar.SUNDAY):
            result = "Sunday";
            break;
        default:
            throw new IllegalStateException();
        }

        return "実行結果:" + result;
    }

    @GetMapping("/plus/{val2}/{val3}")
    public String calcPlus(@PathVariable("val2") int val2, @PathVariable("val3") int val3) {
        int res1 = 0;
        res1 = val2 + val3;
        return "実行結果：" + res1;
    }

    @GetMapping("/minus/{val2}/{val3}")
    public String calcMinus(@PathVariable("val2") int val2, @PathVariable("val3") int val3) {
        int res2 = 0;
        res2 = val2 - val3;
        return "実行結果：" + res2;
    }

    @GetMapping("/times/{val2}/{val3}")
    public String calcTimes(@PathVariable("val2") int val2, @PathVariable("val3") int val3) {
        int res3 = 0;
        res3 = val2 * val3;
        return "実行結果：" + res3;
    }

    @GetMapping("/divide/{val2}/{val3}")
    public String calcDivide(@PathVariable("val2") int val2, @PathVariable("val3") int val3) {
        double res4 = 0;
        res4 = (double)val2 / val3;
        return "実行結果：" + res4;
    }

}
