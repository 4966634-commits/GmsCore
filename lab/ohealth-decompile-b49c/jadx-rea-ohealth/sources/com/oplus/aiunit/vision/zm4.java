package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBOneTimeSport;
import com.oplus.aiunit.vision.bq9;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/zm4;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class zm4 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/zm4$a;", "", "<init>", "()V", "Lcom/heytap/databaseengineservice/db/table/DBOneTimeSport;", "dbOneTimeSport", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/databaseengineservice/db/table/DBOneTimeSport;)V", "", "TAG", "Ljava/lang/String;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.zm4$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull DBOneTimeSport dbOneTimeSport) {
            Intrinsics.checkNotNullParameter(dbOneTimeSport, "dbOneTimeSport");
            if (dbOneTimeSport.getModifiedTime() <= 0 || dbOneTimeSport.getSource() == 3) {
                int source = dbOneTimeSport.getSource();
                if (source == 1) {
                    wm4.c("DBReportDataUtil", "data is from XUNJI");
                } else if (source == 2) {
                    wm4.c("DBReportDataUtil", "data is from LIANLIAN");
                } else if (source == 3) {
                    wm4.c("DBReportDataUtil", "data is from TBULU");
                }
                bq9.a aVarK = q42.a.k();
                String clientDataId = dbOneTimeSport.getClientDataId();
                Intrinsics.checkNotNullExpressionValue(clientDataId, "getClientDataId(...)");
                String deviceUniqueId = dbOneTimeSport.getDeviceUniqueId();
                Intrinsics.checkNotNullExpressionValue(deviceUniqueId, "getDeviceUniqueId(...)");
                String deviceType = dbOneTimeSport.getDeviceType();
                Intrinsics.checkNotNullExpressionValue(deviceType, "getDeviceType(...)");
                long j = 1000;
                aVarK.m(clientDataId, deviceUniqueId, deviceType, (int) (dbOneTimeSport.getStartTimestamp() / j), (int) (dbOneTimeSport.getEndTimestamp() / j), dbOneTimeSport.getSportMode(), dbOneTimeSport.getVersion(), dbOneTimeSport.getSource());
            }
        }

        public Companion() {
        }
    }
}
