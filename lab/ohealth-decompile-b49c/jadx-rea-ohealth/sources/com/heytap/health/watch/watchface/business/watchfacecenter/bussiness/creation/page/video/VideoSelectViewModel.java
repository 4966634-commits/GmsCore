package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.aiunit.vision.VideoItem;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0011\u0010\u0003R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoSelectViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "Landroidx/lifecycle/LiveData;", "", "Lcom/oplus/aiunit/vision/sho;", TtmlNode.TAG_P, "()Landroidx/lifecycle/LiveData;", "o", "n", "()Lcom/oplus/aiunit/vision/sho;", "", "r", "videoItem", CmcdData.STREAMING_FORMAT_SS, "(Lcom/oplus/aiunit/vision/sho;)V", "onCleared", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoRepository;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoRepository;", "mViewRepository", "j", "Lcom/oplus/aiunit/vision/sho;", "mSelectedVideoItem", "Landroidx/lifecycle/MutableLiveData;", "k", "Landroidx/lifecycle/MutableLiveData;", "mSelectedVideoItemLiveData", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class VideoSelectViewModel extends ViewModel {
    public static final int m = 8;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public VideoItem mSelectedVideoItem;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final VideoRepository mViewRepository = new VideoRepository();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<VideoItem> mSelectedVideoItemLiveData = new MutableLiveData<>();

    @Nullable
    /* renamed from: n, reason: from getter */
    public final VideoItem getMSelectedVideoItem() {
        return this.mSelectedVideoItem;
    }

    @NotNull
    public final LiveData<VideoItem> o() {
        return this.mSelectedVideoItemLiveData;
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        this.mViewRepository.m();
        super.onCleared();
    }

    @NotNull
    public final LiveData<List<VideoItem>> p() {
        return this.mViewRepository.l();
    }

    public final void r() {
        this.mViewRepository.n();
    }

    public final void s(@Nullable VideoItem videoItem) {
        this.mSelectedVideoItem = videoItem;
        this.mSelectedVideoItemLiveData.postValue(videoItem);
    }
}
