package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.companion.watchfaces.FavoriteWatchFace;
import com.google.android.libraries.wear.companion.watchfaces.WatchFace;
import com.google.common.base.Optional;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.n4p;
import com.oplus.aiunit.vision.t4p;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0006\b\u0017\u0018\u0000 g2\u00020\u0001:\u0002<hB\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\bJ\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\bJ\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\bJ\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\bJ\u001d\u0010\u0017\u001a\u00020\u00062\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001e\u001a\u00020\u00062\u0012\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u00142\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010 \u001a\u00020\u00062\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b \u0010\u0018J\u001f\u0010$\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u001cH\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010\bJ^\u00101\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\"\u001a\u00020!2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)2#\u0010/\u001a\u001f\u0012\u0013\u0012\u00110'¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020\u0006\u0018\u00010+2\b\b\u0002\u00100\u001a\u00020\nH\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0006H\u0002¢\u0006\u0004\b3\u0010\bJ\u0017\u00106\u001a\u00020'2\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00109\u001a\u000208H\u0016¢\u0006\u0004\b9\u0010:J\u0011\u0010<\u001a\u0004\u0018\u00010;H\u0014¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u001cH\u0016¢\u0006\u0004\b>\u0010?J\u0019\u0010B\u001a\u00020\u00062\b\u0010A\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0004\bB\u0010CJ\u0019\u0010D\u001a\u00020\u00062\b\u0010A\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0004\bD\u0010CJ\u0019\u0010E\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\bE\u0010\u0005J\u0011\u0010G\u001a\u0004\u0018\u00010FH\u0014¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020'H\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020'H\u0016¢\u0006\u0004\bK\u0010JJ\u001d\u0010M\u001a\u00020\u00062\u0006\u0010.\u001a\u00020'2\u0006\u0010L\u001a\u00020'¢\u0006\u0004\bM\u0010NJ!\u0010Q\u001a\u00020\u001c2\u0006\u0010O\u001a\u00020'2\b\u0010P\u001a\u0004\u0018\u00010'H\u0014¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\u0006H\u0016¢\u0006\u0004\bS\u0010\bR\u0018\u0010V\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u001e\u0010X\u001a\n\u0012\u0004\u0012\u000204\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010WR\u0016\u0010[\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR \u0010_\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020'0\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010b\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b`\u0010aR\"\u0010e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010WR\"\u0010f\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020!0\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010^¨\u0006i"}, d2 = {"Lcom/oplus/aiunit/vision/t4p;", "Lcom/oplus/aiunit/vision/bbd;", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "<init>", "(Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)V", "", "s0", "()V", "D0", "", "maxCount", "B0", "(I)V", "w0", "j0", "e0", "h0", "E0", "u0", "", "Lcom/google/android/libraries/wear/companion/watchfaces/FavoriteWatchFace;", "favoriteWatchFaces", "C0", "(Ljava/util/List;)V", "Lcom/oplus/aiunit/vision/ocd;", "Lcom/oplus/aiunit/vision/t4p$b;", "previewSyncList", "", "retry", "n0", "(Ljava/util/List;Z)V", "g0", "Lcom/heytap/health/watch/watchface/datamanager/base/BaseWatchFaceBean;", "watchFaceBean", "isRefreshOnTime", "l0", "(Lcom/heytap/health/watch/watchface/datamanager/base/BaseWatchFaceBean;Z)V", "A0", "", "cachePreviewUrl", "Lcom/oplus/aiunit/vision/rwe;", "previewFileHelper", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "wfUnique", "callback", "timeout", "x0", "(Lcom/heytap/health/watch/watchface/datamanager/base/BaseWatchFaceBean;Ljava/lang/String;Lcom/oplus/aiunit/vision/rwe;Lkotlin/jvm/functions/Function1;I)Lcom/oplus/aiunit/vision/ocd;", "f0", "Lcom/google/android/libraries/wear/companion/watchfaces/WatchFace;", "face", "r0", "(Lcom/google/android/libraries/wear/companion/watchfaces/WatchFace;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/x71;", "j", "()Lcom/oplus/aiunit/vision/x71;", "Lcom/oplus/aiunit/vision/f6;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/f6;", TtmlNode.TAG_P, "()Z", "Lcom/heytap/health/watch/watchface/proto/Proto$WatchFaceMessage;", "message", "y", "(Lcom/heytap/health/watch/watchface/proto/Proto$WatchFaceMessage;)V", "u", "G", "Lcom/oplus/aiunit/vision/sq9;", "c", "()Lcom/oplus/aiunit/vision/sq9;", "p0", "()Ljava/lang/String;", "q0", "versionCode", "m0", "(Ljava/lang/String;Ljava/lang/String;)V", "pkgName", "version", "t0", "(Ljava/lang/String;Ljava/lang/String;)Z", "C", "o", "Lcom/google/android/libraries/wear/companion/watchfaces/FavoriteWatchFace;", "mCurrentWatchFace", "Ljava/util/List;", "mCurrentAvailableWatchFaces", "q", "Z", "mIsPreviewCached", "", "r", "Ljava/util/Map;", "mVersionMap", CmcdData.STREAMING_FORMAT_SS, "Lcom/oplus/aiunit/vision/rwe;", "mPreviewFileHelper", "", "t", "mSyncPreviewObsList", "mSyncPreviewTimeoutList", "v", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWearOs4DataManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WearOs4DataManager.kt\ncom/heytap/health/watch/watchface/datamanager/wearos4/WearOs4DataManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,450:1\n1869#2,2:451\n1869#2,2:453\n1869#2,2:455\n1869#2,2:457\n*S KotlinDebug\n*F\n+ 1 WearOs4DataManager.kt\ncom/heytap/health/watch/watchface/datamanager/wearos4/WearOs4DataManager\n*L\n76#1:451,2\n86#1:453,2\n287#1:455,2\n412#1:457,2\n*E\n"})
/* loaded from: classes2.dex */
public class t4p extends bbd {
    public static final int w = 8;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public FavoriteWatchFace mCurrentWatchFace;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public List<? extends WatchFace> mCurrentAvailableWatchFaces;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean mIsPreviewCached;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Map<String, String> mVersionMap;

    /* renamed from: s, reason: from kotlin metadata */
    public rwe mPreviewFileHelper;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public List<ocd<PreviewLoadedBean>> mSyncPreviewObsList;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public Map<String, BaseWatchFaceBean> mSyncPreviewTimeoutList;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/t4p$b;", "", "Lcom/heytap/health/watch/watchface/datamanager/base/BaseWatchFaceBean;", "watchFaceBean", "", "isRefresh", "", "previewUrl", "<init>", "(Lcom/heytap/health/watch/watchface/datamanager/base/BaseWatchFaceBean;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watch/watchface/datamanager/base/BaseWatchFaceBean;", "b", "()Lcom/heytap/health/watch/watchface/datamanager/base/BaseWatchFaceBean;", "Z", "c", "()Z", "Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.t4p$b, reason: from toString */
    public static final /* data */ class PreviewLoadedBean {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final BaseWatchFaceBean watchFaceBean;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isRefresh;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final String previewUrl;

        public PreviewLoadedBean(@NotNull BaseWatchFaceBean watchFaceBean, boolean z, @Nullable String str) {
            Intrinsics.checkNotNullParameter(watchFaceBean, "watchFaceBean");
            this.watchFaceBean = watchFaceBean;
            this.isRefresh = z;
            this.previewUrl = str;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final String getPreviewUrl() {
            return this.previewUrl;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final BaseWatchFaceBean getWatchFaceBean() {
            return this.watchFaceBean;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getIsRefresh() {
            return this.isRefresh;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PreviewLoadedBean)) {
                return false;
            }
            PreviewLoadedBean previewLoadedBean = (PreviewLoadedBean) other;
            return Intrinsics.areEqual(this.watchFaceBean, previewLoadedBean.watchFaceBean) && this.isRefresh == previewLoadedBean.isRefresh && Intrinsics.areEqual(this.previewUrl, previewLoadedBean.previewUrl);
        }

        public int hashCode() {
            int iHashCode = ((this.watchFaceBean.hashCode() * 31) + Boolean.hashCode(this.isRefresh)) * 31;
            String str = this.previewUrl;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "PreviewLoadedBean(watchFaceBean=" + this.watchFaceBean + ", isRefresh=" + this.isRefresh + ", previewUrl=" + this.previewUrl + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/oplus/aiunit/vision/t4p$c", "Lcom/oplus/aiunit/vision/n4p$b;", "", "Lcom/google/android/libraries/wear/companion/watchfaces/WatchFace;", "watchFaces", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWearOs4DataManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WearOs4DataManager.kt\ncom/heytap/health/watch/watchface/datamanager/wearos4/WearOs4DataManager$addAvailableListener$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,450:1\n1869#2,2:451\n*S KotlinDebug\n*F\n+ 1 WearOs4DataManager.kt\ncom/heytap/health/watch/watchface/datamanager/wearos4/WearOs4DataManager$addAvailableListener$1\n*L\n157#1:451,2\n*E\n"})
    public static final class c implements n4p.b {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.n4p.b
        public void a(List<? extends WatchFace> watchFaces) {
            Intrinsics.checkNotNullParameter(watchFaces, "watchFaces");
            hnp.a("WearOs4DataManager", "onAvailableChanged " + watchFaces);
            t4p.this.mCurrentAvailableWatchFaces = watchFaces;
            Iterator<T> it = watchFaces.iterator();
            while (it.hasNext()) {
                hnp.a("WearOs4DataManager", "onAvailableChanged watchface " + ((WatchFace) it.next()));
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/oplus/aiunit/vision/t4p$d", "Lcom/oplus/aiunit/vision/n4p$c;", "", "Lcom/google/android/libraries/wear/companion/watchfaces/FavoriteWatchFace;", "favoriteWatchFaces", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements n4p.c {
        public final /* synthetic */ add<List<FavoriteWatchFace>> a;

        public d(add<List<FavoriteWatchFace>> addVar) {
            this.a = addVar;
        }

        @Override // com.oplus.aiunit.vision.n4p.c
        public void a(List<? extends FavoriteWatchFace> favoriteWatchFaces) {
            Intrinsics.checkNotNullParameter(favoriteWatchFaces, "favoriteWatchFaces");
            hnp.a("WearOs4DataManager", "ThreadName :" + Thread.currentThread().getName() + " favoriteWatchFaces  " + favoriteWatchFaces + " ");
            if (favoriteWatchFaces.isEmpty()) {
                return;
            }
            this.a.onNext(favoriteWatchFaces);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T> implements a04 {
        public e() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(List<? extends FavoriteWatchFace> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            t4p.this.C0(it);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/aiunit/vision/t4p$f", "Lcom/oplus/aiunit/vision/n4p$a;", "Lcom/google/android/libraries/wear/companion/watchfaces/FavoriteWatchFace;", "favoriteWatchFace", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/google/android/libraries/wear/companion/watchfaces/FavoriteWatchFace;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class f implements n4p.a {
        public final /* synthetic */ add<FavoriteWatchFace> a;

        public f(add<FavoriteWatchFace> addVar) {
            this.a = addVar;
        }

        @Override // com.oplus.aiunit.vision.n4p.a
        public void a(FavoriteWatchFace favoriteWatchFace) {
            Intrinsics.checkNotNullParameter(favoriteWatchFace, "favoriteWatchFace");
            hnp.a("WearOs4DataManager", "onActiveChanged  " + favoriteWatchFace);
            this.a.onNext(favoriteWatchFace);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWearOs4DataManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WearOs4DataManager.kt\ncom/heytap/health/watch/watchface/datamanager/wearos4/WearOs4DataManager$addPresentListener$subscribe$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,450:1\n1869#2,2:451\n*S KotlinDebug\n*F\n+ 1 WearOs4DataManager.kt\ncom/heytap/health/watch/watchface/datamanager/wearos4/WearOs4DataManager$addPresentListener$subscribe$2\n*L\n141#1:451,2\n*E\n"})
    public static final class g<T> implements a04 {
        public g() {
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0072  */
        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void accept(FavoriteWatchFace favorite) {
            boolean z;
            Intrinsics.checkNotNullParameter(favorite, "favorite");
            t4p.this.mCurrentWatchFace = favorite;
            hnp.a("WearOs4DataManager", "addPresentListener mCurrentWatchFace " + t4p.this.mCurrentWatchFace + " mFavorites " + t4p.this.a);
            List<BaseWatchFaceBean> list = t4p.this.a;
            Intrinsics.checkNotNullExpressionValue(list, "access$getMFavorites$p$s-1042360014(...)");
            t4p t4pVar = t4p.this;
            for (BaseWatchFaceBean baseWatchFaceBean : list) {
                if (baseWatchFaceBean.getCompanionWatchFace() != null) {
                    WatchFace companionWatchFace = baseWatchFaceBean.getCompanionWatchFace();
                    Intrinsics.checkNotNullExpressionValue(companionWatchFace, "getCompanionWatchFace(...)");
                    z = TextUtils.equals(t4pVar.r0(companionWatchFace), t4pVar.r0(favorite));
                }
                baseWatchFaceBean.setCurrent(z);
            }
            t4p.this.u0();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWearOs4DataManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WearOs4DataManager.kt\ncom/heytap/health/watch/watchface/datamanager/wearos4/WearOs4DataManager$assemblePreviewsToNotify$subscribe$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,450:1\n13472#2,2:451\n*S KotlinDebug\n*F\n+ 1 WearOs4DataManager.kt\ncom/heytap/health/watch/watchface/datamanager/wearos4/WearOs4DataManager$assemblePreviewsToNotify$subscribe$1\n*L\n242#1:451,2\n*E\n"})
    public static final class h<T, R> implements g98 {
        public h() {
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean apply(Object[] drawables) {
            Intrinsics.checkNotNullParameter(drawables, "drawables");
            t4p t4pVar = t4p.this;
            for (Object obj : drawables) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.heytap.health.watch.watchface.datamanager.wearos4.WearOs4DataManager.PreviewLoadedBean");
                PreviewLoadedBean previewLoadedBean = (PreviewLoadedBean) obj;
                String previewUrl = previewLoadedBean.getPreviewUrl();
                boolean isRefresh = previewLoadedBean.getIsRefresh();
                String wfUnique = previewLoadedBean.getWatchFaceBean().getWfUnique();
                if (previewLoadedBean.getWatchFaceBean().getCompanionWatchFace() instanceof FavoriteWatchFace) {
                    previewLoadedBean.getWatchFaceBean().setCurrent(Intrinsics.areEqual(t4pVar.mCurrentWatchFace, previewLoadedBean.getWatchFaceBean().getCompanionWatchFace()));
                }
                hnp.a("WearOs4DataManager", "update preview " + wfUnique + " isRefresh " + isRefresh + " preview " + previewUrl);
                if (!isRefresh) {
                    t4pVar.mSyncPreviewTimeoutList.put(wfUnique, previewLoadedBean.getWatchFaceBean());
                }
                if (TextUtils.isEmpty(previewUrl)) {
                    hnp.g("WearOs4DataManager", "assemblePreviewsToNotify wfUnique " + wfUnique + " previewUrl is empty.");
                } else {
                    ArrayList arrayList = new ArrayList();
                    Intrinsics.checkNotNull(previewUrl);
                    arrayList.add(previewUrl);
                    previewLoadedBean.getWatchFaceBean().setPreviewUrls(arrayList);
                }
            }
            return Boolean.TRUE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class i<T> implements a04 {
        public final /* synthetic */ boolean j;

        public i(boolean z) {
            this.j = z;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Boolean it) {
            Intrinsics.checkNotNullParameter(it, "it");
            hnp.a("WearOs4DataManager", "updateList  notifyListUpdated");
            t4p.this.mIsPreviewCached = true;
            t4p.this.u0();
            if (this.j) {
                t4p.this.A0();
                return;
            }
            hnp.g("WearOs4DataManager", "assemblePreviewsToNotify not finish mSyncPreviewTimeoutList " + t4p.this.mSyncPreviewTimeoutList);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class j<T> implements a04 {
        public static final j<T> i = new j<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            hnp.g("WearOs4DataManager", "assemblePreviewsToNotify update failed " + it);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class k<T> implements a04 {
        public static final k<T> i = new k<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Boolean it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class l<T> implements a04 {
        public static final l<T> i = new l<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            hnp.g("WearOs4DataManager", "notifyListUpdated error:" + it);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class m<T, R> implements g98 {
        public final /* synthetic */ BaseWatchFaceBean i;
        public final /* synthetic */ Ref.ObjectRef<String> j;

        public m(BaseWatchFaceBean baseWatchFaceBean, Ref.ObjectRef<String> objectRef) {
            this.i = baseWatchFaceBean;
            this.j = objectRef;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final udd<? extends PreviewLoadedBean> apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return ocd.d0(new PreviewLoadedBean(this.i, false, this.j.element));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWearOs4DataManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WearOs4DataManager.kt\ncom/heytap/health/watch/watchface/datamanager/wearos4/WearOs4DataManager$retryTimeoutPreviews$dispose$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,450:1\n126#2:451\n153#2,3:452\n*S KotlinDebug\n*F\n+ 1 WearOs4DataManager.kt\ncom/heytap/health/watch/watchface/datamanager/wearos4/WearOs4DataManager$retryTimeoutPreviews$dispose$1\n*L\n341#1:451\n341#1:452,3\n*E\n"})
    public static final class n<T> implements a04 {
        public n() {
        }

        public static final Unit c(t4p t4pVar, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            t4pVar.mSyncPreviewTimeoutList.remove(it);
            return Unit.INSTANCE;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void accept(Map<String, BaseWatchFaceBean> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            Map map = t4p.this.mSyncPreviewTimeoutList;
            final t4p t4pVar = t4p.this;
            ArrayList arrayList = new ArrayList(map.size());
            Iterator it2 = map.entrySet().iterator();
            while (true) {
                rwe rweVar = null;
                if (!it2.hasNext()) {
                    t4p.o0(t4p.this, arrayList, false, 2, null);
                    return;
                }
                Map.Entry entry = (Map.Entry) it2.next();
                String str = (String) entry.getKey();
                BaseWatchFaceBean baseWatchFaceBean = (BaseWatchFaceBean) entry.getValue();
                rwe rweVar2 = t4pVar.mPreviewFileHelper;
                if (rweVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPreviewFileHelper");
                    rweVar2 = null;
                }
                String strF = rweVar2.f(str);
                rwe rweVar3 = t4pVar.mPreviewFileHelper;
                if (rweVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPreviewFileHelper");
                } else {
                    rweVar = rweVar3;
                }
                arrayList.add(t4pVar.x0(baseWatchFaceBean, strF, rweVar, new Function1() { // from class: com.oplus.aiunit.vision.u4p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return t4p.n.c(t4pVar, (String) obj);
                    }
                }, 5));
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class o<T> implements a04 {
        public o() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(y0p y0pVar) {
            t4p.this.F(y0pVar);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class p<T> implements a04 {
        public static final p<T> i = new p<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            hnp.g("WearOs4DataManager", "[onError] onError " + throwable);
        }
    }

    public t4p(@Nullable Proto.DeviceInfo deviceInfo) {
        super(deviceInfo);
        this.mVersionMap = new LinkedHashMap();
        this.mSyncPreviewObsList = new ArrayList();
        this.mSyncPreviewTimeoutList = new LinkedHashMap();
        this.l = new z4p(this);
        s0();
        w0();
        j0();
        e0();
        h0();
        E0();
    }

    private final void E0() {
        String model = this.c.getModel();
        Intrinsics.checkNotNullExpressionValue(model, "getModel(...)");
        String sku = this.c.getSku();
        Intrinsics.checkNotNullExpressionValue(sku, "getSku(...)");
        Intrinsics.checkNotNullExpressionValue(g().g(model, sku).b(new o(), p.i), "subscribe(...)");
    }

    public static final void i0(add emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        n4p.a.addFavoriteChangedListener(new d(emitter));
    }

    public static final void k0(add emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        n4p.a.addActiveChangedListener(new f(emitter));
    }

    public static /* synthetic */ void o0(t4p t4pVar, List list, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: assemblePreviewsToNotify");
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        t4pVar.n0(list, z);
    }

    public static final void v0(t4p t4pVar, add it) {
        Intrinsics.checkNotNullParameter(it, "it");
        h7l.d(t4pVar.i(), new rh1(-1, 3));
        cxe.e().h();
    }

    public static /* synthetic */ ocd y0(t4p t4pVar, BaseWatchFaceBean baseWatchFaceBean, String str, rwe rweVar, Function1 function1, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestPreviewsObservable");
        }
        if ((i3 & 16) != 0) {
            i2 = 1;
        }
        return t4pVar.x0(baseWatchFaceBean, str, rweVar, function1, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v8, types: [T, java.lang.String] */
    public static final void z0(String str, BaseWatchFaceBean baseWatchFaceBean, Ref.ObjectRef objectRef, t4p t4pVar, rwe rweVar, Function1 function1, add emitter) throws Throwable {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        hnp.a("WearOs4DataManager", "addPreviews subscribe " + str);
        Optional<Drawable> optionalAwaitBlocking = baseWatchFaceBean.getCompanionWatchFace().getRecyclablePreview().get().awaitBlocking();
        if (optionalAwaitBlocking.isPresent()) {
            objectRef.element = t4pVar.d.S() + "/" + str + "_" + System.currentTimeMillis() + ".png";
            Intrinsics.checkNotNull(str);
            rweVar.g(str);
            Bitmap bitmapP = in1.p(optionalAwaitBlocking.get());
            in1.K(bitmapP, (String) objectRef.element);
            T t = objectRef.element;
            Intrinsics.checkNotNull(t);
            rweVar.i(str, (String) t);
            if (bitmapP != null && !bitmapP.isRecycled()) {
                bitmapP.recycle();
            }
            if (function1 != null) {
                function1.invoke(str);
            }
            emitter.onNext(new PreviewLoadedBean(baseWatchFaceBean, true, (String) objectRef.element));
        } else {
            hnp.a("WearOs4DataManager", "addPreviews subscribe " + baseWatchFaceBean.getWfUnique() + " cache path " + objectRef.element);
            emitter.onNext(new PreviewLoadedBean(baseWatchFaceBean, false, (String) objectRef.element));
        }
        emitter.onComplete();
    }

    public final void A0() {
        if (this.mSyncPreviewTimeoutList.isEmpty()) {
            return;
        }
        Intrinsics.checkNotNullExpressionValue(ocd.d0(this.mSyncPreviewTimeoutList).s(30000L, TimeUnit.SECONDS).D0(mqh.d()).h0(mqh.d()).d(new n()), "subscribe(...)");
    }

    public final void B0(int maxCount) {
        this.b.setAlbumWfUnique(p0());
        this.b.setMaxCount(maxCount);
        this.b.setVideoWfUnique(q0());
    }

    @Override // com.oplus.aiunit.vision.u51
    public void C() {
        n4p.a.p();
    }

    public final void C0(List<? extends FavoriteWatchFace> favoriteWatchFaces) {
        if (favoriteWatchFaces.isEmpty()) {
            return;
        }
        this.a.clear();
        this.mSyncPreviewObsList.clear();
        this.mSyncPreviewTimeoutList.clear();
        g0(favoriteWatchFaces);
        f0();
        n0(this.mSyncPreviewObsList, true);
    }

    public final void D0() {
        List<BaseWatchFaceBean> mFavorites = this.a;
        Intrinsics.checkNotNullExpressionValue(mFavorites, "mFavorites");
        for (BaseWatchFaceBean baseWatchFaceBean : mFavorites) {
            String str = this.mVersionMap.get(baseWatchFaceBean.getWfUnique());
            baseWatchFaceBean.setWfVersion(str);
            if (str != null && str.length() != 0) {
                baseWatchFaceBean.setLowPower(true);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.u51
    public void G(@Nullable Proto.DeviceInfo deviceInfo) {
        super.G(deviceInfo);
        hnp.a("WearOs4DataManager", "updateDeviceInfo  notifyListUpdated");
        w0();
        u0();
    }

    @Override // com.oplus.aiunit.vision.bbd, com.oplus.aiunit.vision.t0e, com.oplus.aiunit.vision.u51
    @Nullable
    public f6 a() {
        return new o4p();
    }

    @Override // com.oplus.aiunit.vision.bbd, com.oplus.aiunit.vision.t0e, com.oplus.aiunit.vision.u51
    @Nullable
    public sq9 c() {
        return new w4p(new x0p(this));
    }

    public final void e0() {
        n4p.a.addAvailableChangedListener(new c());
    }

    public final void f0() {
        List<? extends WatchFace> list = this.mCurrentAvailableWatchFaces;
        if (list != null) {
            for (WatchFace watchFace : list) {
                BaseWatchFaceBean baseWatchFaceBean = new BaseWatchFaceBean();
                String strR0 = r0(watchFace);
                baseWatchFaceBean.setWfUnique(strR0);
                if (!this.a.contains(baseWatchFaceBean)) {
                    baseWatchFaceBean.setWfName(watchFace.getDisplayName());
                    String str = this.mVersionMap.get(strR0);
                    baseWatchFaceBean.setWfVersion(str == null ? "0" : str);
                    baseWatchFaceBean.setLowPower(t0(watchFace.getPackageName(), str));
                    baseWatchFaceBean.setCurrent(false);
                    baseWatchFaceBean.setCanEdit(false);
                    baseWatchFaceBean.setUniversal(false);
                    baseWatchFaceBean.setPreviewUrls(new ArrayList());
                    baseWatchFaceBean.setCompanionWatchFace(watchFace);
                    this.a.add(baseWatchFaceBean);
                    l0(baseWatchFaceBean, false);
                }
            }
        }
    }

    public final void g0(List<? extends FavoriteWatchFace> favoriteWatchFaces) {
        for (FavoriteWatchFace favoriteWatchFace : favoriteWatchFaces) {
            boolean zAreEqual = Intrinsics.areEqual(this.mCurrentWatchFace, favoriteWatchFace);
            BaseWatchFaceBean baseWatchFaceBean = new BaseWatchFaceBean();
            baseWatchFaceBean.setWfName(favoriteWatchFace.getDisplayName());
            String strR0 = r0(favoriteWatchFace);
            String str = this.mVersionMap.get(strR0);
            baseWatchFaceBean.setWfVersion(str == null ? "0" : str);
            baseWatchFaceBean.setLowPower(t0(favoriteWatchFace.getPackageName(), str));
            baseWatchFaceBean.setWfUnique(strR0);
            baseWatchFaceBean.setCurrent(zAreEqual);
            baseWatchFaceBean.setCanEdit(favoriteWatchFace.getSupportsBuiltInEditor() || favoriteWatchFace.getThirdPartyWatchFaceConfigModel().isSupportedByWatchFace());
            baseWatchFaceBean.setUniversal(true);
            baseWatchFaceBean.setPreviewUrls(new ArrayList());
            baseWatchFaceBean.setCompanionWatchFace(favoriteWatchFace);
            hnp.a("WearOs4DataManager", "addFavoriteWfs  isCurrent " + baseWatchFaceBean.isCurrent() + " mCurrentWatchFace " + baseWatchFaceBean.getWfUnique() + " favoriteWatchFace " + favoriteWatchFace);
            this.a.add(baseWatchFaceBean);
            l0(baseWatchFaceBean, true);
        }
    }

    public final void h0() {
        Intrinsics.checkNotNullExpressionValue(ocd.q(new odd() { // from class: com.oplus.aiunit.vision.r4p
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                t4p.i0(addVar);
            }
        }).J0(2L, TimeUnit.SECONDS, true).h0(mqh.d()).d(new e()), "subscribe(...)");
    }

    @Override // com.oplus.aiunit.vision.u51
    @NotNull
    public x71 j() {
        return new y4p();
    }

    public final void j0() {
        Intrinsics.checkNotNullExpressionValue(ocd.q(new odd() { // from class: com.oplus.aiunit.vision.s4p
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                t4p.k0(addVar);
            }
        }).D0(mqh.f()).h0(mqh.f()).d(new g()), "subscribe(...)");
    }

    public final void l0(BaseWatchFaceBean watchFaceBean, boolean isRefreshOnTime) {
        String wfUnique = watchFaceBean.getWfUnique();
        hnp.a("WearOs4DataManager", "addPreviews  " + wfUnique + " isRefreshOnTime " + isRefreshOnTime);
        rwe rweVar = this.mPreviewFileHelper;
        rwe rweVar2 = null;
        if (rweVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPreviewFileHelper");
            rweVar = null;
        }
        String wfUnique2 = watchFaceBean.getWfUnique();
        Intrinsics.checkNotNullExpressionValue(wfUnique2, "getWfUnique(...)");
        String strF = rweVar.f(wfUnique2);
        if (!isRefreshOnTime && strF != null && new File(strF).exists()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(strF);
            watchFaceBean.setPreviewUrls(arrayList);
            return;
        }
        hnp.a("WearOs4DataManager", "addPreviews add Observable " + wfUnique);
        List<ocd<PreviewLoadedBean>> list = this.mSyncPreviewObsList;
        rwe rweVar3 = this.mPreviewFileHelper;
        if (rweVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPreviewFileHelper");
        } else {
            rweVar2 = rweVar3;
        }
        list.add(y0(this, watchFaceBean, strF, rweVar2, null, 0, 16, null));
    }

    public final void m0(@NotNull String wfUnique, @NotNull String versionCode) {
        Intrinsics.checkNotNullParameter(wfUnique, "wfUnique");
        Intrinsics.checkNotNullParameter(versionCode, "versionCode");
        this.mVersionMap.put(wfUnique, versionCode);
    }

    public final void n0(List<? extends ocd<PreviewLoadedBean>> previewSyncList, boolean retry) {
        hnp.g("WearOs4DataManager", "assemblePreviewsToNotify mPreviewObsList " + previewSyncList);
        Intrinsics.checkNotNullExpressionValue(ocd.c1(previewSyncList, new h()).D0(mqh.f()).h0(mqh.d()).b(new i(retry), j.i), "subscribe(...)");
    }

    @Override // com.oplus.aiunit.vision.bbd, com.oplus.aiunit.vision.t0e, com.oplus.aiunit.vision.u51
    public boolean p() {
        return false;
    }

    @NotNull
    public String p0() {
        return "1078a089f16ea3529ab277c30a47ccf7";
    }

    @NotNull
    public String q0() {
        return "8aef44d8d28a569aa1d4ea90f5c5f6f0";
    }

    public final String r0(WatchFace face) {
        return d4e.INSTANCE.c(face);
    }

    public final void s0() {
        String strS = this.d.S();
        Intrinsics.checkNotNullExpressionValue(strS, "getWatchPreviewsDir(...)");
        rwe rweVar = new rwe(strS);
        rweVar.c();
        this.mPreviewFileHelper = rweVar;
    }

    public boolean t0(@NotNull String pkgName, @Nullable String version) {
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        return version != null;
    }

    @Override // com.oplus.aiunit.vision.t0e, com.oplus.aiunit.vision.u51
    public void u(@Nullable Proto.WatchFaceMessage message) {
    }

    public final void u0() {
        hnp.a("WearOs4DataManager", "notifyListUpdated  mIsPreviewCached " + this.mIsPreviewCached);
        if (this.mIsPreviewCached) {
            if (this.mCurrentWatchFace == null) {
                hnp.a("WearOs4DataManager", "notifyListUpdated  mCurrentWatchFace is null,and not notify.");
            } else {
                Intrinsics.checkNotNullExpressionValue(ocd.q(new odd() { // from class: com.oplus.aiunit.vision.q4p
                    @Override // com.oplus.aiunit.vision.odd
                    public final void a(add addVar) {
                        t4p.v0(this.a, addVar);
                    }
                }).D0(mqh.f()).h0(mqh.d()).b(k.i, l.i), "subscribe(...)");
            }
        }
    }

    public final void w0() {
        n4p n4pVar = n4p.a;
        String strI = i();
        Intrinsics.checkNotNullExpressionValue(strI, "getDeviceMac(...)");
        n4pVar.E(strI);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ocd<PreviewLoadedBean> x0(final BaseWatchFaceBean watchFaceBean, String cachePreviewUrl, final rwe previewFileHelper, final Function1<? super String, Unit> callback, int timeout) {
        final String wfUnique = watchFaceBean.getWfUnique();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = cachePreviewUrl;
        ocd<PreviewLoadedBean> ocdVarD0 = ocd.q(new odd() { // from class: com.oplus.aiunit.vision.p4p
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                t4p.z0(wfUnique, watchFaceBean, objectRef, this, previewFileHelper, callback, addVar);
            }
        }).K0(timeout, TimeUnit.SECONDS).m0(new m(watchFaceBean, objectRef)).D0(mqh.d());
        Intrinsics.checkNotNullExpressionValue(ocdVarD0, "subscribeOn(...)");
        return ocdVarD0;
    }

    @Override // com.oplus.aiunit.vision.bbd, com.oplus.aiunit.vision.t0e, com.oplus.aiunit.vision.u51
    public void y(@Nullable Proto.WatchFaceMessage message) {
        hnp.a("WearOs4DataManager", "onGetSyncMsg ... ");
        Intrinsics.checkNotNull(message);
        Proto.SyncEventMessage syncEventMsg = message.getEnhanceBody().getSyncEventMsg();
        B0(syncEventMsg.getMaxCount());
        List<Proto.WfEntity> watchFacesList = syncEventMsg.getWatchFacesList();
        Intrinsics.checkNotNullExpressionValue(watchFacesList, "getWatchFacesList(...)");
        for (Proto.WfEntity wfEntity : watchFacesList) {
            this.mVersionMap.put(wfEntity.getWfUnique(), wfEntity.getWfVersion());
        }
        D0();
    }
}
