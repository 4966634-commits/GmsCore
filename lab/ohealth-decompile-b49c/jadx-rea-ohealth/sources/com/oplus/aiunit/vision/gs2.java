package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.OrientationEventListener;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b&\u0018\u0000 \r2\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/gs2;", "Landroid/view/OrientationEventListener;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "orientation", "", "onOrientationChanged", "(I)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lastOrientation", "b", "(II)I", "I", "coui-support-scanview_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes9.dex */
public abstract class gs2 extends OrientationEventListener {

    /* renamed from: a, reason: from kotlin metadata */
    public int lastOrientation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gs2(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.lastOrientation = -1;
    }

    public abstract void a(int orientation);

    public final int b(int orientation, int lastOrientation) {
        if (lastOrientation != -1) {
            int iAbs = Math.abs(orientation - lastOrientation);
            if (RangesKt.coerceAtMost(iAbs, 360 - iAbs) < 65) {
                return lastOrientation;
            }
        }
        return (((orientation + 30) / 90) * 90) % LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE;
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int orientation) {
        int iB;
        if (orientation == -1 || this.lastOrientation == (iB = b(orientation, this.lastOrientation))) {
            return;
        }
        this.lastOrientation = iB;
        a(iB);
    }
}
