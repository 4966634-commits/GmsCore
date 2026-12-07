package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.DBAccountInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/vision/qm;", "", "<init>", "()V", "", "b", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class qm {

    @NotNull
    public static final qm a = new qm();

    @NotNull
    public final String a() {
        return q42.a.a().c();
    }

    @Nullable
    public final String b() {
        q42 q42Var = q42.a;
        String ssoid = q42Var.a().getSsoid();
        if (ssoid == null || ssoid.length() == 0 || StringsKt.contains$default((CharSequence) ssoid, (CharSequence) "com.", false, 2, (Object) null)) {
            wm4.c("AccountUtil", "getID is null or empty or tourist");
            List<DBAccountInfo> listQuery = AppDatabase.M(q42Var.b().c()).j().query(true);
            Intrinsics.checkNotNullExpressionValue(listQuery, "query(...)");
            DBAccountInfo dBAccountInfo = (DBAccountInfo) CollectionsKt.firstOrNull((List) listQuery);
            if (dBAccountInfo != null) {
                return dBAccountInfo.getSsoid();
            }
        }
        return ssoid;
    }
}
