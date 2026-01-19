package com.automation.utils;

import com.automation.testdata.TestDataSets;
import java.util.Random;

public class DataProviderUtil {
    private static final Random random = new Random();

    public static String[] getRandomPaymentData() {
        Object[][] paymentData = TestDataSets.getPaymentData();
        int randomIndex = random.nextInt(paymentData.length);
        return new String[]{
                (String) paymentData[randomIndex][0],
                (String) paymentData[randomIndex][1],
                (String) paymentData[randomIndex][2],
                (String) paymentData[randomIndex][3]
        };
    }

    public static String[] getPaymentDataByIndex(int index) {
        Object[][] paymentData = TestDataSets.getPaymentData();
        if (index >= 0 && index < paymentData.length) {
            return new String[]{
                    (String) paymentData[index][0],
                    (String) paymentData[index][1],
                    (String) paymentData[index][2],
                    (String) paymentData[index][3]
            };
        }
        throw new IndexOutOfBoundsException("Invalid data index: " + index);
    }
}