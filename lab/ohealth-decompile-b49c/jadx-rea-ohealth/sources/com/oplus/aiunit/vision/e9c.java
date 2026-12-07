package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.cervicalspine.CervicalSpine;
import com.heytap.databaseengine.model.cervicalspine.CervicalSpineAction;
import com.heytap.databaseengine.model.cervicalspine.DetectType;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.cervicalspine.DBCervicalSpine;
import com.heytap.databaseengineservice.db.table.cervicalspine.DBCervicalSpineAction;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/e9c;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class e9c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/e9c$a;", "", "<init>", "()V", "Lcom/heytap/databaseengineservice/db/AppDatabase;", "mDB", "", "noAccountSsoid", "ssoid", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/lang/String;Ljava/lang/String;)V", "b", "TAG", "Ljava/lang/String;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMigrateCervicalSpineUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MigrateCervicalSpineUtil.kt\ncom/heytap/databaseengineservice/store/migration/MigrateCervicalSpineUtil$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,130:1\n1869#2,2:131\n1869#2,2:133\n*S KotlinDebug\n*F\n+ 1 MigrateCervicalSpineUtil.kt\ncom/heytap/databaseengineservice/store/migration/MigrateCervicalSpineUtil$Companion\n*L\n51#1:131,2\n101#1:133,2\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.e9c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid, @NotNull String ssoid) {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            String ssoid2 = ssoid;
            Intrinsics.checkNotNullParameter(ssoid2, "ssoid");
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (true) {
                List<DBCervicalSpine> listI = mDB.z().i(noAccountSsoid, 0L, jCurrentTimeMillis, 1, 5000);
                ArrayList arrayList = new ArrayList();
                for (DBCervicalSpine dBCervicalSpine : listI) {
                    long startTimestamp = dBCervicalSpine.getStartTimestamp();
                    long endTimestamp = dBCervicalSpine.getEndTimestamp();
                    String dataClient = dBCervicalSpine.getDataClient();
                    if (dataClient == null) {
                        dataClient = "unknown";
                    }
                    arrayList.add(new CervicalSpine(ssoid2, startTimestamp, endTimestamp, dataClient, dBCervicalSpine.getClientModel(), dBCervicalSpine.getLowHeadSeconds(), dBCervicalSpine.getWearSeconds(), dBCervicalSpine.getGoodSeconds(), dBCervicalSpine.getMildSeconds(), dBCervicalSpine.getHeavySeconds(), dBCervicalSpine.getLowHeadPercent()));
                    ssoid2 = ssoid;
                }
                int size = 0;
                if (!arrayList.isEmpty()) {
                    wm4.c("MigrateCervicalSpineUtil", "save cs data detail:" + (new k33().c(arrayList) == 0));
                    size = listI.size();
                    jCurrentTimeMillis = listI.get(size + (-1)).getStartTimestamp();
                }
                if (size < 5000) {
                    mDB.z().d(noAccountSsoid);
                    return;
                }
                ssoid2 = ssoid;
            }
        }

        @JvmStatic
        public final void b(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid, @NotNull String ssoid) {
            String str = noAccountSsoid;
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            String ssoid2 = ssoid;
            Intrinsics.checkNotNullParameter(ssoid2, "ssoid");
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (true) {
                List<DBCervicalSpineAction> listH = mDB.y().h(str, 0L, jCurrentTimeMillis, 5000, 1);
                String str2 = str;
                long j = jCurrentTimeMillis;
                ArrayList arrayList = new ArrayList();
                for (DBCervicalSpineAction dBCervicalSpineAction : listH) {
                    String dataClient = dBCervicalSpineAction.getDataClient();
                    if (dataClient == null) {
                        dataClient = "";
                    }
                    String clientModel = dBCervicalSpineAction.getClientModel();
                    long startTimestamp = dBCervicalSpineAction.getStartTimestamp();
                    List listD = nk8.d(dBCervicalSpineAction.getDetectTypeList(), DetectType.class);
                    Intrinsics.checkNotNullExpressionValue(listD, "fromJsonToList(...)");
                    arrayList.add(new CervicalSpineAction(ssoid2, dataClient, clientModel, startTimestamp, listD));
                    ssoid2 = ssoid;
                }
                int size = 0;
                if (arrayList.isEmpty()) {
                    jCurrentTimeMillis = j;
                } else {
                    wm4.c("MigrateCervicalSpineUtil", "save cs action data detail:" + (new h23().c(arrayList) == 0));
                    size = listH.size();
                    jCurrentTimeMillis = listH.get(size + (-1)).getStartTimestamp();
                }
                if (size < 5000) {
                    mDB.y().d(noAccountSsoid);
                    return;
                } else {
                    ssoid2 = ssoid;
                    str = str2;
                }
            }
        }

        public Companion() {
        }
    }
}
