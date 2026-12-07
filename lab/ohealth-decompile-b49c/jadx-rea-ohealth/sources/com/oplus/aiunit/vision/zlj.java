package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.snore.DBSnoreFeature;
import java.util.List;

/* loaded from: classes8.dex */
public class zlj extends j8<DBSnoreFeature> {
    public final plj e;

    public zlj() {
        super(DBSnoreFeature.class);
        this.e = this.c.J0();
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(List<DBSnoreFeature> list) {
        this.e.a(list);
        return true;
    }
}
