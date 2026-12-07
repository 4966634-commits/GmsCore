package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/lw4;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class lw4 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/lw4$a;", "", "<init>", "()V", "", DataCollection.FIELD, DataCollection.BUSINESS, "", DataCollection.CONTENT, "", "startTimestamp", "endTimestamp", "ssoid", "", "b", "(IILjava/lang/String;JJLjava/lang/String;)V", "TAG", "Ljava/lang/String;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.lw4$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void c(Companion companion, int i, int i2, String str, long j, long j2, String str2, int i3, Object obj) {
            String str3;
            long jCurrentTimeMillis = (i3 & 8) != 0 ? System.currentTimeMillis() : j;
            long jR = (i3 & 16) != 0 ? h55.r(System.currentTimeMillis()) : j2;
            if ((i3 & 32) != 0) {
                String strB = qm.a.b();
                if (strB == null) {
                    strB = "";
                }
                str3 = strB;
            } else {
                str3 = str2;
            }
            companion.b(i, i2, str, jCurrentTimeMillis, jR, str3);
        }

        @JvmStatic
        @JvmOverloads
        public final void a(int i, int i2, @NotNull String content) {
            Intrinsics.checkNotNullParameter(content, "content");
            c(this, i, i2, content, 0L, 0L, null, 56, null);
        }

        @JvmStatic
        @JvmOverloads
        public final void b(int field, int business, @NotNull String content, long startTimestamp, long endTimestamp, @NotNull String ssoid) {
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            q42 q42Var = q42.a;
            ew4 ew4VarC = AppDatabase.M(q42Var.b().c()).C();
            Intrinsics.checkNotNullExpressionValue(ew4VarC, "dataCollectionDao(...)");
            ArrayList arrayList = new ArrayList();
            arrayList.add(new DataCollection(ssoid, q42Var.c().c0(), h55.i(endTimestamp), field, business, startTimestamp, RangesKt.coerceAtLeast(endTimestamp, startTimestamp), ew4VarC.c(h55.i(endTimestamp), field, business, ssoid, q42Var.c().c0()) + 1, content));
            wm4.c("DataCollectionSave", "insert result:" + ew4VarC.a(arrayList));
        }

        public Companion() {
        }
    }

    @JvmStatic
    @JvmOverloads
    public static final void a(int i, int i2, @NotNull String str) {
        INSTANCE.a(i, i2, str);
    }
}
