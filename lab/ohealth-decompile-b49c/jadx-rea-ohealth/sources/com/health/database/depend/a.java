package com.health.database.depend;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.SleepIndex;
import com.heytap.databaseengineservice.db.table.DBSleepIndex;
import com.heytap.health.base.track.quality.QualityTrack;
import com.heytap.health.base.track.quality.Scenes;
import com.oplus.aiunit.vision.bq9;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.i25;
import com.oplus.aiunit.vision.iw8;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.w5j;
import com.oplus.aiunit.vision.xye;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b \u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001e\u001a\u00020\u001d2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010#J'\u0010(\u001a\u00020!2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$2\u0006\u0010'\u001a\u00020$H\u0016¢\u0006\u0004\b(\u0010)J/\u0010.\u001a\u00020!2\u0006\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020\u00152\u0006\u0010,\u001a\u00020\b2\u0006\u0010-\u001a\u00020\bH\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020!H\u0016¢\u0006\u0004\b0\u0010\u0004J\u0017\u00102\u001a\u00020!2\u0006\u00101\u001a\u00020\bH\u0016¢\u0006\u0004\b2\u0010#J\u0017\u00103\u001a\u00020!2\u0006\u00101\u001a\u00020\bH\u0016¢\u0006\u0004\b3\u0010#JO\u0010<\u001a\u00020!2\u0006\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020\b2\u0006\u00106\u001a\u00020\b2\u0006\u00107\u001a\u00020\u00152\u0006\u00108\u001a\u00020\u00152\u0006\u00109\u001a\u00020\u00152\u0006\u0010:\u001a\u00020\u00152\u0006\u0010;\u001a\u00020\u0015H\u0016¢\u0006\u0004\b<\u0010=J'\u0010A\u001a\u00020!2\u0006\u0010>\u001a\u00020\b2\u0006\u0010?\u001a\u00020\b2\u0006\u0010@\u001a\u00020\bH\u0016¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020!2\u0006\u00101\u001a\u00020\bH\u0016¢\u0006\u0004\bC\u0010#¨\u0006D"}, d2 = {"Lcom/health/database/depend/a;", "Lcom/oplus/aiunit/vision/bq9;", "Lcom/oplus/aiunit/vision/bq9$a;", "<init>", "()V", "Landroid/content/Context;", "c", "()Landroid/content/Context;", "", "f", "()Ljava/lang/String;", "", "q", "()Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "tag", "Ljava/util/concurrent/ExecutorService;", "d", "(Ljava/lang/String;)Ljava/util/concurrent/ExecutorService;", "r", "", "threadCounts", "Ljava/util/concurrent/Executor;", "n", "(Ljava/lang/String;I)Ljava/util/concurrent/Executor;", "", "Lcom/heytap/databaseengineservice/db/table/DBSleepIndex;", "dbSleepIndexList", "Lcom/heytap/databaseengine/model/SleepIndex;", "b", "(Ljava/util/List;)Lcom/heytap/databaseengine/model/SleepIndex;", "reason", "", "j", "(Ljava/lang/String;)V", "", "pageId", "moduleId", "position1", "g", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "api", "uid", "statusCode", "sdkVersion", "o", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "e", NotificationCompat.CATEGORY_MESSAGE, CmcdData.STREAMING_FORMAT_HLS, CmcdData.STREAM_TYPE_LIVE, "clientDataId", "deviceUniqueId", "deviceType", "startTimestamp", "endTimestamp", "sportMode", "version", "source", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIII)V", "dataUid", "dataClient", "dbUid", TtmlNode.TAG_P, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "k", "depend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCommonDelegateImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonDelegateImpl.kt\ncom/health/database/depend/CommonDelegateImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,173:1\n1#2:174\n*E\n"})
/* loaded from: classes9.dex */
public final class a implements bq9, bq9.a {
    @Override // com.oplus.aiunit.vision.bq9
    public boolean a() {
        return ml0.j();
    }

    @Override // com.oplus.aiunit.vision.bq9
    @NotNull
    public SleepIndex b(@NotNull List<? extends DBSleepIndex> dbSleepIndexList) {
        List<SleepIndex> listB;
        SleepIndex sleepIndex;
        Intrinsics.checkNotNullParameter(dbSleepIndexList, "dbSleepIndexList");
        List<SleepIndex> listF = i25.a.F(dbSleepIndexList);
        return (listF == null || (listB = new w5j().b(listF)) == null || (sleepIndex = listB.get(0)) == null) ? new SleepIndex() : sleepIndex;
    }

    @Override // com.oplus.aiunit.vision.bq9
    @NotNull
    public Context c() {
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        return contextA;
    }

    @Override // com.oplus.aiunit.vision.bq9
    @NotNull
    public ExecutorService d(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ExecutorService executorServiceE = iw8.e(tag);
        Intrinsics.checkNotNullExpressionValue(executorServiceE, "newSingleThreadExecutor(...)");
        return executorServiceE;
    }

    @Override // com.oplus.aiunit.vision.bq9.a
    public void e() {
        QualityTrack.a.b(Scenes.DB_RECOVERY);
    }

    @Override // com.oplus.aiunit.vision.bq9
    @NotNull
    public String f() {
        String strU = hnh.m("privacy_sync_data_state").u("privacy_data_sync_state", "0");
        Intrinsics.checkNotNullExpressionValue(strU, "getString(...)");
        return strU;
    }

    @Override // com.oplus.aiunit.vision.bq9.a
    public void g(@NotNull Object pageId, @NotNull Object moduleId, @NotNull Object position1) {
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        Intrinsics.checkNotNullParameter(position1, "position1");
    }

    @Override // com.oplus.aiunit.vision.bq9.a
    public void h(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        QualityTrack.a.f(Scenes.DB_RECOVERY, msg);
    }

    @Override // com.oplus.aiunit.vision.bq9
    @Nullable
    public String i() {
        return ml0.h();
    }

    @Override // com.oplus.aiunit.vision.bq9
    public void j(@NotNull String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        c0f.k(reason);
    }

    @Override // com.oplus.aiunit.vision.bq9.a
    public void k(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.oplus.aiunit.vision.bq9.a
    public void l(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        QualityTrack.a.d(Scenes.DB_RECOVERY, msg);
    }

    @Override // com.oplus.aiunit.vision.bq9.a
    public void m(@NotNull String clientDataId, @NotNull String deviceUniqueId, @NotNull String deviceType, int startTimestamp, int endTimestamp, int sportMode, int version, int source) {
        Intrinsics.checkNotNullParameter(clientDataId, "clientDataId");
        Intrinsics.checkNotNullParameter(deviceUniqueId, "deviceUniqueId");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
    }

    @Override // com.oplus.aiunit.vision.bq9
    @NotNull
    public Executor n(@NotNull String tag, int threadCounts) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Executor executorC = iw8.c(tag, threadCounts);
        Intrinsics.checkNotNullExpressionValue(executorC, "newFixedThreadPool(...)");
        return executorC;
    }

    @Override // com.oplus.aiunit.vision.bq9.a
    public void o(@NotNull String api, int uid, @NotNull String statusCode, @NotNull String sdkVersion) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
    }

    @Override // com.oplus.aiunit.vision.bq9.a
    public void p(@NotNull String dataUid, @NotNull String dataClient, @NotNull String dbUid) {
        Intrinsics.checkNotNullParameter(dataUid, "dataUid");
        Intrinsics.checkNotNullParameter(dataClient, "dataClient");
        Intrinsics.checkNotNullParameter(dbUid, "dbUid");
    }

    @Override // com.oplus.aiunit.vision.bq9
    public boolean q() {
        return xye.f();
    }

    @Override // com.oplus.aiunit.vision.bq9
    @NotNull
    public ExecutorService r(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ExecutorService executorServiceB = iw8.b(tag);
        Intrinsics.checkNotNullExpressionValue(executorServiceB, "getFixedThreadPool(...)");
        return executorServiceB;
    }
}
