package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthIndicatorStat;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/tx8;", "Lcom/oplus/aiunit/vision/j8;", "Lcom/heytap/databaseengineservice/db/table/healtharchives/DBHealthIndicatorStat;", "<init>", "()V", "", "dbList", "", "c", "(Ljava/util/List;)Z", "Lcom/oplus/aiunit/vision/lx8;", "e", "Lcom/oplus/aiunit/vision/lx8;", "dao", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class tx8 extends j8<DBHealthIndicatorStat> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final lx8 dao;

    public tx8() {
        super(DBHealthIndicatorStat.class);
        lx8 lx8VarT = this.c.T();
        Intrinsics.checkNotNullExpressionValue(lx8VarT, "healthIndicatorStatDao(...)");
        this.dao = lx8VarT;
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(@NotNull List<DBHealthIndicatorStat> dbList) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        this.dao.f(dbList);
        return true;
    }
}
