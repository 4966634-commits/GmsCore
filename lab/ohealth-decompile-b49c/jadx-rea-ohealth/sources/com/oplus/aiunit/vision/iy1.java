package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.weight.DBWeightBodyFat;
import java.util.function.ToLongFunction;

/* loaded from: classes8.dex */
public final /* synthetic */ class iy1 implements ToLongFunction {
    @Override // java.util.function.ToLongFunction
    public final long applyAsLong(Object obj) {
        return ((DBWeightBodyFat) obj).getModifiedTime();
    }
}
