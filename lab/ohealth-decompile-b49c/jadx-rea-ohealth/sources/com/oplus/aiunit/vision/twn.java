package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.TumbleRecord;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBTumbleRecord;
import java.util.List;

/* loaded from: classes8.dex */
public class twn extends e8k<DBTumbleRecord, TumbleRecord> {
    public twn() {
        this.b = new swn();
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<TumbleRecord> list) {
        wm4.c("TumbleRecordStore", "saveSportHealthData list size is " + list.size());
        return this.b.a(list) ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<TumbleRecord> g(List<DBTumbleRecord> list, DataReadOption dataReadOption) {
        return null;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBTumbleRecord> k(DataReadOption dataReadOption) {
        return null;
    }
}
