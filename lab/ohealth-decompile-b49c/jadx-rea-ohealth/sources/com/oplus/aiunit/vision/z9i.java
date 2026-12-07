package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.mine.sharecode.card.LocalShareTask;
import com.heytap.health.watch.watchface.business.mine.sharecode.card.ShareTaskStage;
import com.heytap.health.watch.watchface.business.mine.sharecode.card.TemplateShareTaskManager;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.bean.ShareCardStatusBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0005\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0003J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000f¢\u0006\u0004\b\u0019\u0010\u0003J\r\u0010\u001a\u001a\u00020\u000f¢\u0006\u0004\b\u001a\u0010\u0003J\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001bH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\"\u0010\u0003R\u0014\u0010$\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#R&\u0010'\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010&R\u0018\u0010)\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010(R\u0016\u0010+\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010*R\u0016\u0010,\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010*R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020.0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010/¨\u00061"}, d2 = {"Lcom/oplus/aiunit/vision/z9i;", "", "<init>", "()V", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/bean/ShareCardStatusBean;", "b", "()Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/bean/ShareCardStatusBean;", "", "d", "()Ljava/lang/String;", "Lcom/oplus/aiunit/vision/z9i$b;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/oplus/aiunit/vision/z9i$b;", "owner", "Lkotlin/Function0;", "", "onChanged", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)V", "k", "(Ljava/lang/Object;)V", "e", "", "c", "()Z", CmcdData.STREAMING_FORMAT_HLS, "g", "Lcom/oplus/aiunit/vision/z9i$a;", "items", "Lcom/oplus/aiunit/vision/afi;", "j", "(Lcom/oplus/aiunit/vision/z9i$a;)Lcom/oplus/aiunit/vision/afi;", CmcdData.STREAM_TYPE_LIVE, "()Lcom/oplus/aiunit/vision/z9i$a;", "f", "Ljava/lang/Object;", "lock", "", "Ljava/util/Map;", "listeners", "Ljava/lang/String;", "latestPreviewPath", "Z", "hostVisible", "hostVisibilityReported", "", "", "Ljava/util/Set;", "completedStatuses", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShareCardStatusManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareCardStatusManager.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareCardStatusManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,172:1\n1#2:173\n1869#3,2:174\n1869#3,2:176\n774#3:178\n865#3,2:179\n1999#3,14:181\n1999#3,14:195\n1869#3,2:209\n1869#3,2:211\n1869#3,2:213\n774#3:215\n865#3,2:216\n1563#3:218\n1634#3,3:219\n774#3:222\n865#3,2:223\n774#3:225\n865#3,2:226\n774#3:228\n865#3,2:229\n774#3:231\n865#3,2:232\n774#3:234\n865#3,2:235\n774#3:237\n865#3,2:238\n774#3:240\n865#3,2:241\n1869#3,2:243\n*S KotlinDebug\n*F\n+ 1 ShareCardStatusManager.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareCardStatusManager\n*L\n73#1:174,2\n74#1:176,2\n79#1:178\n79#1:179,2\n81#1:181,14\n82#1:195,14\n94#1:209,2\n95#1:211,2\n96#1:213,2\n97#1:215\n97#1:216,2\n98#1:218\n98#1:219,3\n98#1:222\n98#1:223,2\n107#1:225\n107#1:226,2\n108#1:228\n108#1:229,2\n115#1:231\n115#1:232,2\n118#1:234\n118#1:235,2\n119#1:237\n119#1:238,2\n122#1:240\n122#1:241,2\n169#1:243,2\n*E\n"})
/* loaded from: classes2.dex */
public final class z9i {

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public static volatile String latestPreviewPath;

    /* renamed from: e, reason: from kotlin metadata */
    public static volatile boolean hostVisible;

    /* renamed from: f, reason: from kotlin metadata */
    public static volatile boolean hostVisibilityReported;

    @NotNull
    public static final z9i a = new z9i();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Object lock = new Object();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Map<Object, Function0<Unit>> listeners = new LinkedHashMap();

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Set<Integer> completedStatuses = SetsKt.setOf((Object[]) new Integer[]{0, 1, 2, 4});
    public static final int h = 8;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0082\b\u0018\u00002\u00020\u0001BM\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u0016\u0010\u0019R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/z9i$a;", "", "", "Lcom/oplus/aiunit/vision/afi;", "snapshots", "active", "failures", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/LocalShareTask;", "localReviewing", "completed", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "e", "()Ljava/util/List;", "b", "c", "d", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.z9i$a, reason: from toString */
    public static final /* data */ class CardItems {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ShareTaskSnapshot> snapshots;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ShareTaskSnapshot> active;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ShareTaskSnapshot> failures;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<LocalShareTask> localReviewing;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<LocalShareTask> completed;

        public CardItems(@NotNull List<ShareTaskSnapshot> snapshots, @NotNull List<ShareTaskSnapshot> active, @NotNull List<ShareTaskSnapshot> failures, @NotNull List<LocalShareTask> localReviewing, @NotNull List<LocalShareTask> completed) {
            Intrinsics.checkNotNullParameter(snapshots, "snapshots");
            Intrinsics.checkNotNullParameter(active, "active");
            Intrinsics.checkNotNullParameter(failures, "failures");
            Intrinsics.checkNotNullParameter(localReviewing, "localReviewing");
            Intrinsics.checkNotNullParameter(completed, "completed");
            this.snapshots = snapshots;
            this.active = active;
            this.failures = failures;
            this.localReviewing = localReviewing;
            this.completed = completed;
        }

        @NotNull
        public final List<ShareTaskSnapshot> a() {
            return this.active;
        }

        @NotNull
        public final List<LocalShareTask> b() {
            return this.completed;
        }

        @NotNull
        public final List<ShareTaskSnapshot> c() {
            return this.failures;
        }

        @NotNull
        public final List<LocalShareTask> d() {
            return this.localReviewing;
        }

        @NotNull
        public final List<ShareTaskSnapshot> e() {
            return this.snapshots;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CardItems)) {
                return false;
            }
            CardItems cardItems = (CardItems) other;
            return Intrinsics.areEqual(this.snapshots, cardItems.snapshots) && Intrinsics.areEqual(this.active, cardItems.active) && Intrinsics.areEqual(this.failures, cardItems.failures) && Intrinsics.areEqual(this.localReviewing, cardItems.localReviewing) && Intrinsics.areEqual(this.completed, cardItems.completed);
        }

        public int hashCode() {
            return (((((((this.snapshots.hashCode() * 31) + this.active.hashCode()) * 31) + this.failures.hashCode()) * 31) + this.localReviewing.hashCode()) * 31) + this.completed.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardItems(snapshots=" + this.snapshots + ", active=" + this.active + ", failures=" + this.failures + ", localReviewing=" + this.localReviewing + ", completed=" + this.completed + ")";
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/z9i$b;", "", "", "", "pendingShareIds", "completedShareIds", "<init>", "(Ljava/util/Set;Ljava/util/Set;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/Set;", "b", "()Ljava/util/Set;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.z9i$b, reason: from toString */
    public static final /* data */ class PendingState {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Set<Long> pendingShareIds;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Set<Long> completedShareIds;

        public PendingState(@NotNull Set<Long> pendingShareIds, @NotNull Set<Long> completedShareIds) {
            Intrinsics.checkNotNullParameter(pendingShareIds, "pendingShareIds");
            Intrinsics.checkNotNullParameter(completedShareIds, "completedShareIds");
            this.pendingShareIds = pendingShareIds;
            this.completedShareIds = completedShareIds;
        }

        @NotNull
        public final Set<Long> a() {
            return this.completedShareIds;
        }

        @NotNull
        public final Set<Long> b() {
            return this.pendingShareIds;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PendingState)) {
                return false;
            }
            PendingState pendingState = (PendingState) other;
            return Intrinsics.areEqual(this.pendingShareIds, pendingState.pendingShareIds) && Intrinsics.areEqual(this.completedShareIds, pendingState.completedShareIds);
        }

        public int hashCode() {
            return (this.pendingShareIds.hashCode() * 31) + this.completedShareIds.hashCode();
        }

        @NotNull
        public String toString() {
            return "PendingState(pendingShareIds=" + this.pendingShareIds + ", completedShareIds=" + this.completedShareIds + ")";
        }
    }

    public static final boolean m(String str, String str2) {
        return str == null || StringsKt.isBlank(str) || str2 == null || StringsKt.isBlank(str2) || Intrinsics.areEqual(str2, str);
    }

    public final void a(@NotNull Object owner, @NotNull Function0<Unit> onChanged) {
        Function0<Unit> function0Put;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(onChanged, "onChanged");
        synchronized (lock) {
            function0Put = listeners.put(owner, onChanged);
        }
        if (function0Put != null && function0Put != onChanged) {
            TemplateShareTaskManager.a.r0(function0Put);
        }
        TemplateShareTaskManager templateShareTaskManager = TemplateShareTaskManager.a;
        templateShareTaskManager.v(onChanged);
        if (hostVisible) {
            templateShareTaskManager.m0("card_show");
        }
    }

    @NotNull
    public final ShareCardStatusBean b() {
        String string;
        String coverUrl;
        CardItems cardItemsL = l();
        List<ShareTaskSnapshot> listA = cardItemsL.a();
        List<ShareTaskSnapshot> listC = cardItemsL.c();
        List<LocalShareTask> listD = cardItemsL.d();
        List<LocalShareTask> listB = cardItemsL.b();
        int size = listA.size() + listD.size();
        int size2 = listC.size() + listB.size();
        ShareTaskSnapshot shareTaskSnapshotJ = j(cardItemsL);
        ShareCardStatusBean shareCardStatusBean = new ShareCardStatusBean();
        shareCardStatusBean.setVisible(size + size2 > 0);
        shareCardStatusBean.setReviewingCount(size);
        shareCardStatusBean.setReviewCompletedCount(size2);
        if (shareTaskSnapshotJ != null) {
            shareCardStatusBean.setReviewingDplink(y9i.a.a(shareTaskSnapshotJ.getShareId(), "share_card"));
        }
        shareCardStatusBean.setShareCodeListDplink(y9i.a.b("share_card"));
        if (shareTaskSnapshotJ == null || (coverUrl = shareTaskSnapshotJ.getCoverUrl()) == null || (string = StringsKt.trim((CharSequence) coverUrl).toString()) == null || !StringsKt.startsWith(string, "https://", true)) {
            string = null;
        }
        if (string == null) {
            string = "";
        }
        shareCardStatusBean.previewUrl = string;
        latestPreviewPath = shareTaskSnapshotJ != null ? shareTaskSnapshotJ.getPreviewPath() : null;
        return shareCardStatusBean;
    }

    public final boolean c() {
        return !hostVisibilityReported || hostVisible;
    }

    @Nullable
    public final String d() {
        return latestPreviewPath;
    }

    public final void e() {
        TemplateShareTaskManager.a.U();
    }

    public final void f() {
        List<Function0> list;
        synchronized (lock) {
            list = CollectionsKt.toList(listeners.values());
        }
        for (Function0 function0 : list) {
            try {
                Result.Companion companion = Result.INSTANCE;
                function0.invoke();
                Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final void g() {
        synchronized (lock) {
            hostVisible = false;
            hostVisibilityReported = true;
            Unit unit = Unit.INSTANCE;
        }
        TemplateShareTaskManager.a.s0(false);
    }

    public final void h() {
        synchronized (lock) {
            hostVisible = true;
            hostVisibilityReported = true;
            Unit unit = Unit.INSTANCE;
        }
        TemplateShareTaskManager templateShareTaskManager = TemplateShareTaskManager.a;
        templateShareTaskManager.s0(true);
        templateShareTaskManager.m0("host_resume");
        templateShareTaskManager.M();
        f();
    }

    @NotNull
    public final PendingState i() {
        CardItems cardItemsL = l();
        Set setCreateSetBuilder = SetsKt.createSetBuilder();
        Iterator<T> it = cardItemsL.a().iterator();
        while (it.hasNext()) {
            setCreateSetBuilder.add(Long.valueOf(((ShareTaskSnapshot) it.next()).getShareId()));
        }
        Iterator<T> it2 = cardItemsL.d().iterator();
        while (it2.hasNext()) {
            setCreateSetBuilder.add(Long.valueOf(((LocalShareTask) it2.next()).getShareId()));
        }
        Iterator<T> it3 = cardItemsL.c().iterator();
        while (it3.hasNext()) {
            setCreateSetBuilder.add(Long.valueOf(((ShareTaskSnapshot) it3.next()).getShareId()));
        }
        Set setBuild = SetsKt.build(setCreateSetBuilder);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setBuild) {
            if (((Number) obj).longValue() > 0) {
                arrayList.add(obj);
            }
        }
        Set set = CollectionsKt.toSet(arrayList);
        List<LocalShareTask> listB = cardItemsL.b();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
        Iterator<T> it4 = listB.iterator();
        while (it4.hasNext()) {
            arrayList2.add(Long.valueOf(((LocalShareTask) it4.next()).getShareId()));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (((Number) obj2).longValue() > 0) {
                arrayList3.add(obj2);
            }
        }
        return new PendingState(set, CollectionsKt.toSet(arrayList3));
    }

    public final ShareTaskSnapshot j(CardItems items) {
        List listEmptyList;
        Object next;
        Set setCreateSetBuilder = SetsKt.createSetBuilder();
        Iterator<T> it = items.a().iterator();
        while (it.hasNext()) {
            setCreateSetBuilder.add(Long.valueOf(((ShareTaskSnapshot) it.next()).getShareId()));
        }
        Iterator<T> it2 = items.d().iterator();
        while (it2.hasNext()) {
            setCreateSetBuilder.add(Long.valueOf(((LocalShareTask) it2.next()).getShareId()));
        }
        Set setBuild = SetsKt.build(setCreateSetBuilder);
        if (setBuild.isEmpty()) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            List<ShareTaskSnapshot> listE = items.e();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listE) {
                if (setBuild.contains(Long.valueOf(((ShareTaskSnapshot) obj).getShareId()))) {
                    arrayList.add(obj);
                }
            }
            listEmptyList = arrayList;
        }
        Iterator it3 = listEmptyList.iterator();
        Object next2 = null;
        if (it3.hasNext()) {
            next = it3.next();
            if (it3.hasNext()) {
                long updateTimemillis = ((ShareTaskSnapshot) next).getUpdateTimemillis();
                do {
                    Object next3 = it3.next();
                    long updateTimemillis2 = ((ShareTaskSnapshot) next3).getUpdateTimemillis();
                    if (updateTimemillis < updateTimemillis2) {
                        next = next3;
                        updateTimemillis = updateTimemillis2;
                    }
                } while (it3.hasNext());
            }
        } else {
            next = null;
        }
        ShareTaskSnapshot shareTaskSnapshot = (ShareTaskSnapshot) next;
        if (shareTaskSnapshot != null) {
            return shareTaskSnapshot;
        }
        Iterator<T> it4 = items.e().iterator();
        if (it4.hasNext()) {
            next2 = it4.next();
            if (it4.hasNext()) {
                long updateTimemillis3 = ((ShareTaskSnapshot) next2).getUpdateTimemillis();
                do {
                    Object next4 = it4.next();
                    long updateTimemillis4 = ((ShareTaskSnapshot) next4).getUpdateTimemillis();
                    if (updateTimemillis3 < updateTimemillis4) {
                        next2 = next4;
                        updateTimemillis3 = updateTimemillis4;
                    }
                } while (it4.hasNext());
            }
        }
        return (ShareTaskSnapshot) next2;
    }

    public final void k(@NotNull Object owner) {
        Function0<Unit> function0Remove;
        Intrinsics.checkNotNullParameter(owner, "owner");
        synchronized (lock) {
            function0Remove = listeners.remove(owner);
        }
        if (function0Remove != null) {
            TemplateShareTaskManager.a.r0(function0Remove);
        }
    }

    public final CardItems l() {
        TemplateShareTaskManager templateShareTaskManager = TemplateShareTaskManager.a;
        templateShareTaskManager.x0();
        String strA = s9i.a.a();
        List<ShareTaskSnapshot> value = templateShareTaskManager.O().getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            if (m(strA, ((ShareTaskSnapshot) obj).getDeviceMac())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (SetsKt.setOf((Object[]) new ShareTaskStage[]{ShareTaskStage.PRESIGNED, ShareTaskStage.UPLOADING, ShareTaskStage.CREATING}).contains(((ShareTaskSnapshot) obj2).getStage())) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : arrayList) {
            ShareTaskSnapshot shareTaskSnapshot = (ShareTaskSnapshot) obj3;
            if (SetsKt.setOf((Object[]) new ShareTaskStage[]{ShareTaskStage.UPLOAD_FAILED, ShareTaskStage.CREATE_FAILED}).contains(shareTaskSnapshot.getStage()) && !shareTaskSnapshot.getViewed()) {
                arrayList3.add(obj3);
            }
        }
        List<LocalShareTask> listT = TemplateShareTaskManager.a.T();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : listT) {
            if (m(strA, ((LocalShareTask) obj4).getDeviceMac())) {
                arrayList4.add(obj4);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj5 : arrayList4) {
            LocalShareTask localShareTask = (LocalShareTask) obj5;
            if (zbi.c(localShareTask.getShareStatus()) && !localShareTask.isExpired()) {
                arrayList5.add(obj5);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj6 : arrayList4) {
            if (((LocalShareTask) obj6).isUnviewedCompleted()) {
                arrayList6.add(obj6);
            }
        }
        return new CardItems(arrayList, arrayList2, arrayList3, arrayList5, arrayList6);
    }
}
