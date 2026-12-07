package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.provider.MediaStore;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserGoalInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.vision.VideoItem;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.rj8;
import com.oplus.aiunit.vision.zde;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Q\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\r\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004*\u0003\t\u0018\u001c\b\u0007\u0018\u0000 \u00052\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0010R\u0014\u0010&\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b%\u0010!R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0010R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020*0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020*0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010,R#\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*01008\u0006¢\u0006\f\n\u0004\b\u0006\u00102\u001a\u0004\b.\u00103¨\u00065"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoRepository;", "", "<init>", "()V", "", "n", CmcdData.OBJECT_TYPE_MANIFEST, TtmlNode.TAG_P, "o", "com/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoRepository$b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoRepository$b;", "ioScope", "", "", "b", "[Ljava/lang/String;", "mVideoProjection", "c", "mGifProjection", "Landroid/content/ContentResolver;", "d", "Landroid/content/ContentResolver;", "mResolver", "com/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoRepository$d", "e", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoRepository$d;", "mVideoContentObserver", "com/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoRepository$c", "f", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoRepository$c;", "mGifContentObserver", "g", "Ljava/lang/String;", "mVideoSelection", CmcdData.STREAMING_FORMAT_HLS, "mVideoSelectionArgs", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "mGifSelection", "j", "mGifSelectionArgs", "", "Lcom/oplus/aiunit/vision/sho;", "k", "Ljava/util/List;", "mVideoList", CmcdData.STREAM_TYPE_LIVE, "mGifList", "Landroidx/lifecycle/MutableLiveData;", "", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "mVideoListLiveData", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class VideoRepository {
    public static final int o = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final b ioScope = new b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String[] mVideoProjection = {"_id", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "width", "mime_type", "_size", "date_added"};

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String[] mGifProjection = {"_id", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "width", "mime_type", "_size", "date_added"};

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ContentResolver mResolver;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final d mVideoContentObserver;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final c mGifContentObserver;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final String mVideoSelection;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final String[] mVideoSelectionArgs;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String mGifSelection;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String[] mGifSelectionArgs;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final List<VideoItem> mVideoList;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final List<VideoItem> mGifList;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<VideoItem>> mVideoListLiveData;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoRepository$b", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements CoroutineScope {
        @Override // kotlinx.coroutines.CoroutineScope
        public CoroutineContext getCoroutineContext() {
            return EmptyCoroutineContext.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoRepository$c", "Landroid/database/ContentObserver;", "", "selfChange", "", "onChange", "(Z)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends ContentObserver {
        public c() {
            super(null);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange) {
            super.onChange(selfChange);
            VideoRepository.this.o();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoRepository$d", "Landroid/database/ContentObserver;", "", "selfChange", "", "onChange", "(Z)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends ContentObserver {
        public d() {
            super(null);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange) {
            super.onChange(selfChange);
            VideoRepository.this.p();
        }
    }

    public VideoRepository() {
        ContentResolver contentResolver = jf8.a().getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
        this.mResolver = contentResolver;
        d dVar = new d();
        this.mVideoContentObserver = dVar;
        c cVar = new c();
        this.mGifContentObserver = cVar;
        this.mVideoSelection = "duration <= ? and _data like ?";
        this.mVideoSelectionArgs = new String[]{UserGoalInfo.CONSUMPTION_GOAL_DEFAULT, "%.mp4"};
        this.mGifSelection = "mime_type = ?";
        this.mGifSelectionArgs = new String[]{"image/gif"};
        this.mVideoList = new ArrayList();
        this.mGifList = new ArrayList();
        this.mVideoListLiveData = new MutableLiveData<>();
        contentResolver.registerContentObserver(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, dVar);
        contentResolver.registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, cVar);
    }

    @NotNull
    public final MutableLiveData<List<VideoItem>> l() {
        return this.mVideoListLiveData;
    }

    public final void m() {
        this.mResolver.unregisterContentObserver(this.mVideoContentObserver);
        this.mResolver.unregisterContentObserver(this.mGifContentObserver);
    }

    public final void n() {
        p();
        o();
    }

    public final void o() {
        if (zde.j(6, rj8.a[0])) {
            BuildersKt__Builders_commonKt.launch$default(this.ioScope, Dispatchers.getIO(), null, new VideoRepository$scanGifList$1(this, null), 2, null);
        } else {
            hnp.g("VideoRepository", "[scanGifList]--> no storage permission, return");
        }
    }

    public final void p() {
        if (zde.j(6, rj8.b[0])) {
            BuildersKt__Builders_commonKt.launch$default(this.ioScope, Dispatchers.getIO(), null, new VideoRepository$scanVideoList$1(this, null), 2, null);
        } else {
            hnp.g("VideoRepository", "[scanVideoList]--> no storage permission, return");
        }
    }
}
