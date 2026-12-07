package com.oplus.aiunit.vision;

import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.view.Surface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\n \f*\u0004\u0018\u00010\t0\t¢\u0006\u0004\b\r\u0010\u000bJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\r\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0012J\u0015\u0010\u0017\u001a\n \f*\u0004\u0018\u00010\u00160\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001d\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010 R\u0017\u0010&\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b\u000f\u0010#\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/cd9;", "", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "format", "maxImages", "<init>", "(IIII)V", "Landroid/media/Image;", CmcdData.STREAMING_FORMAT_HLS, "()Landroid/media/Image;", "kotlin.jvm.PlatformType", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "b", "()V", "c", "()I", "g", "d", "e", "Landroid/view/Surface;", "f", "()Landroid/view/Surface;", "Landroid/media/ImageReader$OnImageAvailableListener;", "listener", "Landroid/os/Handler;", "handler", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/media/ImageReader$OnImageAvailableListener;Landroid/os/Handler;)V", "", "Ljava/lang/String;", "TAG", "Landroid/media/ImageReader;", "Landroid/media/ImageReader;", "getImageReader", "()Landroid/media/ImageReader;", "imageReader", "lib_zxing_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class cd9 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "ImageReaderWarrper";

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ImageReader imageReader;

    public cd9(int i, int i2, int i3, int i4) {
        ImageReader imageReaderNewInstance = ImageReader.newInstance(i, i2, i3, i4);
        Intrinsics.checkNotNullExpressionValue(imageReaderNewInstance, "newInstance(...)");
        this.imageReader = imageReaderNewInstance;
    }

    public final Image a() {
        return this.imageReader.acquireNextImage();
    }

    public final void b() {
        this.imageReader.close();
    }

    public final int c() {
        return this.imageReader.getHeight();
    }

    public final int d() {
        return this.imageReader.getImageFormat();
    }

    public final int e() {
        return this.imageReader.getMaxImages();
    }

    public final Surface f() {
        return this.imageReader.getSurface();
    }

    public final int g() {
        return this.imageReader.getWidth();
    }

    @Nullable
    public final Image h() {
        Object objInvoke;
        Image imageAcquireNextImage = this.imageReader.acquireNextImage();
        if (imageAcquireNextImage == null) {
            return null;
        }
        while (true) {
            try {
                try {
                    objInvoke = this.imageReader.getClass().getDeclaredMethod("acquireNextImageNoThrowISE", null).invoke(this.imageReader, null);
                } catch (Exception e) {
                    fs2.b(this.TAG, "heytapGetLatestImage error :" + e.getMessage());
                }
                Image image = objInvoke instanceof Image ? (Image) objInvoke : null;
                if (image == null) {
                    return imageAcquireNextImage;
                }
                imageAcquireNextImage.close();
                imageAcquireNextImage = image;
            } catch (Throwable th) {
                imageAcquireNextImage.close();
                throw th;
            }
        }
    }

    public final void i(@Nullable ImageReader.OnImageAvailableListener listener, @Nullable Handler handler) {
        this.imageReader.setOnImageAvailableListener(listener, handler);
    }
}
