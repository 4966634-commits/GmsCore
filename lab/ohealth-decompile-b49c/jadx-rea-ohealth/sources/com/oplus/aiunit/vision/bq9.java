package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.SleepIndex;
import com.heytap.databaseengineservice.db.table.DBSleepIndex;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u000bJ\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\f\u0010\u0007J\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0005H&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0005H&¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0005H&¢\u0006\u0004\b\u001f\u0010 ¨\u0006!À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/bq9;", "", "Landroid/content/Context;", "c", "()Landroid/content/Context;", "", "f", "()Ljava/lang/String;", "", "q", "()Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "tag", "Ljava/util/concurrent/ExecutorService;", "d", "(Ljava/lang/String;)Ljava/util/concurrent/ExecutorService;", "r", "", "threadCounts", "Ljava/util/concurrent/Executor;", "n", "(Ljava/lang/String;I)Ljava/util/concurrent/Executor;", "", "Lcom/heytap/databaseengineservice/db/table/DBSleepIndex;", "dbSleepIndexList", "Lcom/heytap/databaseengine/model/SleepIndex;", "b", "(Ljava/util/List;)Lcom/heytap/databaseengine/model/SleepIndex;", "reason", "", "j", "(Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface bq9 {

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u001c\bf\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H&¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000e\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\bH&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\bH&¢\u0006\u0004\b\u0015\u0010\u0014JO\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\nH&¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010#\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\bH&¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\bH&¢\u0006\u0004\b%\u0010\u0014¨\u0006&À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/bq9$a;", "", "pageId", "moduleId", "position1", "", "g", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "", "api", "", "uid", "statusCode", "sdkVersion", "o", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "e", "()V", NotificationCompat.CATEGORY_MESSAGE, CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)V", CmcdData.STREAM_TYPE_LIVE, "clientDataId", "deviceUniqueId", "deviceType", "startTimestamp", "endTimestamp", "sportMode", "version", "source", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIII)V", "dataUid", "dataClient", "dbUid", TtmlNode.TAG_P, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "k", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void e();

        void g(@NotNull Object pageId, @NotNull Object moduleId, @NotNull Object position1);

        void h(@NotNull String msg);

        void k(@NotNull String msg);

        void l(@NotNull String msg);

        void m(@NotNull String clientDataId, @NotNull String deviceUniqueId, @NotNull String deviceType, int startTimestamp, int endTimestamp, int sportMode, int version, int source);

        void o(@NotNull String api, int uid, @NotNull String statusCode, @NotNull String sdkVersion);

        void p(@NotNull String dataUid, @NotNull String dataClient, @NotNull String dbUid);
    }

    boolean a();

    @NotNull
    SleepIndex b(@NotNull List<? extends DBSleepIndex> dbSleepIndexList);

    @NotNull
    Context c();

    @NotNull
    ExecutorService d(@NotNull String tag);

    @NotNull
    String f();

    @Nullable
    String i();

    void j(@NotNull String reason);

    @NotNull
    Executor n(@NotNull String tag, int threadCounts);

    boolean q();

    @NotNull
    ExecutorService r(@NotNull String tag);
}
