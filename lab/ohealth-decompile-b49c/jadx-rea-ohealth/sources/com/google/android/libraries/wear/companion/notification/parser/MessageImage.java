package com.google.android.libraries.wear.companion.notification.parser;

import android.graphics.Bitmap;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/notification/parser/MessageImage;", "", "mimeType", "", "<init>", "(Ljava/lang/String;)V", "getMimeType", "()Ljava/lang/String;", "BitmapImage", "BytesImage", "Lcom/google/android/libraries/wear/companion/notification/parser/MessageImage$BitmapImage;", "Lcom/google/android/libraries/wear/companion/notification/parser/MessageImage$BytesImage;", "java.com.google.android.libraries.wear.companion.notification.parser_parser"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class MessageImage {
    private final String zza;

    @PublicApi
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/wear/companion/notification/parser/MessageImage$BitmapImage;", "Lcom/google/android/libraries/wear/companion/notification/parser/MessageImage;", "bitmap", "Landroid/graphics/Bitmap;", "mimeType", "", "<init>", "(Landroid/graphics/Bitmap;Ljava/lang/String;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "java.com.google.android.libraries.wear.companion.notification.parser_parser"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BitmapImage extends MessageImage {
        private final Bitmap zza;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BitmapImage(Bitmap bitmap, String mimeType) {
            super(mimeType, null);
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            this.zza = bitmap;
        }

        /* renamed from: getBitmap, reason: from getter */
        public final Bitmap getZza() {
            return this.zza;
        }
    }

    @PublicApi
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/wear/companion/notification/parser/MessageImage$BytesImage;", "Lcom/google/android/libraries/wear/companion/notification/parser/MessageImage;", "bytes", "", "mimeType", "", "<init>", "([BLjava/lang/String;)V", "getBytes", "()[B", "java.com.google.android.libraries.wear.companion.notification.parser_parser"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BytesImage extends MessageImage {
        private final byte[] zza;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BytesImage(byte[] bytes, String mimeType) {
            super(mimeType, null);
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            this.zza = bytes;
        }

        /* renamed from: getBytes, reason: from getter */
        public final byte[] getZza() {
            return this.zza;
        }
    }

    public /* synthetic */ MessageImage(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this.zza = str;
    }

    /* renamed from: getMimeType, reason: from getter */
    public final String getZza() {
        return this.zza;
    }
}
