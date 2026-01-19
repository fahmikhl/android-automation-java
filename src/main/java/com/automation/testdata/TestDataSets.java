
package com.automation.testdata;

import org.testng.annotations.DataProvider;

public class TestDataSets {

    @DataProvider(name = "LoginDataProvider")
    public Object[][] getLoginData() {
        return new Object[][] {
                {"bob@example.com", "10203040"},
                {"alice@example.com", "10203040"}
        };
    }


    @DataProvider(name = "PaymentDataProvider")
    public static Object[][] getPaymentData() {
        return new Object[][] {
                {"Satoshi Nakamoto", "4111111111111114", "12/29", "123"},
                {"Vitalik Buter", "5555555555554444", "01/26", "456"},
                {"Emin Gun", "378282246310005", "11/27", "789"}
        };
    }

}
