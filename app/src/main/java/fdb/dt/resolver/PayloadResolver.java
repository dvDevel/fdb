package fdb.dt.resolver;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import fdb.dt.angle.*;

public class PayloadResolver {

    //#region for properties
    private IDataPack value = null;
    private Pattern pattern = Pattern.compile("\"DevEuid\"\s*:\s*\"([^\"]*)\"");
    //#endregion

    public PayloadResolver(IDataPack dataPack) {
        this.value = dataPack;
    }

    public IDataPack get(String payload) throws Exception {

        Matcher matcher = pattern.matcher(payload);
        String key = matcher.group(1);

        value.setKey(key);
        value.setValue(payload);

        return value;
    }

}
