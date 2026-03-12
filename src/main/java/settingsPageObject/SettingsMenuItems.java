package settingsPageObject;

public enum SettingsMenuItems {
    NETWORK("Network & internet", "//android.widget.TextView[@text='Network & internet']"),
    CONNECTED_DEVICES("Connected devices", "//android.widget.TextView[@text='Connected devices']"),
    APPS("Apps", "//android.widget.TextView[@text='Apps']"),
    BATTERY("Battery", "//android.widget.TextView[@text='Battery']"),
    DISPLAY("Display", "//android.widget.TextView[@text='Display']"),
    SOUND("Sound", "//android.widget.TextView[@text='Sound']"),
    STORAGE("Storage", "//android.widget.TextView[@text='Storage']"),
    SYSTEM("System", "//android.widget.TextView[@text='System']"),
    ABOUT_EMULATED_DEVICE("About emulated device", "//android.widget.TextView[@text='About emulated device']");

    private final String menuName;
    private final String xpath;

    SettingsMenuItems(String menuName, String xpath) {
        this.menuName = menuName;
        this.xpath = xpath;
    }

    public String getMenuName() {
        return menuName;
    }

    public String getXpath() {
        return xpath;
    }
}