package by.qatests.herokuapp.page;

import by.qatests.herokuapp.page.element.BaseElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class BaseForm {
    protected final Logger logger = LoggerFactory.getLogger(getClass());
    protected String name;
    protected BaseElement element;

    public BaseForm() {
    }

    public BaseForm(BaseElement element, String name) {
        this.element = element;
        this.name = name;
    }

    public boolean isDisplayed() {
        return element.isDisplayed();
    }
}
