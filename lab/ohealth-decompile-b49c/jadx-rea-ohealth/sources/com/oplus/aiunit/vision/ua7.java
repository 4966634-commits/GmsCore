package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.view.Surface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.depth.GlOverlayVideoKind;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0002\u0012\bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0016R0\u0010\u001b\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00180\u0017j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0018`\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001f\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001e¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/ua7;", "", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/util/Set;", "", "Lcom/oplus/aiunit/vision/ua7$b;", "targets", "", "d", "(Ljava/util/List;)V", "exportMs", "", "b", "(J)Z", "e", "()V", "Landroid/content/Context;", "Ljava/util/LinkedHashMap;", "Lcom/oplus/aiunit/vision/qb3;", "Lkotlin/collections/LinkedHashMap;", "Ljava/util/LinkedHashMap;", "decoders", "c", "Ljava/util/List;", "()Z", "isActive", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExportOverlayCodecFeeder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportOverlayCodecFeeder.kt\ncom/heytap/health/video/depth/ExportOverlayCodecFeeder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1563#2:114\n1634#2,3:115\n1869#2:118\n1870#2:120\n1#3:119\n*S KotlinDebug\n*F\n+ 1 ExportOverlayCodecFeeder.kt\ncom/heytap/health/video/depth/ExportOverlayCodecFeeder\n*L\n68#1:114\n68#1:115,3\n93#1:118\n93#1:120\n*E\n"})
/* loaded from: classes10.dex */
public final class ua7 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context appContext;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final LinkedHashMap<Long, qb3> decoders;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public List<Target> targets;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/ua7$a;", "", "<init>", "()V", "Lcom/heytap/health/video/depth/GlOverlayVideoKind;", "kind", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/video/depth/GlOverlayVideoKind;)Z", "", "TAG", "Ljava/lang/String;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ua7$a, reason: from kotlin metadata */
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.ua7$a$a, reason: collision with other inner class name */
        public static final /* synthetic */ class C0569a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[GlOverlayVideoKind.values().length];
                try {
                    iArr[GlOverlayVideoKind.PLAIN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[GlOverlayVideoKind.SPLIT_PORTRAIT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[GlOverlayVideoKind.MASKED_SLOT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[GlOverlayVideoKind.MASKED_SLOT_OUTLINE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[GlOverlayVideoKind.MASKED_SLOT_SPLIT.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[GlOverlayVideoKind.MASKED_SLOT_SPLIT_OUTLINE.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(@NotNull GlOverlayVideoKind kind) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            switch (C0569a.$EnumSwitchMapping$0[kind.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    return true;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u0019\u001a\u0004\b\u0018\u0010\u001b¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/ua7$b;", "", "", "overlayId", "Landroid/net/Uri;", "uri", "Lcom/heytap/health/video/depth/GlOverlayVideoKind;", "kind", "Landroid/view/Surface;", "surface", "loopDurationUs", "groupDurationUs", "<init>", "(JLandroid/net/Uri;Lcom/heytap/health/video/depth/GlOverlayVideoKind;Landroid/view/Surface;JJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "c", "()J", "b", "Landroid/net/Uri;", "e", "()Landroid/net/Uri;", "Lcom/heytap/health/video/depth/GlOverlayVideoKind;", "getKind", "()Lcom/heytap/health/video/depth/GlOverlayVideoKind;", "d", "Landroid/view/Surface;", "()Landroid/view/Surface;", "f", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ua7$b, reason: from toString */
    public static final /* data */ class Target {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long overlayId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Uri uri;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final GlOverlayVideoKind kind;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Surface surface;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final long loopDurationUs;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final long groupDurationUs;

        public Target(long j, @NotNull Uri uri, @NotNull GlOverlayVideoKind kind, @NotNull Surface surface, long j2, long j3) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(surface, "surface");
            this.overlayId = j;
            this.uri = uri;
            this.kind = kind;
            this.surface = surface;
            this.loopDurationUs = j2;
            this.groupDurationUs = j3;
        }

        /* renamed from: a, reason: from getter */
        public final long getGroupDurationUs() {
            return this.groupDurationUs;
        }

        /* renamed from: b, reason: from getter */
        public final long getLoopDurationUs() {
            return this.loopDurationUs;
        }

        /* renamed from: c, reason: from getter */
        public final long getOverlayId() {
            return this.overlayId;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final Surface getSurface() {
            return this.surface;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final Uri getUri() {
            return this.uri;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Target)) {
                return false;
            }
            Target target = (Target) other;
            return this.overlayId == target.overlayId && Intrinsics.areEqual(this.uri, target.uri) && this.kind == target.kind && Intrinsics.areEqual(this.surface, target.surface) && this.loopDurationUs == target.loopDurationUs && this.groupDurationUs == target.groupDurationUs;
        }

        public int hashCode() {
            return (((((((((Long.hashCode(this.overlayId) * 31) + this.uri.hashCode()) * 31) + this.kind.hashCode()) * 31) + this.surface.hashCode()) * 31) + Long.hashCode(this.loopDurationUs)) * 31) + Long.hashCode(this.groupDurationUs);
        }

        @NotNull
        public String toString() {
            return "Target(overlayId=" + this.overlayId + ", uri=" + this.uri + ", kind=" + this.kind + ", surface=" + this.surface + ", loopDurationUs=" + this.loopDurationUs + ", groupDurationUs=" + this.groupDurationUs + ")";
        }
    }

    public ua7(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.decoders = new LinkedHashMap<>();
        this.targets = CollectionsKt.emptyList();
    }

    @NotNull
    public final Set<Long> a() {
        Set<Long> setKeySet = this.decoders.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        return setKeySet;
    }

    public final boolean b(long exportMs) {
        if (this.decoders.isEmpty()) {
            return false;
        }
        long jCoerceAtLeast = RangesKt.coerceAtLeast(exportMs, 0L) * 1000;
        for (Map.Entry<Long, qb3> entry : this.decoders.entrySet()) {
            long jLongValue = entry.getKey().longValue();
            if (!entry.getValue().d(jCoerceAtLeast)) {
                tho.e("ExportOverlayCodecFeeder", "feed failed overlayId=" + jLongValue + " exportMs=" + exportMs);
                return false;
            }
        }
        return true;
    }

    public final boolean c() {
        return !this.decoders.isEmpty();
    }

    public final void d(@NotNull List<Target> targets) {
        Intrinsics.checkNotNullParameter(targets, "targets");
        e();
        if (targets.isEmpty()) {
            return;
        }
        try {
            for (Target target : targets) {
                qb3 qb3Var = new qb3(target.getSurface(), 0L, 64, 2, null);
                qb3Var.i(this.appContext, target.getUri());
                if (target.getLoopDurationUs() > 0) {
                    qb3Var.o(target.getLoopDurationUs());
                }
                if (target.getGroupDurationUs() > 0) {
                    qb3Var.n(target.getGroupDurationUs());
                }
                this.decoders.put(Long.valueOf(target.getOverlayId()), qb3Var);
            }
            this.targets = targets;
            int size = targets.size();
            List<Target> list = targets;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((Target) it.next()).getOverlayId()));
            }
            tho.d("ExportOverlayCodecFeeder", "prepare overlays=" + size + " ids=" + arrayList);
        } catch (Exception e) {
            e();
            throw e;
        }
    }

    public final void e() {
        Collection<qb3> collectionValues = this.decoders.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (qb3 qb3Var : collectionValues) {
            try {
                Result.Companion companion = Result.INSTANCE;
                qb3Var.l();
                Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
        }
        this.decoders.clear();
        this.targets = CollectionsKt.emptyList();
    }
}
