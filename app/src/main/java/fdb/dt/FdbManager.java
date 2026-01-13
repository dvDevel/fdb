package fdb.dt;

import java.time.format.DateTimeFormatter;

import fdb.dt.DataPack;
import fdb.dt.IDataPack;
import fdb.dt.resolver.PayloadResolver;

public class FdbManager {

    //#region for properties
    DateTimeFormatter df = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
    private static IDataPack dp = new DataPack();
    private static PayloadResolver plr = new PayloadResolver(dp);
    //#endregion


    //#region for agent
    private static FdbAgent<DataPack> payloadAgent = new FdbAgent<>();
    private static FdbAgent<String> memoAgent = new FdbAgent<>();
    //#endregion


    //#region for constructor
    //#endregion


    //#region for methods
    public static void writeMemo(String m) throws Exception {
        plr.get(m);
        memoAgent.write(dp.getKey(), m);

    }

    
    public static void writePayload(String payload) throws Exception {
        plr.get(payload);
        payloadAgent.write(dp.getKey(), (DataPack) dp);
    }
    //#endregion
    
}
