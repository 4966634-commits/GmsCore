package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.snore.OsaResultBean;
import com.heytap.databaseengine.model.snore.SnoreDbBuff;
import com.heytap.databaseengine.model.snore.SnoreRecordTimeInterval;
import com.heytap.databaseengine.model.snore.SnoreResultBean;
import com.heytap.databaseengine.model.snore.TypicalFragmentBean;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.snore.DBHrvData;
import com.heytap.databaseengineservice.db.table.snore.DBOsaResult;
import com.heytap.databaseengineservice.db.table.snore.DBSensorOsa;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreEnvNoise;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreFeature;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/o9c;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class o9c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\rJ\u001f\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u000bJ'\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u000bJ'\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u000bJ'\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0013\u0010\u000bJ'\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0014\u0010\u000bJ'\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/o9c$a;", "", "<init>", "()V", "Lcom/heytap/databaseengineservice/db/AppDatabase;", "mDB", "", "noAccountSsoid", "ssoid", "", "f", "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/lang/String;Ljava/lang/String;)V", "b", "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/lang/String;)V", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", CmcdData.STREAMING_FORMAT_HLS, "e", "g", "data", "", "Lcom/heytap/databaseengine/model/snore/TypicalFragmentBean;", "d", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "TAG", "Ljava/lang/String;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMigrateOsaResultUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MigrateOsaResultUtil.kt\ncom/heytap/databaseengineservice/store/migration/MigrateOsaResultUtil$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,257:1\n1869#2:258\n1869#2,2:259\n1870#2:261\n1869#2,2:262\n1869#2,2:264\n1869#2,2:266\n1869#2,2:268\n1869#2,2:270\n*S KotlinDebug\n*F\n+ 1 MigrateOsaResultUtil.kt\ncom/heytap/databaseengineservice/store/migration/MigrateOsaResultUtil$Companion\n*L\n46#1:258\n74#1:259,2\n46#1:261\n109#1:262,2\n148#1:264,2\n176#1:266,2\n211#1:268,2\n239#1:270,2\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.o9c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid) {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            wm4.c("MigrateOsaResultUtil", "delete no account snore db buff data");
            mDB.G0().d(noAccountSsoid);
        }

        @JvmStatic
        public final void b(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid) {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            wm4.c("MigrateOsaResultUtil", "delete no account snore result data");
            mDB.M0().d(noAccountSsoid);
        }

        @JvmStatic
        public final void c(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid) {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            wm4.c("MigrateOsaResultUtil", "delete no account typical fragment data");
            mDB.e1().d(noAccountSsoid);
        }

        public final List<TypicalFragmentBean> d(String data, String ssoid) {
            List<TypicalFragmentBean> listD = nk8.d(cgl.N(data), TypicalFragmentBean.class);
            List<TypicalFragmentBean> list = listD;
            if (list == null || list.isEmpty()) {
                return new ArrayList();
            }
            Iterator<T> it = listD.iterator();
            while (it.hasNext()) {
                ((TypicalFragmentBean) it.next()).setSsoid(ssoid);
            }
            return listD;
        }

        @JvmStatic
        public final void e(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid, @NotNull String ssoid) {
            int size;
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (true) {
                String str = noAccountSsoid;
                List<DBHrvData> listI = mDB.c0().i(0L, jCurrentTimeMillis, 5000, str);
                Intrinsics.checkNotNull(listI);
                if (listI.isEmpty()) {
                    size = 0;
                } else {
                    Iterator<T> it = listI.iterator();
                    while (it.hasNext()) {
                        ((DBHrvData) it.next()).setSsoid(ssoid);
                    }
                    wm4.c("MigrateOsaResultUtil", "save hrv data:" + new uj9().d(listI));
                    size = listI.size();
                    jCurrentTimeMillis = listI.get(size + (-1)).getStartTimestamp();
                }
                if (size < 5000) {
                    mDB.c0().d(str);
                    return;
                }
                noAccountSsoid = str;
            }
        }

        @JvmStatic
        public final void f(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid, @NotNull String ssoid) {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            int i = h55.i(System.currentTimeMillis());
            ArrayList arrayList = new ArrayList();
            List<DBOsaResult> listI = mDB.i0().i(noAccountSsoid, 0, i, 1, 7);
            Intrinsics.checkNotNull(listI);
            if (listI.isEmpty()) {
                return;
            }
            for (DBOsaResult dBOsaResult : listI) {
                OsaResultBean osaResultBean = new OsaResultBean();
                osaResultBean.setSsoid(ssoid);
                osaResultBean.setDate(dBOsaResult.getDate());
                osaResultBean.setTimezone(dBOsaResult.getTimezone());
                osaResultBean.setFirstSleepTime(dBOsaResult.getFirstSleepTime());
                osaResultBean.setLastSleepTime(dBOsaResult.getLastSleepTime());
                osaResultBean.setFirstSpo2Time(dBOsaResult.getFirstSpo2Time());
                osaResultBean.setLastSpo2Time(dBOsaResult.getLastSpo2Time());
                osaResultBean.setFirstHrvTime(dBOsaResult.getFirstHrvTime());
                osaResultBean.setLastHrvTime(dBOsaResult.getLastHrvTime());
                osaResultBean.setFirstSnoreInfoTime(dBOsaResult.getFirstSnoreInfoTime());
                osaResultBean.setLastSnoreInfoTime(dBOsaResult.getLastSnoreInfoTime());
                osaResultBean.setRecordTimeInterval(nk8.d(dBOsaResult.getRecordTimeInterval(), SnoreRecordTimeInterval.class));
                osaResultBean.setOsaLevel(dBOsaResult.getOsaLevel());
                SnoreResultBean snoreResultBean = (SnoreResultBean) nk8.a(cgl.N(dBOsaResult.getSnoreResultBean()), SnoreResultBean.class);
                if (snoreResultBean != null) {
                    snoreResultBean.setSsoid(ssoid);
                    List<SnoreDbBuff> snoreDbBuff = snoreResultBean.getSnoreDbBuff();
                    if (snoreDbBuff == null || snoreDbBuff.isEmpty()) {
                        snoreResultBean.setSnoreDbBuff(new ArrayList());
                    } else {
                        List<SnoreDbBuff> snoreDbBuff2 = snoreResultBean.getSnoreDbBuff();
                        Intrinsics.checkNotNullExpressionValue(snoreDbBuff2, "getSnoreDbBuff(...)");
                        Iterator<T> it = snoreDbBuff2.iterator();
                        while (it.hasNext()) {
                            ((SnoreDbBuff) it.next()).setSsoid(ssoid);
                        }
                    }
                } else {
                    snoreResultBean = null;
                }
                osaResultBean.setSnoreResultBean(snoreResultBean);
                osaResultBean.setTypicalFragmentBeanList(o9c.INSTANCE.d(dBOsaResult.getTypicalFragmentBeanList(), ssoid));
                osaResultBean.setTypicalFragmentNum(dBOsaResult.getTypicalFragmentNum());
                osaResultBean.setOsaFeature(nk8.d(dBOsaResult.getOsaFeature(), Float.class));
                osaResultBean.setSleepBreathType(dBOsaResult.getSleepBreathType());
                osaResultBean.setInvalidSpo2Ratio(dBOsaResult.getInvalidSpo2Ratio());
                osaResultBean.setSnoreRatio(dBOsaResult.getSnoreRatio());
                osaResultBean.setExtension(dBOsaResult.getExtension());
                osaResultBean.setSyncStatus(dBOsaResult.getSyncStatus());
                osaResultBean.setVersion(dBOsaResult.getVersion());
                osaResultBean.setSnoreFileDataIdList(nk8.d(dBOsaResult.getSnoreFileDataIdList(), String.class));
                arrayList.add(osaResultBean);
            }
            wm4.c("MigrateOsaResultUtil", "save osa result start");
            new frd().c(arrayList);
            mDB.i0().j(listI);
        }

        @JvmStatic
        public final void g(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid, @NotNull String ssoid) {
            int size;
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (true) {
                String str = noAccountSsoid;
                List<DBSensorOsa> listI = mDB.v0().i(0L, jCurrentTimeMillis, 5000, str);
                Intrinsics.checkNotNull(listI);
                if (listI.isEmpty()) {
                    size = 0;
                } else {
                    Iterator<T> it = listI.iterator();
                    while (it.hasNext()) {
                        ((DBSensorOsa) it.next()).setSsoid(ssoid);
                    }
                    wm4.c("MigrateOsaResultUtil", "save sensor osa data:" + new s1i().d(listI));
                    size = listI.size();
                    jCurrentTimeMillis = listI.get(size + (-1)).getStartTimestamp();
                }
                if (size < 5000) {
                    mDB.v0().d(str);
                    return;
                }
                noAccountSsoid = str;
            }
        }

        @JvmStatic
        public final void h(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid, @NotNull String ssoid) {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            wm4.c("MigrateOsaResultUtil", "update snore db file info data");
            mDB.H0().d(noAccountSsoid, ssoid);
        }

        @JvmStatic
        public final void i(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid, @NotNull String ssoid) {
            int size;
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (true) {
                String str = noAccountSsoid;
                List<DBSnoreEnvNoise> listI = mDB.I0().i(0L, jCurrentTimeMillis, 5000, str);
                Intrinsics.checkNotNull(listI);
                if (listI.isEmpty()) {
                    size = 0;
                } else {
                    Iterator<T> it = listI.iterator();
                    while (it.hasNext()) {
                        ((DBSnoreEnvNoise) it.next()).setSsoid(ssoid);
                    }
                    wm4.c("MigrateOsaResultUtil", "save snore env noise data:" + new tkj().d(listI));
                    size = listI.size();
                    jCurrentTimeMillis = listI.get(size + (-1)).getStartTimestamp();
                }
                if (size < 5000) {
                    mDB.I0().d(str);
                    return;
                }
                noAccountSsoid = str;
            }
        }

        @JvmStatic
        public final void j(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid, @NotNull String ssoid) {
            int size;
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (true) {
                String str = noAccountSsoid;
                List<DBSnoreFeature> listI = mDB.J0().i(0L, jCurrentTimeMillis, 5000, str);
                Intrinsics.checkNotNull(listI);
                if (listI.isEmpty()) {
                    size = 0;
                } else {
                    Iterator<T> it = listI.iterator();
                    while (it.hasNext()) {
                        ((DBSnoreFeature) it.next()).setSsoid(ssoid);
                    }
                    wm4.c("MigrateOsaResultUtil", "save snore feature data:" + new zlj().d(listI));
                    size = listI.size();
                    jCurrentTimeMillis = listI.get(size + (-1)).getStartTimestamp();
                }
                if (size < 5000) {
                    mDB.J0().d(str);
                    return;
                }
                noAccountSsoid = str;
            }
        }

        public Companion() {
        }
    }
}
