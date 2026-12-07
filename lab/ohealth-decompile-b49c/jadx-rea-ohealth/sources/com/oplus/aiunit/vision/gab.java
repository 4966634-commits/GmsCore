package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.RectF;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.dzd;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/gab;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/i9n;", "window", "", "b", "(Lcom/oplus/aiunit/vision/i9n;)Z", "Lcom/oplus/aiunit/vision/dzd$c;", "spec", "", "videoWidth", "videoHeight", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/dzd$c;II)Lcom/oplus/aiunit/vision/i9n;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMaskedSlotOverlayWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaskedSlotOverlayWindow.kt\ncom/heytap/health/video/depth/mask/MaskedSlotOverlayWindow\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,85:1\n1#2:86\n*E\n"})
/* loaded from: classes10.dex */
public final class gab {

    @NotNull
    public static final gab a = new gab();

    /* JADX WARN: Removed duplicated region for block: B:31:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ec A[RETURN] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TextureWindowState a(@NotNull dzd.MaskedSlotVideo spec, int videoWidth, int videoHeight) {
        Integer numValueOf;
        Integer numValueOf2;
        TextureWindowState textureWindowStateA;
        Bitmap backgroundSlotMask;
        Intrinsics.checkNotNullParameter(spec, "spec");
        TextureWindowState textureWindow = spec.getTextureWindow();
        if (textureWindow != null) {
            if (ic4.INSTANCE.b(textureWindow)) {
                textureWindow = null;
            }
            if (textureWindow != null) {
                return textureWindow;
            }
        }
        if ((Math.abs(spec.getContentScale() - 1.0f) > 0.001f || Math.abs(spec.getContentTranslateX()) > 0.001f || Math.abs(spec.getContentTranslateY()) > 0.001f) && videoWidth > 0 && videoHeight > 0) {
            int widthPx = spec.getLayout().getWidthPx();
            int heightPx = spec.getLayout().getHeightPx();
            if (widthPx > 0 && heightPx > 0) {
                int i = widthPx;
                int i2 = heightPx;
                numValueOf = Integer.valueOf(spec.getContentViewWidth());
                if (numValueOf.intValue() <= 0) {
                }
                if (numValueOf == null) {
                }
                numValueOf2 = Integer.valueOf(spec.getContentViewHeight());
                if (numValueOf2.intValue() <= 0) {
                }
                if (numValueOf2 == null) {
                }
                if (spec.getClampPanToMask()) {
                    rj5 rj5Var = rj5.a;
                    textureWindowStateA = rj5Var.a(rj5Var.i(i, i2, videoWidth, videoHeight, spec.getContentScale(), spec.getContentTranslateX(), spec.getContentTranslateY(), iIntValue, iIntValue, rectFD), rectFD, spec.getClampPanToMask());
                    if (ic4.INSTANCE.b(textureWindowStateA)) {
                    }
                }
            } else if (spec.getContentViewWidth() > 0 && spec.getContentViewHeight() > 0) {
                widthPx = spec.getContentViewWidth();
                heightPx = spec.getContentViewHeight();
                int i3 = widthPx;
                int i22 = heightPx;
                numValueOf = Integer.valueOf(spec.getContentViewWidth());
                if (numValueOf.intValue() <= 0) {
                    numValueOf = null;
                }
                int iIntValue = numValueOf == null ? numValueOf.intValue() : i3;
                numValueOf2 = Integer.valueOf(spec.getContentViewHeight());
                if (numValueOf2.intValue() <= 0) {
                    numValueOf2 = null;
                }
                int iIntValue2 = numValueOf2 == null ? numValueOf2.intValue() : i22;
                RectF rectFD = (spec.getClampPanToMask() || (backgroundSlotMask = spec.getBackgroundSlotMask()) == null) ? null : rj5.d(rj5.a, backgroundSlotMask, 0, 0, 6, null);
                rj5 rj5Var2 = rj5.a;
                textureWindowStateA = rj5Var2.a(rj5Var2.i(i3, i22, videoWidth, videoHeight, spec.getContentScale(), spec.getContentTranslateX(), spec.getContentTranslateY(), iIntValue, iIntValue2, rectFD), rectFD, spec.getClampPanToMask());
                if (ic4.INSTANCE.b(textureWindowStateA)) {
                    return textureWindowStateA;
                }
            }
        }
        return null;
    }

    public final boolean b(@Nullable TextureWindowState window) {
        return (window == null || ic4.INSTANCE.b(window)) ? false : true;
    }
}
