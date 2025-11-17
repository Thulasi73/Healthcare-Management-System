package com.healthcare.Utils;

public class PriorityConstants {
    public static final String LOW = "LOW";
    public static final String NORMAL = "NORMAL";
    public static final String HIGH = "HIGH";
    public static final String EMERGENCY = "EMERGENCY";

    public static final String[] PRIORITIES = {LOW, NORMAL, HIGH, EMERGENCY};

    public static int getPriorityValue(String priority) {
        switch (priority.toUpperCase()) {
            case EMERGENCY: return 4;
            case HIGH: return 3;
            case NORMAL: return 2;
            case LOW: return 1;
            default: return 0;
        }
    }

    public static boolean isValidPriority(String priority) {
        for (String validPriority : PRIORITIES) {
            if (validPriority.equalsIgnoreCase(priority)) {
                return true;
            }
        }
        return false;
    }
}