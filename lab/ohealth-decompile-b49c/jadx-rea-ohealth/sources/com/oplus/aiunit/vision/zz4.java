package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.AppDatabase;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/zz4;", "", "<init>", "()V", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "Lcom/heytap/databaseengineservice/db/AppDatabase;", "db", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/databaseengine/option/DataReadOption;Lcom/heytap/databaseengineservice/db/AppDatabase;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class zz4 {

    @NotNull
    public static final zz4 a = new zz4();

    public final void a(@NotNull DataReadOption option, @NotNull AppDatabase db) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(option, "option");
        Intrinsics.checkNotNullParameter(db, "db");
        if (Intrinsics.areEqual("one_day_or_one_data", option.getDataReadType())) {
            int i3 = h55.i(System.currentTimeMillis());
            int dataTable = option.getDataTable();
            if (dataTable == 1001) {
                long jA = h55.a(1 == option.getSortOrder() ? db.Q0().k(option.getSsoid(), i3) : db.Q0().i(option.getSsoid(), 20190101));
                option.setStartTime(jA);
                option.setEndTime(h55.l(jA));
                return;
            }
            if (dataTable == 1008) {
                long jA2 = h55.a(1 == option.getSortOrder() ? db.Z().k(option.getSsoid(), i3) : db.Z().i(option.getSsoid(), 20190101));
                option.setStartTime(jA2);
                option.setEndTime(h55.l(jA2));
                return;
            }
            if (dataTable == 1010) {
                long jA3 = h55.a(1 == option.getSortOrder() ? db.F0().k(option.getSsoid(), i3) : db.F0().i(option.getSsoid(), 20190101)) - 14400000;
                option.setStartTime(jA3);
                option.setEndTime(h55.p(jA3));
                return;
            }
            if (dataTable == 1014) {
                long jA4 = h55.a(1 == option.getSortOrder() ? db.o().k(option.getSsoid(), i3) : db.o().i(option.getSsoid(), 20190101));
                option.setStartTime(jA4);
                option.setEndTime(h55.l(jA4));
                option.setReadHealthDataType(-1);
                return;
            }
            if (dataTable == 1017) {
                long jA5 = h55.a(1 == option.getSortOrder() ? db.V0().k(option.getSsoid(), i3) : db.V0().i(option.getSsoid(), 20190101));
                option.setStartTime(jA5);
                option.setEndTime(h55.l(jA5));
                return;
            }
            if (dataTable == 1036) {
                long jA6 = h55.a(1 == option.getSortOrder() ? db.q().k(option.getSsoid(), i3) : db.q().i(option.getSsoid(), 20190101));
                option.setStartTime(jA6);
                option.setEndTime(h55.l(jA6));
                return;
            }
            if (dataTable == 1058) {
                if (1 == option.getSortOrder()) {
                    pv1 pv1VarS = db.s();
                    String ssoid = option.getSsoid();
                    Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
                    i = pv1VarS.k(ssoid, i3);
                } else {
                    pv1 pv1VarS2 = db.s();
                    String ssoid2 = option.getSsoid();
                    Intrinsics.checkNotNullExpressionValue(ssoid2, "getSsoid(...)");
                    i = pv1VarS2.i(ssoid2, 20190101);
                }
                long jA7 = h55.a(i);
                option.setStartTime(jA7);
                option.setEndTime(h55.l(jA7));
                return;
            }
            if (dataTable != 1063) {
                wm4.c("DataReadUtil", "don't support read newest detail data!");
                return;
            }
            if (1 == option.getSortOrder()) {
                wyp wypVarN1 = db.n1();
                String ssoid3 = option.getSsoid();
                Intrinsics.checkNotNullExpressionValue(ssoid3, "getSsoid(...)");
                i2 = wypVarN1.k(ssoid3, i3);
            } else {
                wyp wypVarN12 = db.n1();
                String ssoid4 = option.getSsoid();
                Intrinsics.checkNotNullExpressionValue(ssoid4, "getSsoid(...)");
                i2 = wypVarN12.i(ssoid4, 20190101);
            }
            long jA8 = h55.a(i2) - 14400000;
            option.setStartTime(jA8);
            option.setEndTime(h55.l(jA8));
        }
    }
}
