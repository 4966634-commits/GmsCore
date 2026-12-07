package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.ViewParent;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b`\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0011H&¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u001e\u0010!\u001a\u0004\u0018\u00010\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\u0013\"\u0004\b \u0010\u0016R\u001e\u0010&\u001a\u0004\u0018\u00010\f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006'À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/jm5;", "", "", "x", "y", "Lcom/oplus/aiunit/vision/mm5;", CmcdData.STREAM_TYPE_LIVE, "(FF)Lcom/oplus/aiunit/vision/mm5;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "e", "", "slotId", "", "f", "(J)Z", "Lcom/oplus/aiunit/vision/fm5;", "k", "()Lcom/oplus/aiunit/vision/fm5;", "snapshot", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/fm5;)V", "Landroid/content/Context;", "getHostContext", "()Landroid/content/Context;", "hostContext", "Landroid/view/ViewParent;", "getHostParent", "()Landroid/view/ViewParent;", "hostParent", "getPendingGestureEditSnapshot", "setPendingGestureEditSnapshot", "pendingGestureEditSnapshot", "getSelectedOverlayId", "()Ljava/lang/Long;", "setSelectedOverlayId", "(Ljava/lang/Long;)V", "selectedOverlayId", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface jm5 {
    void a();

    void e();

    boolean f(long slotId);

    @NotNull
    Context getHostContext();

    @Nullable
    ViewParent getHostParent();

    @Nullable
    DepthOverlayEditSnapshot getPendingGestureEditSnapshot();

    @Nullable
    DepthOverlayEditSnapshot k();

    @Nullable
    DepthOverlaySlot l(float x, float y);

    void p(@NotNull DepthOverlayEditSnapshot snapshot);

    void setPendingGestureEditSnapshot(@Nullable DepthOverlayEditSnapshot depthOverlayEditSnapshot);

    void setSelectedOverlayId(@Nullable Long l);
}
