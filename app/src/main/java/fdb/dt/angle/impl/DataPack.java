package fdb.dt.angle.impl;
import fdb.dt.angle.*;

public class DataPack implements IDataPack {

    //#region for properties
    String key;
    String LocalDateTime;
    String payLoad;

    //#endregion


    //#region for getter and setter

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getLocalDateTime() {
        return LocalDateTime;
    }

    public void setLocalDateTime(String localDateTime) {
        LocalDateTime = localDateTime;
    }

    public String getPayLoad() {
        return payLoad;
    }

    public void setPayLoad(String payLoad) {
        this.payLoad = payLoad;
    }

    @Override
    public String getValue() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getValue'");
    }

    @Override
    public void setValue(String data) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setValue'");
    }

    @Override
    public java.time.LocalDateTime getDttm() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getDttm'");
    }

    //#endregion



}
