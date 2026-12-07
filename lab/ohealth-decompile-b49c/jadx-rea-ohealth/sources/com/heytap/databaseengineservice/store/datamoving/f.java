package com.heytap.databaseengineservice.store.datamoving;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.snore.OsaResultBean;
import com.heytap.databaseengine.model.snore.SnoreDbBuff;
import com.heytap.databaseengine.model.snore.SnoreRecordTimeInterval;
import com.heytap.databaseengine.model.snore.SnoreResultBean;
import com.heytap.databaseengine.model.snore.TypicalFragmentBean;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.snore.DBHrvData;
import com.heytap.databaseengineservice.db.table.snore.DBOsaResult;
import com.heytap.databaseengineservice.db.table.snore.DBSensorOsa;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreDbFileInfo;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreEnvNoise;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreFeature;
import com.heytap.databaseengineservice.store.datamoving.DataMovingUtil;
import com.heytap.databaseengineservice.store.datamoving.f;
import com.oplus.aiunit.vision.cgl;
import com.oplus.aiunit.vision.frd;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.s1i;
import com.oplus.aiunit.vision.tkj;
import com.oplus.aiunit.vision.uj9;
import com.oplus.aiunit.vision.wm4;
import com.oplus.aiunit.vision.zlj;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/heytap/databaseengineservice/store/datamoving/f;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\tJ\u001f\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\tJ'\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\tJ\u001f\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\tJ\u001f\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0019\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001a\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001b\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001c\u0010\u0018J\u001f\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001d\u0010\u0018J'\u0010 \u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b \u0010!J'\u0010\"\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\"\u0010!J'\u0010#\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b#\u0010!J'\u0010$\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b$\u0010!J'\u0010%\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b%\u0010!J'\u0010&\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b&\u0010!R\u0014\u0010'\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/heytap/databaseengineservice/store/datamoving/f$a;", "", "<init>", "()V", "", "data", "uid", "", "D", "(Ljava/lang/String;Ljava/lang/String;)V", "ssoid", "", "Lcom/heytap/databaseengine/model/snore/TypicalFragmentBean;", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "M", "P", "Lcom/heytap/databaseengineservice/db/AppDatabase;", "mDB", "J", "(Ljava/lang/String;Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/lang/String;)V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "G", TtmlNode.TAG_P, "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/lang/String;)V", "v", "x", "t", "n", "r", "Ljava/io/File;", "file", "C", "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/io/File;Ljava/lang/String;)V", "L", UserInfo.SEX_OTHER, "I", "z", UserInfo.SEX_FEMALE, "TAG", "Ljava/lang/String;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMovingOsaResultUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MovingOsaResultUtil.kt\ncom/heytap/databaseengineservice/store/datamoving/MovingOsaResultUtil$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,368:1\n1869#2:369\n1869#2,2:370\n1870#2:372\n1869#2,2:373\n1869#2,2:375\n1869#2,2:377\n1869#2,2:379\n1869#2,2:381\n1869#2,2:383\n*S KotlinDebug\n*F\n+ 1 MovingOsaResultUtil.kt\ncom/heytap/databaseengineservice/store/datamoving/MovingOsaResultUtil$Companion\n*L\n164#1:369\n192#1:370,2\n164#1:372\n226#1:373,2\n249#1:375,2\n275#1:377,2\n305#1:379,2\n331#1:381,2\n357#1:383,2\n*E\n"})
    /* renamed from: com.heytap.databaseengineservice.store.datamoving.f$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final Unit B(String str, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f.INSTANCE.A(it, str);
            return Unit.INSTANCE;
        }

        public static final Unit E(String str, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f.INSTANCE.D(it, str);
            return Unit.INSTANCE;
        }

        public static final Unit H(String str, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f.INSTANCE.G(it, str);
            return Unit.INSTANCE;
        }

        public static final Unit K(AppDatabase appDatabase, String str, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f.INSTANCE.J(it, appDatabase, str);
            return Unit.INSTANCE;
        }

        public static final Unit N(String str, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f.INSTANCE.M(it, str);
            return Unit.INSTANCE;
        }

        public static final Unit Q(String str, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f.INSTANCE.P(it, str);
            return Unit.INSTANCE;
        }

        public static final List o(AppDatabase appDatabase, String str, long j) {
            return appDatabase.c0().i(0L, j, 5000, str);
        }

        public static final List q(AppDatabase appDatabase, String str, int i) {
            return appDatabase.i0().i(str, 0, i, 1, 200);
        }

        public static final List s(AppDatabase appDatabase, String str, long j) {
            return appDatabase.v0().i(0L, j, 5000, str);
        }

        public static final List u(AppDatabase appDatabase, String str, long j) {
            return appDatabase.H0().i(0L, j, 5000, str);
        }

        public static final List w(AppDatabase appDatabase, String str, long j) {
            return appDatabase.I0().i(0L, j, 5000, str);
        }

        public static final List y(AppDatabase appDatabase, String str, long j) {
            return appDatabase.J0().i(0L, j, 5000, str);
        }

        public final void A(String data, String uid) {
            List<DBHrvData> listD = nk8.d(data, DBHrvData.class);
            if (listD != null) {
                if (!Intrinsics.areEqual(((DBHrvData) listD.get(0)).getSsoid(), uid)) {
                    for (DBHrvData dBHrvData : listD) {
                        dBHrvData.setSsoid(uid);
                        dBHrvData.setSyncStatus(0);
                    }
                }
                new uj9().d(listD);
                wm4.c("MovingOsaResultUtil", "saveHrv size: " + listD.size());
                listD.clear();
            }
        }

        @JvmStatic
        public final void C(@NotNull AppDatabase mDB, @NotNull File file, @NotNull final String uid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(uid, "uid");
            DataMovingUtil.INSTANCE.r(mDB, file, new Function1() { // from class: com.oplus.aiunit.vision.hgc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return f.Companion.E(uid, (String) obj);
                }
            });
        }

        public final void D(String data, String uid) {
            List<DBOsaResult> listD = nk8.d(data, DBOsaResult.class);
            if (listD != null) {
                ArrayList arrayList = new ArrayList();
                for (DBOsaResult dBOsaResult : listD) {
                    OsaResultBean osaResultBean = new OsaResultBean();
                    osaResultBean.setSsoid(uid);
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
                        snoreResultBean.setSsoid(uid);
                        List<SnoreDbBuff> snoreDbBuff = snoreResultBean.getSnoreDbBuff();
                        if (snoreDbBuff == null || snoreDbBuff.isEmpty()) {
                            snoreResultBean.setSnoreDbBuff(new ArrayList());
                        } else {
                            List<SnoreDbBuff> snoreDbBuff2 = snoreResultBean.getSnoreDbBuff();
                            Intrinsics.checkNotNullExpressionValue(snoreDbBuff2, "getSnoreDbBuff(...)");
                            Iterator<T> it = snoreDbBuff2.iterator();
                            while (it.hasNext()) {
                                ((SnoreDbBuff) it.next()).setSsoid(uid);
                            }
                        }
                    } else {
                        snoreResultBean = null;
                    }
                    osaResultBean.setSnoreResultBean(snoreResultBean);
                    Companion companion = f.INSTANCE;
                    String typicalFragmentBeanList = dBOsaResult.getTypicalFragmentBeanList();
                    String ssoid = osaResultBean.getSsoid();
                    Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
                    osaResultBean.setTypicalFragmentBeanList(companion.m(typicalFragmentBeanList, ssoid));
                    osaResultBean.setOsaFeature(nk8.d(dBOsaResult.getOsaFeature(), Float.class));
                    osaResultBean.setSleepBreathType(dBOsaResult.getSleepBreathType());
                    osaResultBean.setInvalidSpo2Ratio(dBOsaResult.getInvalidSpo2Ratio());
                    osaResultBean.setSnoreRatio(dBOsaResult.getSnoreRatio());
                    osaResultBean.setExtension(dBOsaResult.getExtension());
                    osaResultBean.setSyncStatus(!Intrinsics.areEqual(dBOsaResult.getSsoid(), uid) ? 0 : dBOsaResult.getSyncStatus());
                    osaResultBean.setVersion(dBOsaResult.getVersion());
                    osaResultBean.setSnoreFileDataIdList(nk8.d(dBOsaResult.getSnoreFileDataIdList(), String.class));
                    arrayList.add(osaResultBean);
                }
                new frd().c(arrayList);
                wm4.c("MovingOsaResultUtil", "saveOsaResult size: " + arrayList.size());
                listD.clear();
                arrayList.clear();
            }
        }

        @JvmStatic
        public final void F(@NotNull AppDatabase mDB, @NotNull File file, @NotNull final String uid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(uid, "uid");
            DataMovingUtil.INSTANCE.r(mDB, file, new Function1() { // from class: com.oplus.aiunit.vision.igc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return f.Companion.H(uid, (String) obj);
                }
            });
        }

        public final void G(String data, String uid) {
            List<DBSensorOsa> listD = nk8.d(data, DBSensorOsa.class);
            if (listD != null) {
                if (!Intrinsics.areEqual(((DBSensorOsa) listD.get(0)).getSsoid(), uid)) {
                    for (DBSensorOsa dBSensorOsa : listD) {
                        dBSensorOsa.setSsoid(uid);
                        dBSensorOsa.setSyncStatus(0);
                    }
                }
                new s1i().d(listD);
                wm4.c("MovingOsaResultUtil", "saveSensorOsa size: " + listD.size());
                listD.clear();
            }
        }

        @JvmStatic
        public final void I(@NotNull final AppDatabase mDB, @NotNull File file, @NotNull final String uid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(uid, "uid");
            DataMovingUtil.Companion companion = DataMovingUtil.INSTANCE;
            companion.r(mDB, file, new Function1() { // from class: com.oplus.aiunit.vision.qgc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return f.Companion.K(mDB, uid, (String) obj);
                }
            });
            companion.e(companion.g() + File.separator + "edit", companion.i());
        }

        public final void J(String data, AppDatabase mDB, String uid) {
            List<DBSnoreDbFileInfo> listD = nk8.d(data, DBSnoreDbFileInfo.class);
            if (listD != null) {
                if (!Intrinsics.areEqual(listD.get(0).getSsoid(), uid)) {
                    for (DBSnoreDbFileInfo dBSnoreDbFileInfo : listD) {
                        dBSnoreDbFileInfo.setSsoid(uid);
                        dBSnoreDbFileInfo.setSyncStatus(0);
                    }
                }
                mDB.H0().a(listD);
                wm4.c("MovingOsaResultUtil", "saveSnoreDbFileInfo size: " + listD.size());
                listD.clear();
            }
        }

        @JvmStatic
        public final void L(@NotNull AppDatabase mDB, @NotNull File file, @NotNull final String uid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(uid, "uid");
            DataMovingUtil.INSTANCE.r(mDB, file, new Function1() { // from class: com.oplus.aiunit.vision.rgc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return f.Companion.N(uid, (String) obj);
                }
            });
        }

        public final void M(String data, String uid) {
            List<DBSnoreEnvNoise> listD = nk8.d(data, DBSnoreEnvNoise.class);
            if (listD != null) {
                if (!Intrinsics.areEqual(((DBSnoreEnvNoise) listD.get(0)).getSsoid(), uid)) {
                    for (DBSnoreEnvNoise dBSnoreEnvNoise : listD) {
                        dBSnoreEnvNoise.setSsoid(uid);
                        dBSnoreEnvNoise.setSyncStatus(0);
                    }
                }
                new tkj().d(listD);
                wm4.c("MovingOsaResultUtil", "saveSnoreEnvNoise size: " + listD.size());
                listD.clear();
            }
        }

        @JvmStatic
        public final void O(@NotNull AppDatabase mDB, @NotNull File file, @NotNull final String uid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(uid, "uid");
            DataMovingUtil.INSTANCE.r(mDB, file, new Function1() { // from class: com.oplus.aiunit.vision.ogc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return f.Companion.Q(uid, (String) obj);
                }
            });
        }

        public final void P(String data, String uid) {
            List<DBSnoreFeature> listD = nk8.d(data, DBSnoreFeature.class);
            if (listD != null) {
                if (!Intrinsics.areEqual(((DBSnoreFeature) listD.get(0)).getSsoid(), uid)) {
                    for (DBSnoreFeature dBSnoreFeature : listD) {
                        dBSnoreFeature.setSsoid(uid);
                        dBSnoreFeature.setSyncStatus(0);
                    }
                }
                new zlj().d(listD);
                wm4.c("MovingOsaResultUtil", "saveSnoreFeature size: " + listD.size());
                listD.clear();
            }
        }

        public final List<TypicalFragmentBean> m(String data, String ssoid) {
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
        public final void n(@NotNull final AppDatabase mDB, @NotNull final String ssoid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            DataMovingUtil.Companion companion = DataMovingUtil.INSTANCE;
            companion.l(mDB, 5000, companion.g() + File.separator + "hrv.txt", new Function1() { // from class: com.oplus.aiunit.vision.jgc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return f.Companion.o(mDB, ssoid, ((Long) obj).longValue());
                }
            });
        }

        @JvmStatic
        public final void p(@NotNull final AppDatabase mDB, @NotNull final String ssoid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            DataMovingUtil.Companion companion = DataMovingUtil.INSTANCE;
            companion.n(mDB, 200, companion.g() + File.separator + "osaresult.txt", new Function1() { // from class: com.oplus.aiunit.vision.kgc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return f.Companion.q(mDB, ssoid, ((Integer) obj).intValue());
                }
            });
        }

        @JvmStatic
        public final void r(@NotNull final AppDatabase mDB, @NotNull final String ssoid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            DataMovingUtil.Companion companion = DataMovingUtil.INSTANCE;
            companion.l(mDB, 5000, companion.g() + File.separator + "sensorosa.txt", new Function1() { // from class: com.oplus.aiunit.vision.ggc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return f.Companion.s(mDB, ssoid, ((Long) obj).longValue());
                }
            });
        }

        @JvmStatic
        public final void t(@NotNull final AppDatabase mDB, @NotNull final String ssoid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            DataMovingUtil.Companion companion = DataMovingUtil.INSTANCE;
            companion.l(mDB, 5000, companion.g() + File.separator + "snoredbfileinfo.txt", new Function1() { // from class: com.oplus.aiunit.vision.mgc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return f.Companion.u(mDB, ssoid, ((Long) obj).longValue());
                }
            });
            companion.e(companion.i(), companion.g());
        }

        @JvmStatic
        public final void v(@NotNull final AppDatabase mDB, @NotNull final String ssoid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            DataMovingUtil.Companion companion = DataMovingUtil.INSTANCE;
            companion.l(mDB, 5000, companion.g() + File.separator + "snoreenvnoise.txt", new Function1() { // from class: com.oplus.aiunit.vision.ngc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return f.Companion.w(mDB, ssoid, ((Long) obj).longValue());
                }
            });
        }

        @JvmStatic
        public final void x(@NotNull final AppDatabase mDB, @NotNull final String ssoid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            DataMovingUtil.Companion companion = DataMovingUtil.INSTANCE;
            companion.l(mDB, 5000, companion.g() + File.separator + "snorefeature.txt", new Function1() { // from class: com.oplus.aiunit.vision.lgc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return f.Companion.y(mDB, ssoid, ((Long) obj).longValue());
                }
            });
        }

        @JvmStatic
        public final void z(@NotNull AppDatabase mDB, @NotNull File file, @NotNull final String uid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(uid, "uid");
            DataMovingUtil.INSTANCE.r(mDB, file, new Function1() { // from class: com.oplus.aiunit.vision.pgc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return f.Companion.B(uid, (String) obj);
                }
            });
        }

        public Companion() {
        }
    }
}
