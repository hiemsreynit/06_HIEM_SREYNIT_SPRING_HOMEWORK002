package com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model;


import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class TimeStampFormatter {
    public static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy").withZone(ZoneId.systemDefault());
}
