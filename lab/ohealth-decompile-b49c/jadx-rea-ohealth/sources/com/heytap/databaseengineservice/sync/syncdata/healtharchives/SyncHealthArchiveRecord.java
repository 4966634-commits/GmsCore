package com.heytap.databaseengineservice.sync.syncdata.healtharchives;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.healtharchive.HealthArchiveFile;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthArchiveFile;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthArchiveRecord;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.healtharchive.HealthArchiveRecordPOJO;
import com.heytap.databaseengineservice.sync.syncdata.base.SyncData;
import com.heytap.databaseengineservice.sync.syncdata.healtharchives.SyncHealthArchiveRecord;
import com.oplus.aiunit.vision.fs8;
import com.oplus.aiunit.vision.l80;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.ns8;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.ps8;
import com.oplus.aiunit.vision.q42;
import com.oplus.aiunit.vision.qm;
import com.oplus.aiunit.vision.w2m;
import com.oplus.aiunit.vision.wm4;
import com.oplus.aiunit.vision.z12;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 02\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u00011B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\t2\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f0\u000e2\u0006\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001c\u0010\u0016J\u001d\u0010\u001f\u001a\u00020\t2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000fH\u0002¢\u0006\u0004\b\u001f\u0010\u000bR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010%R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010)R\u0014\u0010/\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00062"}, d2 = {"Lcom/heytap/databaseengineservice/sync/syncdata/healtharchives/SyncHealthArchiveRecord;", "Lcom/oplus/aiunit/vision/w2m;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/healtharchive/HealthArchiveRecordPOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", TtmlNode.TAG_BODY, "", "f0", "(Ljava/util/List;)V", "Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataTimeParams;", "param", "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "", "a0", "(Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataTimeParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "", "startTime", "endTime", "c", "(JJ)V", "r", "Lcom/heytap/databaseengine/model/healtharchive/HealthArchiveFile;", "fileList", "g0", "Lkotlinx/coroutines/CoroutineScope;", CmcdData.STREAM_TYPE_LIVE, "Lkotlinx/coroutines/CoroutineScope;", "mCoroutineScope", "Lcom/oplus/aiunit/vision/fs8;", "Lcom/oplus/aiunit/vision/fs8;", "mDao", "Lcom/oplus/aiunit/vision/ps8;", "n", "Lcom/oplus/aiunit/vision/ps8;", "mService", "o", "mCommonService", "Z", "()J", "localMaxVersion", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class SyncHealthArchiveRecord extends w2m<List<? extends HealthArchiveRecordPOJO>> {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope mCoroutineScope;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final fs8 mDao;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final ps8 mService;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final ps8 mCommonService;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncHealthArchiveRecord(@NotNull DataSyncOption option) {
        super(option.getSsoid());
        Intrinsics.checkNotNullParameter(option, "option");
        this.mCoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(new CoroutineName("SyncHealthArchiveRecord")));
        fs8 fs8VarP = this.d.P();
        Intrinsics.checkNotNullExpressionValue(fs8VarP, "healthArchiveRecordDao(...)");
        this.mDao = fs8VarP;
        q42 q42Var = q42.a;
        this.mService = (ps8) q42Var.j().Y(ps8.class);
        this.mCommonService = (ps8) q42Var.j().H(ps8.class);
    }

    private final long Z() {
        fs8 fs8Var = this.mDao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        long jC = fs8Var.c(ssoid);
        wm4.c("SyncHealthArchiveRecord", "localMaxVersion:" + jC);
        return jC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a0(PullSportHealthDataTimeParams pullSportHealthDataTimeParams, Continuation<? super DBBaseResponse<List<HealthArchiveRecordPOJO>>> continuation) {
        return this.mService.l(pullSportHealthDataTimeParams, continuation);
    }

    public static final ocd b0(SyncHealthArchiveRecord syncHealthArchiveRecord, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return syncHealthArchiveRecord.mCommonService.i(it);
    }

    public static final ocd c0(SyncHealthArchiveRecord syncHealthArchiveRecord, long j, long j2) {
        return syncHealthArchiveRecord.mService.r(new PullHealthDataVersionParams(j));
    }

    public static final Unit d0(SyncHealthArchiveRecord syncHealthArchiveRecord, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        syncHealthArchiveRecord.f0(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List e0(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt.listOf(Long.valueOf(((HealthArchiveRecordPOJO) it.get(0)).getModifiedTimestamp()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f0(List<HealthArchiveRecordPOJO> body) {
        List<HealthArchiveRecordPOJO> list = body;
        if (list == null || list.isEmpty()) {
            wm4.d("SyncHealthArchiveRecord", "saveDownloadData data is null or empty!");
            return;
        }
        wm4.a("SyncHealthArchiveRecord", "saveDownloadData list: " + body);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean z = false;
        for (HealthArchiveRecordPOJO healthArchiveRecordPOJO : body) {
            String strB = qm.a.b();
            Intrinsics.checkNotNull(strB);
            arrayList.add(new DBHealthArchiveRecord(strB, healthArchiveRecordPOJO.getName(), healthArchiveRecordPOJO.getDocId(), healthArchiveRecordPOJO.getFileSource(), healthArchiveRecordPOJO.getType(), healthArchiveRecordPOJO.getArchiveType(), healthArchiveRecordPOJO.getOwner(), healthArchiveRecordPOJO.getAge(), healthArchiveRecordPOJO.getGender(), healthArchiveRecordPOJO.getInstitute(), healthArchiveRecordPOJO.getStructData(), healthArchiveRecordPOJO.getClientFileList(), healthArchiveRecordPOJO.getDataCreatedTimestamp(), healthArchiveRecordPOJO.getUploadTimestamp(), healthArchiveRecordPOJO.getTag(), healthArchiveRecordPOJO.getOriginalTitle(), healthArchiveRecordPOJO.getSimplifyTitle(), healthArchiveRecordPOJO.getImgUrl(), healthArchiveRecordPOJO.getAnalysis(), healthArchiveRecordPOJO.getAnalysisTimestamp(), healthArchiveRecordPOJO.getSuggestion(), healthArchiveRecordPOJO.getGuessQuestions(), 1, 0, healthArchiveRecordPOJO.getDel(), healthArchiveRecordPOJO.getModifiedTimestamp(), 8388608, null));
            if (healthArchiveRecordPOJO.getDel() == 0) {
                wm4.a("SyncHealthArchiveRecord", "data.clientFileList:" + healthArchiveRecordPOJO.getClientFileList());
                List listD = nk8.d(healthArchiveRecordPOJO.getClientFileList(), HealthArchiveFile.class);
                if (!l80.b(listD)) {
                    Iterator it = listD.iterator();
                    while (it.hasNext()) {
                        ((HealthArchiveFile) it.next()).setDocId(healthArchiveRecordPOJO.getDocId());
                    }
                    Intrinsics.checkNotNull(listD);
                    arrayList2.addAll(listD);
                }
                z = true;
            }
        }
        boolean zD = new ns8().d(arrayList);
        g0(arrayList2);
        if (zD && z) {
            z12.g(this.a);
        }
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        SyncData.M(this, Z(), new Function1() { // from class: com.oplus.aiunit.vision.s4m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncHealthArchiveRecord.b0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.t4m
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SyncHealthArchiveRecord.c0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.u4m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncHealthArchiveRecord.d0(this.i, (List) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.v4m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncHealthArchiveRecord.e0((List) obj);
            }
        }, false, 32, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncHealthArchiveRecord$pullDataByTime$1(this, new PullSportHealthDataTimeParams(Z(), System.currentTimeMillis()), startTime, endTime, null), 3, null);
    }

    public final void g0(List<HealthArchiveFile> fileList) {
        if (l80.b(fileList)) {
            wm4.d("SyncHealthArchiveRecord", "saveHealthArchiveFileToDb  list is null or empty");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (HealthArchiveFile healthArchiveFile : fileList) {
            String strB = qm.a.b();
            Intrinsics.checkNotNull(strB);
            arrayList.add(new DBHealthArchiveFile(strB, healthArchiveFile.getClientFileId(), healthArchiveFile.getFileName(), healthArchiveFile.getDocId(), healthArchiveFile.getFileIndex(), nk8.g(healthArchiveFile.getOriginalUrl()), healthArchiveFile.getLocalPath(), nk8.g(healthArchiveFile.getCropUrl()), nk8.g(healthArchiveFile.getEnhanceUrl()), nk8.g(healthArchiveFile.getPdfImageUrl()), 0L, 1024, null));
        }
        this.d.O().e(arrayList);
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "HEALTH_ARCHIVE_RECORD";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
    }
}
