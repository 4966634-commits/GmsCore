package com.oplus.aiunit.vision;

import android.net.Uri;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H&¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0019H&¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H&¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0004H&¢\u0006\u0004\b$\u0010\u0018J\u000f\u0010%\u001a\u00020\u0004H&¢\u0006\u0004\b%\u0010\u0018J\u000f\u0010&\u001a\u00020\u0004H&¢\u0006\u0004\b&\u0010\u0018J\u000f\u0010'\u001a\u00020\u0004H&¢\u0006\u0004\b'\u0010\u0018J\u000f\u0010(\u001a\u00020\u0004H&¢\u0006\u0004\b(\u0010\u0018¨\u0006)À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/aio;", "Lcom/oplus/aiunit/vision/zho;", "Landroid/view/ViewGroup;", "parent", "", ExifInterface.LONGITUDE_EAST, "(Landroid/view/ViewGroup;)V", "Landroid/net/Uri;", "uri", "setVideoUri", "(Landroid/net/Uri;)V", "", "widthPx", "heightPx", "j", "(II)V", "Lcom/oplus/aiunit/vision/hpe;", "spec", "setPresentationShape", "(Lcom/oplus/aiunit/vision/hpe;)V", "", "isPlaying", "()Z", "g", "()V", "", "dxNormalized", "dyNormalized", "n", "(FF)V", "scaleFactor", "o", "(F)V", "Lcom/oplus/aiunit/vision/i9n;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/oplus/aiunit/vision/i9n;", "d", "b", "c", "t", CmcdData.STREAMING_FORMAT_SS, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface aio extends zho {
    void E(@NotNull ViewGroup parent);

    void b();

    void c();

    void d();

    @Override // com.oplus.aiunit.vision.zho
    void g();

    boolean isPlaying();

    void j(int widthPx, int heightPx);

    @NotNull
    TextureWindowState m();

    void n(float dxNormalized, float dyNormalized);

    void o(float scaleFactor);

    void s();

    void setPresentationShape(@NotNull PlayerPresentationShapeSpec spec);

    void setVideoUri(@NotNull Uri uri);

    void t();
}
