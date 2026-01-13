package fdb.dt.angle;

import java.time.LocalDateTime;

public interface IDataPack {

    String getKey();
    void setKey(String data);
    String getValue();
    void setValue(String data);
    LocalDateTime getDttm();

}
