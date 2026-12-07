package com.google.android.libraries.wear.companion.notification.parser;

import android.graphics.Bitmap;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/libraries/wear/companion/notification/parser/BigPictureImage;", "", "<init>", "()V", "BitmapImage", "BytesImage", "Lcom/google/android/libraries/wear/companion/notification/parser/BigPictureImage$BitmapImage;", "Lcom/google/android/libraries/wear/companion/notification/parser/BigPictureImage$BytesImage;", "java.com.google.android.libraries.wear.companion.notification.parser_parser"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class BigPictureImage {

    @PublicApi
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/libraries/wear/companion/notification/parser/BigPictureImage$BitmapImage;", "Lcom/google/android/libraries/wear/companion/notification/parser/BigPictureImage;", "bitmap", "Landroid/graphics/Bitmap;", "<init>", "(Landroid/graphics/Bitmap;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "java.com.google.android.libraries.wear.companion.notification.parser_parser"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BitmapImage extends BigPictureImage {
        private final Bitmap zza;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BitmapImage(Bitmap bitmap) {
            super(null);
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.zza = bitmap;
        }

        /* renamed from: getBitmap, reason: from getter */
        public final Bitmap getZza() {
            return this.zza;
        }
    }

    @PublicApi
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/libraries/wear/companion/notification/parser/BigPictureImage$BytesImage;", "Lcom/google/android/libraries/wear/companion/notification/parser/BigPictureImage;", "bytes", "", "<init>", "([B)V", "getBytes", "()[B", "java.com.google.android.libraries.wear.companion.notification.parser_parser"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BytesImage extends BigPictureImage {
        private final byte[] zza;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BytesImage(byte[] bytes) {
            super(null);
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            this.zza = bytes;
        }

        /* renamed from: getBytes, reason: from getter */
        public final byte[] getZza() {
            return this.zza;
        }
    }

    private BigPictureImage() {
        throw null;
    }

    public /* synthetic */ BigPictureImage(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
