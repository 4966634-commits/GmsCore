package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.wear_companion.zzfjm;
import com.heytap.databaseengine.callback.IDataOperateListener;
import com.heytap.databaseengine.callback.IDataReadResultListener;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengine.option.DataDeleteOption;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.DBOneTimeSport;
import com.heytap.databaseengineservice.paramscheck.ParamsCheckException;
import com.heytap.health.base.router.health.IHCDataShareService;
import com.heytap.health.base.router.health.IStravaShareService;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.bq9;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0015\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00132\b\u0010\u0007\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0017\u0010\nJ\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001f\u001a\u00020\b2\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\b2\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH\u0002¢\u0006\u0004\b!\u0010\"J1\u0010'\u001a\u00020&2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u001a2\u0006\u0010%\u001a\u00020\u000bH\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b)\u0010\u0019R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010*R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010*R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000b0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010*¨\u0006/"}, d2 = {"Lcom/oplus/aiunit/vision/hy4;", "", "<init>", "()V", "Lcom/heytap/databaseengine/option/DataInsertOption;", "option", "Lcom/heytap/databaseengine/callback/IDataOperateListener;", "listener", "", "d", "(Lcom/heytap/databaseengine/option/DataInsertOption;Lcom/heytap/databaseengine/callback/IDataOperateListener;)V", "", "syncDataType", "syncAction", "f", "(II)V", "Lcom/heytap/databaseengine/option/DataDeleteOption;", "b", "(Lcom/heytap/databaseengine/option/DataDeleteOption;Lcom/heytap/databaseengine/callback/IDataOperateListener;)V", "Lcom/heytap/databaseengine/option/DataReadOption;", "Lcom/heytap/databaseengine/callback/IDataReadResultListener;", "e", "(Lcom/heytap/databaseengine/option/DataReadOption;Lcom/heytap/databaseengine/callback/IDataReadResultListener;)V", "c", "j", "(Lcom/heytap/databaseengine/option/DataInsertOption;)V", "", "Lcom/heytap/databaseengineservice/db/table/DBOneTimeSport;", "dbOneTimeSportList", "", "endTime", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;J)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/util/List;)V", "Lcom/heytap/databaseengine/model/SportHealthData;", "sportHealthDataList", "tableType", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/databaseengine/callback/IDataOperateListener;Ljava/util/List;I)Z", "g", "Ljava/util/List;", "mBlanketDataReturn", "healthConnectData", "", "read20PMDetailTables", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDataHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataHelper.kt\ncom/heytap/databaseengineservice/servicehelper/DataHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,369:1\n1011#2,2:370\n1021#2,2:372\n*S KotlinDebug\n*F\n+ 1 DataHelper.kt\ncom/heytap/databaseengineservice/servicehelper/DataHelper\n*L\n127#1:370,2\n129#1:372,2\n*E\n"})
/* loaded from: classes8.dex */
public final class hy4 {

    @NotNull
    public static final hy4 a = new hy4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<Object> mBlanketDataReturn = new ArrayList();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<Integer> healthConnectData = CollectionsKt.listOf((Object[]) new Integer[]{1001, 1008, 1052, 1014, 1021, Integer.valueOf(AnalyticsListener.EVENT_AUDIO_TRACK_RELEASED), 1048});

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<Integer> read20PMDetailTables = CollectionsKt.mutableListOf(1010, 1045, Integer.valueOf(zzfjm.zzC), Integer.valueOf(zzfjm.zzD), 1048, 1063, 1066, 1067, 1070);

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 DataHelper.kt\ncom/heytap/databaseengineservice/servicehelper/DataHelper\n*L\n1#1,328:1\n127#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((SportHealthData) t).getStartTimestamp()), Long.valueOf(((SportHealthData) t2).getStartTimestamp()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 DataHelper.kt\ncom/heytap/databaseengineservice/servicehelper/DataHelper\n*L\n1#1,328:1\n129#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((SportHealthData) t2).getTimestamp()), Long.valueOf(((SportHealthData) t).getTimestamp()));
        }
    }

    public final boolean a(IDataOperateListener listener, List<? extends SportHealthData> sportHealthDataList, int tableType) {
        List<? extends SportHealthData> list = sportHealthDataList;
        if (list != null && !list.isEmpty()) {
            return false;
        }
        wm4.c("DataHelper", "insertSportData data is null or empty, tableType:" + tableType);
        xwa.b(listener, 0, mBlanketDataReturn);
        return true;
    }

    public final void b(@Nullable DataDeleteOption option, @Nullable IDataOperateListener listener) {
        if (option != null) {
            try {
                String ssoid = option.getSsoid();
                if (ssoid != null && ssoid.length() != 0) {
                    xwa.b(listener, f8k.d(option.getDataTable()).b(option), mBlanketDataReturn);
                    return;
                }
            } catch (Exception e) {
                wm4.b("DataHelper", "delete sport health data e = " + e.getMessage());
                xwa.b(listener, 101003, mBlanketDataReturn);
                return;
            }
        }
        wm4.d("DataHelper", "deleteSportHealthData() param is null!");
        xwa.b(listener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, mBlanketDataReturn);
    }

    public final void c(@NotNull DataInsertOption option, @Nullable IDataOperateListener listener) {
        Intrinsics.checkNotNullParameter(option, "option");
        wm4.c("DataHelper", "insertFitData enter, table:" + option.getDataTable());
        try {
            int dataTable = option.getDataTable();
            List<SportHealthData> datas = option.getDatas();
            if (dataTable == 1004) {
                if (new ku7().a(datas) && !datas.isEmpty()) {
                    n80.b(3).a(datas.get(0).getDeviceUniqueId(), datas.get(0).getStartTimestamp(), datas.get(0).getTimestamp(), false);
                }
                j(option);
                f(1000, 0);
            } else if (dataTable == 1006) {
                new ju7().a(datas);
            } else if (dataTable == 1007) {
                new wu7().a(datas);
            }
            xwa.b(listener, 0, mBlanketDataReturn);
        } catch (Exception e) {
            wm4.b("DataHelper", "insert fit data e = " + e.getMessage());
            xwa.b(listener, 101001, mBlanketDataReturn);
        }
    }

    public final void d(@Nullable DataInsertOption option, @Nullable IDataOperateListener listener) {
        String deviceUniqueId;
        try {
            if (option == null) {
                wm4.d("DataHelper", "insertSportHealthData() param is null!");
                xwa.b(listener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, mBlanketDataReturn);
                return;
            }
            String strB = qm.a.b();
            List<SportHealthData> listB = new y7a().b(option);
            int dataTable = option.getDataTable();
            if (a(listener, listB, dataTable)) {
                return;
            }
            wm4.c("DataHelper", "insertSportData really start, table_type:" + dataTable + ", size is:" + listB.size() + ", ssoid:" + listB.get(0).getSsoid());
            if (!Intrinsics.areEqual(strB, listB.get(0).getSsoid()) && (deviceUniqueId = listB.get(0).getDeviceUniqueId()) != null && deviceUniqueId.length() != 0) {
                wm4.c("DataHelper", "userId != data's userId, userId:" + strB);
                bq9.a aVarK = q42.a.k();
                String ssoid = listB.get(0).getSsoid();
                Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
                String deviceUniqueId2 = listB.get(0).getDeviceUniqueId();
                Intrinsics.checkNotNullExpressionValue(deviceUniqueId2, "getDeviceUniqueId(...)");
                if (strB == null) {
                    strB = "";
                }
                aVarK.p(ssoid, deviceUniqueId2, strB);
            }
            int iC = f8k.d(dataTable).c(listB);
            if (iC == 0) {
                z4d.h().p(listB, dataTable);
                g(option);
                j(option);
            }
            if (iC == -1 || iC == 0) {
                iC = 0;
            }
            xwa.b(listener, new int[]{iC}[0], mBlanketDataReturn);
        } catch (ParamsCheckException e) {
            wm4.b("DataHelper", "insertSportHealthData() ParamsCheckException = " + e.getMessage());
            xwa.b(listener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, mBlanketDataReturn);
        } catch (Exception e2) {
            wm4.b("DataHelper", "insert sport health data e = " + ExceptionsKt.stackTraceToString(e2));
            xwa.b(listener, 101001, mBlanketDataReturn);
        }
    }

    public final void e(@Nullable DataReadOption option, @Nullable IDataReadResultListener listener) {
        if (option != null) {
            try {
                String ssoid = option.getSsoid();
                if (ssoid != null && ssoid.length() != 0) {
                    wm4.c("DataHelper", "readSportHealthData: start table is:" + option.getDataTable() + ", startTime:" + option.getStartTime() + ", endTime:" + option.getEndTime());
                    if (!option.getSsoid().equals(q42.a.a().getSsoid())) {
                        if (read20PMDetailTables.contains(Integer.valueOf(option.getDataTable()))) {
                            option.setStartTime(RangesKt.coerceAtLeast(option.getStartTime(), h55.q(p4m.c().b(option.getSsoid()))));
                            wm4.c("DataHelper", "readSportHealthData 20PM data after processed, startTime:" + option.getStartTime() + ", endTime:" + option.getEndTime());
                        } else {
                            option.setStartTime(RangesKt.coerceAtLeast(option.getStartTime(), h55.r(p4m.c().b(option.getSsoid()))));
                            wm4.c("DataHelper", "readSportHealthData data after processed, startTime:" + option.getStartTime() + ", endTime:" + option.getEndTime());
                        }
                    }
                    f8k.d(option.getDataTable()).read(option, listener);
                    wm4.c("DataHelper", "read: read all over, table is:" + option.getDataTable());
                    xwa.c(listener, mBlanketDataReturn, 0, 2);
                    return;
                }
            } catch (Exception e) {
                wm4.b("DataHelper", "read sport health data e:" + ExceptionsKt.stackTraceToString(e));
                xwa.c(listener, mBlanketDataReturn, 101002, 2);
                return;
            }
        }
        wm4.d("DataHelper", "readSportHealthData() param is null!");
        xwa.c(listener, mBlanketDataReturn, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, 2);
    }

    public final void f(int syncDataType, int syncAction) {
        wm4.c("DataHelper", "startAutoSyncData enter!");
        if (q42.a.a().a()) {
            wm4.c("DataHelper", "startAutoSyncData enter, in oplus feature");
            return;
        }
        DataSyncOption dataSyncOption = new DataSyncOption(0, 0, 0, 0, null, null, 0L, 127, null);
        dataSyncOption.setSyncDataType(syncDataType);
        dataSyncOption.setSyncAction(syncAction);
        dataSyncOption.setSyncScope(1);
        o2m.i().a(dataSyncOption);
    }

    public final void g(DataInsertOption option) {
        q42 q42Var = q42.a;
        if (q42Var.a().b()) {
            return;
        }
        int dataTable = option.getDataTable();
        if (dataTable == 1004 || dataTable == 1012) {
            f(1000, 0);
        } else if (dataTable == 1024) {
            f(13, 1);
        } else if (dataTable != 1075) {
            switch (dataTable) {
                case 1172:
                case 1173:
                case 1174:
                case 1175:
                case 1176:
                case 1177:
                    f(17, 1);
                    break;
            }
        } else {
            f(18, 0);
        }
        q42Var.d().f(true);
    }

    public final void h(List<? extends DBOneTimeSport> dbOneTimeSportList, long endTime) {
        try {
            List<OneTimeSport> listV = i25.a.v(dbOneTimeSportList);
            if (listV != null) {
                Object objNavigation = u1.c().a("/health/HealthConnectDataManager").navigation();
                Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.base.router.health.IHCDataShareService");
                ((IHCDataShareService) objNavigation).insertOneTimeSportData(new ArrayList(listV), endTime);
            }
        } catch (Exception e) {
            wm4.b("DataHelper", "syncOneTimeSportToHc:" + e.getMessage());
        }
    }

    public final void i(List<? extends DBOneTimeSport> dbOneTimeSportList) {
        try {
            List<OneTimeSport> listV = i25.a.v(dbOneTimeSportList);
            if (listV != null) {
                Object objNavigation = u1.c().a("/health/StravaDataManager").navigation();
                Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.base.router.health.IStravaShareService");
                ((IStravaShareService) objNavigation).insertOneTimeSportData(listV);
            }
        } catch (Exception e) {
            wm4.b("DataHelper", "syncOneTimeSportToStrava:" + e.getMessage());
        }
    }

    public final void j(DataInsertOption option) {
        List<SportHealthData> datas = option.getDatas();
        if (datas == null || datas.isEmpty()) {
            return;
        }
        if (datas.size() > 1) {
            CollectionsKt.sortWith(datas, new a());
        }
        long startTimestamp = datas.get(0).getStartTimestamp();
        if (datas.size() > 1) {
            CollectionsKt.sortWith(datas, new b());
        }
        long endTimestamp = datas.get(0).getTimestamp();
        if (healthConnectData.contains(Integer.valueOf(option.getDataTable()))) {
            Object objNavigation = u1.c().a("/health/HealthConnectDataManager").navigation();
            Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.base.router.health.IHCDataShareService");
            ((IHCDataShareService) objNavigation).insertData(option.getDataTable(), startTimestamp, endTimestamp);
        }
        if (1004 == option.getDataTable()) {
            List<DBOneTimeSport> listK = AppDatabase.M(jf8.a()).S0().k(datas.get(0).getSsoid(), startTimestamp, endTimestamp);
            i(listK);
            h(listK, endTimestamp);
        }
    }
}
