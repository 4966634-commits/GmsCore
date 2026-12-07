package com.oplus.aiunit.vision;

import android.widget.FrameLayout;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watch.watchface.business.view.WfPreviewImageView;
import com.heytap.health.watch.watchface.business.view.a;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u0010\u001a\u00020\tH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\tH&¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/l4n;", "", "Lcom/heytap/health/watch/watchface/business/view/a$a;", "b", "()Lcom/heytap/health/watch/watchface/business/view/a$a;", "metrics", "", "v", "(Lcom/heytap/health/watch/watchface/business/view/a$a;)Z", "", "hostWidth", "hostHeight", "", TtmlNode.TAG_P, "(II)V", "r", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "generation", "c", "(I)V", "Lcom/heytap/health/watch/watchface/business/view/WfPreviewImageView;", "D", "()Lcom/heytap/health/watch/watchface/business/view/WfPreviewImageView;", "previewImage", "Landroid/widget/FrameLayout;", "d", "()Landroid/widget/FrameLayout;", "previewHost", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public interface l4n {
    @NotNull
    WfPreviewImageView D();

    int a();

    @NotNull
    a.C0424a b();

    void c(int generation);

    @NotNull
    FrameLayout d();

    void p(int hostWidth, int hostHeight);

    boolean r(@NotNull a.C0424a metrics);

    boolean v(@NotNull a.C0424a metrics);
}
