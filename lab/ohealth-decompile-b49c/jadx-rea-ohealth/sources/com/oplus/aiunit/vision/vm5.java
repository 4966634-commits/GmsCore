package com.oplus.aiunit.vision;

import android.widget.FrameLayout;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.video.depth.SingleVideoDepthCompositeView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001cR\u0014\u0010#\u001a\u00020 8&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006(À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/vm5;", "", "", TtmlNode.TAG_P, "()V", UserInfo.SEX_FEMALE, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "", "getCurrentPositionMs", "()J", "", CmcdData.STREAM_TYPE_LIVE, "()Z", "Lcom/heytap/health/video/depth/SingleVideoDepthCompositeView;", "b", "()Lcom/heytap/health/video/depth/SingleVideoDepthCompositeView;", "glView", "Lcom/oplus/aiunit/vision/mn5;", "g", "()Lcom/oplus/aiunit/vision/mn5;", "stageSession", "Lcom/oplus/aiunit/vision/rn5;", "e", "()Lcom/oplus/aiunit/vision/rn5;", "staticLayer", "Landroid/widget/FrameLayout;", "t", "()Landroid/widget/FrameLayout;", "betweenOverlaysHost", "o", "topOverlaysHost", "Lcom/oplus/aiunit/vision/nm5;", "j", "()Lcom/oplus/aiunit/vision/nm5;", "overlaySlots", "Lcom/oplus/aiunit/vision/yl5;", "q", "()Lcom/oplus/aiunit/vision/yl5;", "glOverlayPublisher", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface vm5 {
    @Nullable
    Object F(@NotNull Continuation<? super Unit> continuation);

    @NotNull
    SingleVideoDepthCompositeView b();

    @NotNull
    rn5 e();

    @NotNull
    mn5 g();

    long getCurrentPositionMs();

    @NotNull
    nm5 j();

    void k();

    boolean l();

    @NotNull
    FrameLayout o();

    void p();

    @NotNull
    yl5 q();

    @NotNull
    FrameLayout t();
}
