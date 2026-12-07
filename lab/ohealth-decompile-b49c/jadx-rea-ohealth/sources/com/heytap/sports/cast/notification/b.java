package com.heytap.sports.cast.notification;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.sports.cast.notification.a;
import com.heytap.sports.cast.notification.f;
import com.oplus.aiunit.vision.WatchSportDisplayData;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.e5k;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i8k;
import com.oplus.aiunit.vision.iwk;
import com.oplus.aiunit.vision.j2k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 /2\u00020\u0001:\u000231B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0011\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0016J'\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u0012J)\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010 \u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010#J\u007f\u0010/\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\r2\b\b\u0002\u0010'\u001a\u00020\u000f2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010)\u001a\u00020\u000f2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010.\u001a\u00020-H\u0003¢\u0006\u0004\b/\u00100R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00107\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u00106R\u0016\u00109\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u00108R\u0014\u0010<\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010;¨\u0006="}, d2 = {"Lcom/heytap/sports/cast/notification/b;", "", "Landroid/content/Context;", "context", "Lcom/heytap/sports/cast/notification/b$b;", "host", "<init>", "(Landroid/content/Context;Lcom/heytap/sports/cast/notification/b$b;)V", "Lcom/oplus/aiunit/vision/o3p;", "data", "", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/o3p;)V", "", "recordId", "", "requestTransientPanelExpand", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/o3p;Ljava/lang/String;Z)V", "e", "(Lcom/oplus/aiunit/vision/o3p;Ljava/lang/String;)V", "c", "()V", "d", "displayData", "k", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "stat", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/o3p;Lcom/heytap/databaseengine/model/TrackMetadataStat;Z)V", "Lcom/heytap/sports/cast/notification/a$a;", "view", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/o3p;Lcom/heytap/sports/cast/notification/a$a;Z)V", "j", "(Lcom/oplus/aiunit/vision/o3p;Lcom/heytap/sports/cast/notification/a$a;)V", "Lcom/heytap/sports/cast/notification/f$c;", TtmlNode.TAG_LAYOUT, "chipText", "attachEndWaitingCard", "endWaitingSubtitle", "attachViewRecordCard", "viewRecordSportName", "viewRecordPrimary", "viewRecordSecondary", "", "notificationId", "f", "(Lcom/oplus/aiunit/vision/o3p;Lcom/heytap/sports/cast/notification/f$c;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "b", "Lcom/heytap/sports/cast/notification/b$b;", "Lio/reactivex/rxjava3/disposables/a;", "Lio/reactivex/rxjava3/disposables/a;", "statRefreshDisposable", "Z", "viewRecordForceNormal", "Lcom/oplus/aiunit/vision/iwk;", "Lcom/oplus/aiunit/vision/iwk;", "viewRecordExpandPolicy", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportEndStateNotificationPoster.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportEndStateNotificationPoster.kt\ncom/heytap/sports/cast/notification/SportEndStateNotificationPoster\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,389:1\n774#2:390\n865#2,2:391\n*S KotlinDebug\n*F\n+ 1 SportEndStateNotificationPoster.kt\ncom/heytap/sports/cast/notification/SportEndStateNotificationPoster\n*L\n307#1:390\n307#1:391,2\n*E\n"})
/* loaded from: classes7.dex */
public final class b {
    public static final int g = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0479b host;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public io.reactivex.rxjava3.disposables.a statRefreshDisposable;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean viewRecordForceNormal;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final iwk viewRecordExpandPolicy;

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0010\u001a\u00020\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\rH&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0016\u0010\u0017JA\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0015H&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0006H&¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H&¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\u0006H&¢\u0006\u0004\b\"\u0010 J\u000f\u0010#\u001a\u00020\u0015H&¢\u0006\u0004\b#\u0010\u0017R\u0014\u0010'\u001a\u00020$8&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0016\u0010+\u001a\u0004\u0018\u00010(8&X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8&X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0014\u00101\u001a\u00020\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0017¨\u00062À\u0006\u0003"}, d2 = {"Lcom/heytap/sports/cast/notification/b$b;", "", "Lcom/oplus/aiunit/vision/o3p;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/oplus/aiunit/vision/o3p;", "data", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/o3p;)V", "Landroid/app/PendingIntent;", com.google.android.gms.common.internal.a.KEY_PENDING_INTENT, CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/app/PendingIntent;)V", "", "entryMode", "recordId", "f", "(Ljava/lang/String;Ljava/lang/String;)Landroid/app/PendingIntent;", "Lcom/heytap/sports/cast/notification/f$a;", TtmlNode.TAG_P, "()Lcom/heytap/sports/cast/notification/f$a;", "", CmcdData.STREAM_TYPE_LIVE, "()Z", "contentTitle", "contentText", "subText", "chipText", "showActions", "o", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/o3p;Z)V", "b", "()V", "k", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "e", "Lcom/heytap/sports/cast/notification/f;", "d", "()Lcom/heytap/sports/cast/notification/f;", "watchLiveNotificationBuilder", "Landroid/app/NotificationManager;", "j", "()Landroid/app/NotificationManager;", "notificationManager", "", "g", "()J", "createdAtMillis", "n", "isCourseProjectionActive", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.notification.b$b, reason: collision with other inner class name */
    public interface InterfaceC0479b {
        static /* synthetic */ PendingIntent c(InterfaceC0479b interfaceC0479b, String str, String str2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createContentPendingIntent");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            return interfaceC0479b.f(str, str2);
        }

        void a();

        void b();

        @NotNull
        f d();

        boolean e();

        @NotNull
        PendingIntent f(@Nullable String entryMode, @Nullable String recordId);

        long g();

        @Nullable
        WatchSportDisplayData h();

        void i(@NotNull WatchSportDisplayData data);

        @Nullable
        NotificationManager j();

        void k();

        boolean l();

        void m(@NotNull PendingIntent pendingIntent);

        boolean n();

        void o(@NotNull String contentTitle, @NotNull String contentText, @Nullable String subText, @NotNull String chipText, @NotNull WatchSportDisplayData data, boolean showActions);

        @NotNull
        f.ActionIntents p();
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSportEndStateNotificationPoster.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportEndStateNotificationPoster.kt\ncom/heytap/sports/cast/notification/SportEndStateNotificationPoster$postViewRecordWhenStatReady$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,389:1\n295#2,2:390\n*S KotlinDebug\n*F\n+ 1 SportEndStateNotificationPoster.kt\ncom/heytap/sports/cast/notification/SportEndStateNotificationPoster$postViewRecordWhenStatReady$1\n*L\n216#1:390,2\n*E\n"})
    public static final class c<T> implements a04 {
        public final /* synthetic */ String j;
        public final /* synthetic */ WatchSportDisplayData k;
        public final /* synthetic */ boolean l;

        public c(String str, WatchSportDisplayData watchSportDisplayData, boolean z) {
            this.j = str;
            this.k = watchSportDisplayData;
            this.l = z;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(List<? extends TrackMetadataStat> list) {
            T next;
            Intrinsics.checkNotNullParameter(list, "list");
            if (b.this.host.e()) {
                f2b.o("SportEndStateNotif", "postViewRecordWhenStatReady skipped: suppressed");
                return;
            }
            String str = this.j;
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = (T) null;
                    break;
                } else {
                    next = it.next();
                    if (Intrinsics.areEqual(((TrackMetadataStat) next).getClientDataId(), str)) {
                        break;
                    }
                }
            }
            TrackMetadataStat trackMetadataStat = next;
            if (trackMetadataStat != null) {
                b.this.h(this.k, trackMetadataStat, this.l);
                return;
            }
            f2b.o("SportEndStateNotif", "postViewRecordWhenStatReady: record not found, id=" + this.j + ", size=" + list.size());
            b.this.h(this.k, null, this.l);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public final /* synthetic */ WatchSportDisplayData j;
        public final /* synthetic */ boolean k;

        public d(WatchSportDisplayData watchSportDisplayData, boolean z) {
            this.j = watchSportDisplayData;
            this.k = z;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            f2b.v("SportEndStateNotif", "postViewRecordWhenStatReady error: " + error.getMessage());
            b.this.h(this.j, null, this.k);
        }
    }

    public b(@NotNull Context context, @NotNull InterfaceC0479b host) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(host, "host");
        this.context = context;
        this.host = host;
        this.viewRecordExpandPolicy = new iwk(null, 1, null);
    }

    public static /* synthetic */ void g(b bVar, WatchSportDisplayData watchSportDisplayData, f.ContentLayout contentLayout, String str, boolean z, String str2, boolean z2, String str3, String str4, String str5, boolean z3, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z = false;
        }
        if ((i2 & 16) != 0) {
            str2 = null;
        }
        if ((i2 & 32) != 0) {
            z2 = false;
        }
        if ((i2 & 64) != 0) {
            str3 = null;
        }
        if ((i2 & 128) != 0) {
            str4 = null;
        }
        if ((i2 & 256) != 0) {
            str5 = null;
        }
        if ((i2 & 512) != 0) {
            z3 = false;
        }
        if ((i2 & 1024) != 0) {
            i = 10087;
        }
        bVar.f(watchSportDisplayData, contentLayout, str, z, str2, z2, str3, str4, str5, z3, i);
    }

    public final void c() {
        d();
        this.viewRecordForceNormal = false;
        this.viewRecordExpandPolicy.c();
    }

    public final void d() {
        io.reactivex.rxjava3.disposables.a aVar = this.statRefreshDisposable;
        if (aVar != null) {
            aVar.dispose();
        }
        this.statRefreshDisposable = null;
    }

    public final void e(@Nullable WatchSportDisplayData data, @NotNull String recordId) {
        WatchSportDisplayData watchSportDisplayDataH;
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        if (this.host.e()) {
            f2b.o("SportEndStateNotif", "downgradeViewRecordToNormal skipped: sport notification suppressed");
            return;
        }
        if (!this.host.l()) {
            f2b.o("SportEndStateNotif", "downgradeViewRecordToNormal: notification permission denied, skip");
            return;
        }
        this.viewRecordForceNormal = true;
        this.viewRecordExpandPolicy.c();
        if (data == null) {
            watchSportDisplayDataH = this.host.h();
            if (watchSportDisplayDataH == null) {
                watchSportDisplayDataH = new WatchSportDisplayData(null, null, 0, null, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, 0, null, false, null, 0, false, false, false, false, false, false, false, false, false, null, false, false, false, 0, 0, 0, 0, null, 0, 0, 0, null, -1, 32767, null);
            }
        } else {
            watchSportDisplayDataH = data;
        }
        this.host.i(watchSportDisplayDataH);
        InterfaceC0479b interfaceC0479b = this.host;
        interfaceC0479b.m(interfaceC0479b.f("end_record_ready", recordId));
        f2b.o("SportEndStateNotif", "downgradeViewRecordToNormal: recordId=" + recordId);
        if (StringsKt.isBlank(recordId)) {
            h(watchSportDisplayDataH, null, false);
        } else {
            k(watchSportDisplayDataH, recordId, false);
        }
    }

    @SuppressLint({"NewApi"})
    public final void f(WatchSportDisplayData displayData, f.ContentLayout layout, String chipText, boolean attachEndWaitingCard, String endWaitingSubtitle, boolean attachViewRecordCard, String viewRecordSportName, String viewRecordPrimary, String viewRecordSecondary, boolean requestTransientPanelExpand, int notificationId) {
        if (this.host.e()) {
            f2b.o("SportEndStateNotif", "postLive skipped: sport notification suppressed");
            return;
        }
        f.ActionIntents actionIntentsP = this.host.p();
        String strA = viewRecordSportName == null ? i8k.a.a(this.context, displayData.getSportMode(), displayData.getDeviceSportName()) : viewRecordSportName;
        Notification notificationJ = this.host.d().j(layout.getContentTitle(), layout.getSubText(), layout.getContentText(), displayData, actionIntentsP, this.host.g(), true);
        if (notificationJ == null) {
            return;
        }
        if (layout.getShowHeaderTime()) {
            notificationJ.when = System.currentTimeMillis();
            notificationJ.extras.putBoolean(NotificationCompat.EXTRA_SHOW_WHEN, true);
        }
        f.d(this.host.d(), notificationJ, false, chipText, 2, null);
        this.host.d().e(notificationJ, displayData, strA, actionIntentsP, true, false, attachEndWaitingCard, attachViewRecordCard, endWaitingSubtitle, viewRecordPrimary, viewRecordSecondary, chipText, this.host.n(), requestTransientPanelExpand);
        NotificationManager notificationManagerJ = this.host.j();
        if (notificationManagerJ != null) {
            notificationManagerJ.notify(notificationId, notificationJ);
        }
        this.host.b();
    }

    public final void h(WatchSportDisplayData displayData, TrackMetadataStat stat, boolean requestTransientPanelExpand) {
        a.ViewRecordContent viewRecordContentF = a.a.f(this.context, displayData, stat);
        if (!this.viewRecordForceNormal && Build.VERSION.SDK_INT >= 36 && e5k.a.a()) {
            i(displayData, viewRecordContentF, this.viewRecordExpandPolicy.d(requestTransientPanelExpand));
        } else {
            this.viewRecordForceNormal = true;
            j(displayData, viewRecordContentF);
        }
    }

    public final void i(WatchSportDisplayData displayData, a.ViewRecordContent view, boolean requestTransientPanelExpand) {
        int i = this.viewRecordExpandPolicy.e() ? 10090 : 10087;
        g(this, displayData, this.host.d().t(view.getSportName(), view.getPrimaryText(), view.getSecondaryText(), true), view.getChipText(), false, null, true, view.getSportName(), view.getPrimaryText(), view.getSecondaryText(), requestTransientPanelExpand, i, 24, null);
        if (i == 10090) {
            this.host.k();
            f2b.o("SportEndStateNotif", "postViewRecordLive: posted id=" + i + " expand=" + requestTransientPanelExpand + ", cleared running id");
        }
    }

    public final void j(WatchSportDisplayData displayData, a.ViewRecordContent view) {
        this.host.a();
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{view.getPrimaryText(), view.getSecondaryText()});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        this.host.o(view.getSportName(), CollectionsKt.joinToString$default(arrayList, "\n", null, null, 0, null, null, 62, null), null, view.getChipText(), displayData, false);
    }

    public final void k(WatchSportDisplayData displayData, String recordId, boolean requestTransientPanelExpand) {
        d();
        try {
            this.statRefreshDisposable = new j2k().a().K0(3L, TimeUnit.SECONDS).b(new c(recordId, displayData, requestTransientPanelExpand), new d(displayData, requestTransientPanelExpand));
        } catch (Exception e) {
            f2b.v("SportEndStateNotif", "postViewRecordWhenStatReady failed: " + e.getMessage());
            h(displayData, null, requestTransientPanelExpand);
        }
    }

    public final void l(@Nullable WatchSportDisplayData data) {
        WatchSportDisplayData watchSportDisplayDataH;
        d();
        this.viewRecordForceNormal = false;
        this.viewRecordExpandPolicy.c();
        if (this.host.e()) {
            f2b.o("SportEndStateNotif", "showEndWaitingNotification skipped: sport notification suppressed");
            return;
        }
        if (!this.host.l()) {
            f2b.o("SportEndStateNotif", "showEndWaitingNotification: notification permission denied, skip");
            return;
        }
        if (data == null) {
            watchSportDisplayDataH = this.host.h();
            if (watchSportDisplayDataH == null) {
                watchSportDisplayDataH = new WatchSportDisplayData(null, null, 0, null, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, 0, null, false, null, 0, false, false, false, false, false, false, false, false, false, null, false, false, false, 0, 0, 0, 0, null, 0, 0, 0, null, -1, 32767, null);
            }
        } else {
            watchSportDisplayDataH = data;
        }
        this.host.i(watchSportDisplayDataH);
        InterfaceC0479b interfaceC0479b = this.host;
        interfaceC0479b.m(InterfaceC0479b.c(interfaceC0479b, "end_waiting", null, 2, null));
        a.WaitingContent waitingContentI = a.a.i(this.context, watchSportDisplayDataH);
        boolean zA = e5k.a.a();
        this.host.a();
        if (Build.VERSION.SDK_INT < 36 || !zA) {
            this.host.o(waitingContentI.getTitleText(), waitingContentI.getSubtitleText(), null, waitingContentI.getChipText(), watchSportDisplayDataH, false);
        } else {
            g(this, watchSportDisplayDataH, this.host.d().s(waitingContentI.getTitleText(), waitingContentI.getSubtitleText(), true), waitingContentI.getChipText(), true, waitingContentI.getSubtitleText(), false, null, null, null, false, 10087, 992, null);
        }
    }

    public final void m(@Nullable WatchSportDisplayData data, @NotNull String recordId, boolean requestTransientPanelExpand) {
        WatchSportDisplayData watchSportDisplayDataH;
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        if (this.host.e()) {
            f2b.o("SportEndStateNotif", "showViewRecordNotification skipped: sport notification suppressed");
            return;
        }
        if (!this.host.l()) {
            f2b.o("SportEndStateNotif", "showViewRecordNotification: notification permission denied, skip");
            return;
        }
        this.viewRecordForceNormal = false;
        this.viewRecordExpandPolicy.c();
        if (data == null) {
            watchSportDisplayDataH = this.host.h();
            if (watchSportDisplayDataH == null) {
                watchSportDisplayDataH = new WatchSportDisplayData(null, null, 0, null, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, 0, null, false, null, 0, false, false, false, false, false, false, false, false, false, null, false, false, false, 0, 0, 0, 0, null, 0, 0, 0, null, -1, 32767, null);
            }
        } else {
            watchSportDisplayDataH = data;
        }
        this.host.i(watchSportDisplayDataH);
        InterfaceC0479b interfaceC0479b = this.host;
        interfaceC0479b.m(interfaceC0479b.f("end_record_ready", recordId));
        if (StringsKt.isBlank(recordId)) {
            h(watchSportDisplayDataH, null, requestTransientPanelExpand);
        } else {
            k(watchSportDisplayDataH, recordId, requestTransientPanelExpand);
        }
    }
}
