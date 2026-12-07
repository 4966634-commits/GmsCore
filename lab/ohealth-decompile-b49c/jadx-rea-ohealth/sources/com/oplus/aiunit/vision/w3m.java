package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.exerciseload.DBExerciseIntensity;
import com.heytap.databaseengineservice.sync.responsebean.ExerciseIntensityPOJO;
import com.heytap.databaseengineservice.sync.responsebean.PullDataVersionsParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.ResponseVersionsData;
import com.heytap.databaseengineservice.sync.syncdata.base.SyncData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 32\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u00014B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000b2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0015\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000e\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J%\u0010'\u001a\u00020\u000b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\t0$2\u0006\u0010&\u001a\u00020\u0003H\u0002¢\u0006\u0004\b'\u0010(J%\u0010*\u001a\u00020\u000b2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00030$2\u0006\u0010&\u001a\u00020\tH\u0002¢\u0006\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00102\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00065"}, d2 = {"Lcom/oplus/aiunit/vision/w3m;", "Lcom/oplus/aiunit/vision/v2m;", "Lcom/heytap/databaseengineservice/sync/responsebean/ResponseVersionsData;", "Lcom/heytap/databaseengineservice/sync/responsebean/ExerciseIntensityPOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "", "Lcom/heytap/databaseengineservice/db/table/exerciseload/DBExerciseIntensity;", "list", "", "h0", "(Ljava/util/List;)V", TtmlNode.TAG_BODY, "j0", "", "startTimestamp", "i0", "(J)Ljava/util/List;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "c0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "r", "startTime", "endTime", "c", "(JJ)V", "Lcom/oplus/aiunit/vision/h47;", "b0", "()Lcom/oplus/aiunit/vision/h47;", "", "dbDataList", "data", "k0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/ExerciseIntensityPOJO;)V", "pojoList", "l0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/db/table/exerciseload/DBExerciseIntensity;)V", "Lcom/oplus/aiunit/vision/p37;", "o", "Lcom/oplus/aiunit/vision/p37;", "mDao", "a0", "()J", "localMaxVersion", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncExerciseIntension.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncExerciseIntension.kt\ncom/heytap/databaseengineservice/sync/syncdata/SyncExerciseIntensity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,223:1\n1869#2,2:224\n*S KotlinDebug\n*F\n+ 1 SyncExerciseIntension.kt\ncom/heytap/databaseengineservice/sync/syncdata/SyncExerciseIntensity\n*L\n76#1:224,2\n*E\n"})
/* loaded from: classes8.dex */
public final class w3m extends v2m<ResponseVersionsData<ExerciseIntensityPOJO>> {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final p37 mDao;

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/oplus/aiunit/vision/w3m$b", "Lcom/oplus/aiunit/vision/um4;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "result", "", "e", "(Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List<DBExerciseIntensity> j;

        public b(List<DBExerciseIntensity> list) {
            this.j = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            wm4.b("SyncExerciseIntensity", "pushData onFailure: " + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody result) {
            Intrinsics.checkNotNullParameter(result, "result");
            wm4.c("SyncExerciseIntensity", "pushData success: " + result.getModifiedTime());
            w3m.this.c0(this.j, result);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3m(@NotNull DataSyncOption option) {
        super(option);
        Intrinsics.checkNotNullParameter(option, "option");
        p37 p37VarH = this.d.H();
        Intrinsics.checkNotNullExpressionValue(p37VarH, "exerciseIntensityDao(...)");
        this.mDao = p37VarH;
    }

    private final long a0() {
        p37 p37Var = this.mDao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        return RangesKt.coerceAtLeast(p37Var.c(ssoid), getEarliestVersion());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c0(List<DBExerciseIntensity> list, PushSportHealthDataRspBody body) {
        for (DBExerciseIntensity dBExerciseIntensity : list) {
            String ssoid = this.b;
            Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
            dBExerciseIntensity.setSsoid(ssoid);
            dBExerciseIntensity.setSyncStatus(1);
            dBExerciseIntensity.setModifiedTimestamp(body.getModifiedTime());
        }
        this.mDao.b(list);
    }

    public static final ocd d0(w3m w3mVar, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return w3mVar.b0().a(w3mVar.getVirtualSsoid(), w3mVar.getEncryptedFriendSsoid(), it);
    }

    public static final ocd e0(w3m w3mVar, long j, long j2) {
        return w3mVar.b0().c(w3mVar.getVirtualSsoid(), w3mVar.getEncryptedFriendSsoid(), new PullDataVersionsParams(j, j2));
    }

    public static final Unit f0(w3m w3mVar, ResponseVersionsData response) {
        Intrinsics.checkNotNullParameter(response, "response");
        w3mVar.j0(response.getDataList());
        return Unit.INSTANCE;
    }

    public static final List g0(ResponseVersionsData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = it.getDataList().iterator();
        while (it2.hasNext()) {
            arrayList.add(Long.valueOf(((ExerciseIntensityPOJO) it2.next()).getModifiedTimestamp()));
        }
        return arrayList;
    }

    private final void h0(List<DBExerciseIntensity> list) {
        wm4.c("SyncExerciseIntensity", "pushData start!");
        wm4.a("SyncExerciseIntensity", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<DBExerciseIntensity> it = list.iterator();
        while (it.hasNext()) {
            l0(arrayList, it.next());
        }
        b0().b(arrayList).D0(s2m.INSTANCE.a()).subscribe(new b(list));
    }

    private final List<DBExerciseIntensity> i0(long startTimestamp) {
        p37 p37Var = this.mDao;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBExerciseIntensity> listE = p37Var.e(startTimestamp, jCurrentTimeMillis, 5000, 0, ssoid);
        wm4.a("SyncExerciseIntensity", "getUploadData ssoid: " + this.b);
        return listE;
    }

    private final void j0(List<ExerciseIntensityPOJO> body) {
        List<ExerciseIntensityPOJO> list = body;
        if (list == null || list.isEmpty()) {
            wm4.d("SyncExerciseIntensity", "saveDownloadData data is null or empty!");
            return;
        }
        wm4.a("SyncExerciseIntensity", "saveDownloadData list: " + body);
        ArrayList arrayList = new ArrayList();
        Iterator<ExerciseIntensityPOJO> it = body.iterator();
        while (it.hasNext()) {
            k0(arrayList, it.next());
        }
        if (Intrinsics.areEqual(qm.a.b(), this.b)) {
            String ssoid = this.b;
            Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
            if (!StringsKt.startsWith$default(ssoid, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, false, 2, (Object) null)) {
                vw9 vw9VarB = uck.b(1079);
                Intrinsics.checkNotNull(vw9VarB, "null cannot be cast to non-null type com.heytap.databaseengineservice.store.stat.ExerciseIntensityStatProcess");
                ((i47) vw9VarB).a(arrayList, false);
                return;
            }
        }
        this.mDao.a(arrayList);
        wm4.c("SyncExerciseIntensity", "saveDownloadData friend data");
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncExerciseIntensity", "pullDataByVersion begin!");
        SyncData.M(this, a0(), new Function1() { // from class: com.oplus.aiunit.vision.s3m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return w3m.d0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.t3m
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return w3m.e0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.u3m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return w3m.f0(this.i, (ResponseVersionsData) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.v3m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return w3m.g0((ResponseVersionsData) obj);
            }
        }, false, 32, null);
    }

    public final h47 b0() {
        Object objB = k3h.b(h47.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (h47) objB;
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
    }

    public final void k0(List<DBExerciseIntensity> dbDataList, ExerciseIntensityPOJO data) {
        DBExerciseIntensity dBExerciseIntensity = new DBExerciseIntensity();
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        dBExerciseIntensity.setSsoid(ssoid);
        String dataClient = data.getDataClient();
        if (dataClient == null) {
            dataClient = "";
        }
        dBExerciseIntensity.setDataClient(dataClient);
        dBExerciseIntensity.setClientModel(data.getClientModel());
        dBExerciseIntensity.setStartTimestamp(data.getStartTimestamp());
        dBExerciseIntensity.setSportMode(Integer.valueOf(data.getWorkoutType()));
        dBExerciseIntensity.setDuration((int) data.getWorkoutDuration());
        dBExerciseIntensity.setValue(data.getExerciseIntensity() != null ? Double.valueOf(r4.intValue()) : null);
        dBExerciseIntensity.setRawExerciseIntensity(data.getRawExerciseIntensity());
        dBExerciseIntensity.setAlgoExerciseLoad(data.getAlgoExerciseLoad());
        dBExerciseIntensity.setAlgoResult(data.getAlgoResult());
        Long flashId = data.getFlashId();
        dBExerciseIntensity.setFlashId(flashId != null ? Integer.valueOf((int) flashId.longValue()) : null);
        dBExerciseIntensity.setModifySource(data.getModifySource());
        dBExerciseIntensity.setUpdateTimestamp(data.getUpdateTimestamp());
        dBExerciseIntensity.setDisplay(1);
        dBExerciseIntensity.setSyncStatus(1);
        dBExerciseIntensity.setModifiedTimestamp(data.getModifiedTimestamp());
        dbDataList.add(dBExerciseIntensity);
    }

    public final void l0(List<ExerciseIntensityPOJO> pojoList, DBExerciseIntensity data) {
        ExerciseIntensityPOJO exerciseIntensityPOJO = new ExerciseIntensityPOJO();
        exerciseIntensityPOJO.setDataClient(data.getDataClient());
        exerciseIntensityPOJO.setClientModel(data.getClientModel());
        exerciseIntensityPOJO.setStartTimestamp(data.getStartTimestamp());
        Integer sportMode = data.getSportMode();
        exerciseIntensityPOJO.setWorkoutType(sportMode != null ? sportMode.intValue() : -1);
        exerciseIntensityPOJO.setWorkoutDuration(data.getDuration());
        Double value = data.getValue();
        exerciseIntensityPOJO.setExerciseIntensity(value != null ? Integer.valueOf((int) value.doubleValue()) : null);
        exerciseIntensityPOJO.setRawExerciseIntensity(data.getRawExerciseIntensity());
        exerciseIntensityPOJO.setAlgoExerciseLoad(data.getAlgoExerciseLoad());
        exerciseIntensityPOJO.setAlgoResult(data.getAlgoResult());
        exerciseIntensityPOJO.setFlashId(data.getFlashId() != null ? Long.valueOf(r0.intValue()) : null);
        exerciseIntensityPOJO.setModifySource(data.getModifySource());
        exerciseIntensityPOJO.setUpdateTimestamp(data.getUpdateTimestamp());
        exerciseIntensityPOJO.setModifiedTimestamp(data.getModifiedTimestamp());
        if (exerciseIntensityPOJO.getWorkoutDuration() <= 0 || exerciseIntensityPOJO.getStartTimestamp() <= 1735660800000L) {
            return;
        }
        pojoList.add(exerciseIntensityPOJO);
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "EXERCISE_INTENSITY";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncExerciseIntensity", "pushData() enter!");
        wm4.c("SyncExerciseIntensity", "pushData() enter!");
        long j = 0;
        do {
            List<DBExerciseIntensity> listI0 = i0(j);
            if (listI0.isEmpty()) {
                wm4.c("SyncExerciseIntensity", "pushData has no data");
                i = 0;
            } else {
                List listV = v(listI0, 300);
                Intrinsics.checkNotNullExpressionValue(listV, "splitList(...)");
                Iterator it = listV.iterator();
                while (it.hasNext()) {
                    h0((List) it.next());
                }
                int size = listI0.size();
                long startTimestamp = listI0.get(size - 1).getStartTimestamp();
                wm4.c("SyncExerciseIntensity", "pushData startTimestamp:" + startTimestamp);
                i = size;
                j = startTimestamp;
            }
        } while (i >= 5000);
    }
}
