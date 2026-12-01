package com.pim.jrgs2526;

public class MyDate {

    public static final String ERR_INVALID_YEAR = "Year value not valid";
    public static final String ERR_INVALID_MONTH = "Month value not valid";
    public static final String ERR_INVALID_DAY = "Day value not valid";
    public static final String ERR_INVALID_DATE = "Invalid date";

    public enum Months {
        JANUARY(1),
        FEBRUARY(2),
        MARCH(3),
        APRIL(4),
        MAY(5),
        JUNE(6),
        JULY(7),
        AUGUST(8),
        SEPTEMBER(9),
        OCTOBER(10),
        NOVEMBER(11),
        DECEMBER(12);

        public final int monthNumber;

        private Months(int monthNumber) {
            this.monthNumber = monthNumber;
        }

        public static Months toMonth( int monthNumber ) {
            for (Months m : values())
                if (m.monthNumber == monthNumber)
                    return m;
            return null;
        }
    }

    // Atributos ( necesarios para poder almacenar y comprobar las fechas)
    private int day;
    private Months month;
    private int year;

    // Constructor vacío con una fecha válida por defecto
    // y que cuando se llame vacio cree una por defecto
    public MyDate() {
        this(19, Months.DECEMBER, 2007);
    }

    // Constructor con parámetros
    public MyDate(int day, Months month, int year) {

        // Comprobamos que la fecha sea válida
        if (!isValidDate(day, month, year))
            throw new IllegalArgumentException(ERR_INVALID_DATE);
        else {
            this.day = day;
            this.month = month;
            this.year = year;
        }
    }

    // getters
    public int getDay() {return day;}
    public Months getMonth() {return month;}
    public int getYear() {return year;}

    // Setters
    public void setDay(int day) {
        // Comprobamos que el día sea válido para ese mes y año
        if (!isValidDate(day, this.month, this.year))
            throw new IllegalArgumentException(ERR_INVALID_DAY);
        else {this.day = day;}
    }
    public void setMonth(Months month) {

        // Comprobamos que el día exista en el nuevo mes
        if (!isValidDate(this.day, month, this.year))
            throw new IllegalArgumentException(ERR_INVALID_MONTH);
        else {this.month = month;}
    }
    public void setYear(int year) {

        // Comprobamos que la fecha siga siendo válida al cambiar el año
        if (!isValidDate(this.day, this.month, year))
            throw new IllegalArgumentException(ERR_INVALID_YEAR);
        else {this.year = year;}
    }

    // comprobar si una fecha es valida
    private boolean isValidDate(int day, Months month, int year) {

        // comprobacion de que mes no sea nulo y el día sea positivo
        if (month == null || day < 1)
            return false;
        // comprobacion de que el día no supere los días del mes
        return day <= daysInMonth(month, year);
    }

    // obtener los dias que tiene un mes
    private int daysInMonth(Months month, int year) {
        switch (month) {
            case FEBRUARY:
                return isLeapYear(year) ? 29 : 28;
            // Meses que tienen 30 días
            case APRIL:
            case JUNE:
            case SEPTEMBER:
            case NOVEMBER:
                return 30;
            // meses que tienen 31 días
            default:
                return 31;
        }
    }

    // comprobar si el año es bisiesto
    private boolean isLeapYear(int year) {
        return year % 400 == 0 ||
                (year % 4 == 0 && year % 100 != 0);
    }
}
