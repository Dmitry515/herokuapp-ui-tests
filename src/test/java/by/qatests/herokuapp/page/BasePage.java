package by.qatests.herokuapp.page;

import by.qatests.herokuapp.driver.DriverSingleton;
import by.qatests.herokuapp.page.element.BaseElement;
import by.qatests.herokuapp.service.TestConfigReader;

import static by.qatests.herokuapp.utils.Constants.BASE_URL;
import static by.qatests.herokuapp.utils.Constants.ENV;

public abstract class BasePage extends BaseForm {

    protected final String baseurl = TestConfigReader.getValue(ENV, BASE_URL);

    public BasePage(BaseElement element, String name) {
        super(element, name);
    }

    public abstract void openPage();

    public String getUrl() {
        String url = DriverSingleton.getDriver().getCurrentUrl();
        logger.info("url of page: [{}]", url);
        return url;
    }
}
