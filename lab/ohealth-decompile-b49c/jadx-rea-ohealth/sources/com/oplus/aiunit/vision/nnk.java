package com.oplus.aiunit.vision;

import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.model.SportRecord;
import com.heytap.databaseengine.option.DataDeleteOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBOneTimeSport;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class nnk extends e8k<DBOneTimeSport, SportRecord> {
    public final dhd d = this.c.S0();
    public final zid e = new zid();

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int b(DataDeleteOption dataDeleteOption) {
        return this.e.b(dataDeleteOption);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<SportRecord> g(List<DBOneTimeSport> list, DataReadOption dataReadOption) {
        ArrayList arrayList = new ArrayList();
        if (!l80.b(list)) {
            for (DBOneTimeSport dBOneTimeSport : list) {
                wm4.a("SportRecordStore", "sportRecord dbOneTimeSport: " + dBOneTimeSport);
                SportRecord sportRecord = new SportRecord();
                sportRecord.setSsoid(dBOneTimeSport.getSsoid());
                sportRecord.setClientDataId(dBOneTimeSport.getClientDataId());
                sportRecord.setDeviceUniqueId(dBOneTimeSport.getDeviceUniqueId());
                sportRecord.setStartTime(dBOneTimeSport.getStartTimestamp());
                sportRecord.setEndTime(dBOneTimeSport.getEndTimestamp());
                sportRecord.setSyncStatus(dBOneTimeSport.getSyncStatus());
                sportRecord.setTimezone(dBOneTimeSport.getTimezone());
                sportRecord.setTrackType(dBOneTimeSport.getSportMode());
                sportRecord.setDeviceType(dBOneTimeSport.getDeviceType());
                sportRecord.setMetaData(dBOneTimeSport.getMetaData());
                sportRecord.setDisplay(dBOneTimeSport.getDisplay());
                arrayList.add(sportRecord);
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBOneTimeSport> k(DataReadOption dataReadOption) {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        int readSportMode = dataReadOption.getReadSportMode();
        String ssoid = dataReadOption.getSsoid();
        wm4.c("SportRecordStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("SportRecordStore", sb.toString());
        return this.d.w(n(ssoid, startTime, endTime, readSportMode));
    }

    public final SupportSQLiteQuery n(String str, long j, long j2, int i) {
        String strE = e4l.e(i);
        return SupportSQLiteQueryBuilder.builder(DBOneTimeSport.TABLE_NAME).columns(new String[]{"_id", "ssoid", "start_time", "end_time", "sport_mode", "sync_status", "timezone", "display", "device_unique_id", "client_data_id", "meta_data", "device_category"}).orderBy("start_time desc").selection("display != 2 and ssoid = ? and start_time between ? and ? and sport_mode" + strE, new Object[]{str, Long.valueOf(j), Long.valueOf(j2)}).create();
    }
}
