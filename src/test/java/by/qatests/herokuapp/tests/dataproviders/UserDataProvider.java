package by.qatests.herokuapp.tests.dataproviders;

import by.qatests.herokuapp.service.TestConfigReader;
import org.testng.annotations.DataProvider;

import static by.qatests.herokuapp.utils.Constants.*;

public class UserDataProvider {

    @DataProvider(name = "user_data")
    public static Object[][] getUserData() {
        return new String[][]{
                {TestConfigReader.getValue(DATA, USER_NAME1), TestConfigReader.getValue(DATA, USER1_LINK), "1"},
                {TestConfigReader.getValue(DATA, USER_NAME2), TestConfigReader.getValue(DATA, USER2_LINK), "2"},
                {TestConfigReader.getValue(DATA, USER_NAME3), TestConfigReader.getValue(DATA, USER3_LINK), "3"}
        };
    }
}
