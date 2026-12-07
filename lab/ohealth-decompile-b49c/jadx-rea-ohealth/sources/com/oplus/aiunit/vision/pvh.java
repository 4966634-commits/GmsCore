package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.DBSedentary;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/pvh;", "Lcom/oplus/aiunit/vision/j8;", "Lcom/heytap/databaseengineservice/db/table/DBSedentary;", "<init>", "()V", "", "dbList", "", "c", "(Ljava/util/List;)Z", "Lcom/oplus/aiunit/vision/evh;", "e", "Lcom/oplus/aiunit/vision/evh;", "dao", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class pvh extends j8<DBSedentary> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final evh dao;

    public pvh() {
        super(DBSedentary.class);
        evh evhVarU0 = this.c.u0();
        Intrinsics.checkNotNullExpressionValue(evhVarU0, "sedentaryDao(...)");
        this.dao = evhVarU0;
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(@NotNull List<DBSedentary> dbList) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        this.dao.a(dbList);
        return true;
    }
}
