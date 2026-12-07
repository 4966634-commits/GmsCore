package com.google.android.libraries.wear.companion.notification.parser;

import android.graphics.Bitmap;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003JO\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lcom/google/android/libraries/wear/companion/notification/parser/Message;", "", "senderName", "", "senderKey", "", "senderAvatar", "Landroid/graphics/Bitmap;", "text", "timestampMillis", "", "image", "Lcom/google/android/libraries/wear/companion/notification/parser/MessageImage;", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/String;Landroid/graphics/Bitmap;Ljava/lang/CharSequence;JLcom/google/android/libraries/wear/companion/notification/parser/MessageImage;)V", "getSenderName", "()Ljava/lang/CharSequence;", "getSenderKey", "()Ljava/lang/String;", "getSenderAvatar", "()Landroid/graphics/Bitmap;", "getText", "getTimestampMillis", "()J", "getImage", "()Lcom/google/android/libraries/wear/companion/notification/parser/MessageImage;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "java.com.google.android.libraries.wear.companion.notification.parser_parser"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Message {

    /* renamed from: zza, reason: from toString */
    private final CharSequence senderName;

    /* renamed from: zzb, reason: from toString */
    private final String senderKey;

    /* renamed from: zzc, reason: from toString */
    private final Bitmap senderAvatar;

    /* renamed from: zzd, reason: from toString */
    private final CharSequence text;

    /* renamed from: zze, reason: from toString */
    private final long timestampMillis;

    /* renamed from: zzf, reason: from toString */
    private final MessageImage image;

    public Message(CharSequence charSequence, String str, Bitmap bitmap, CharSequence charSequence2, long j, MessageImage messageImage) {
        this.senderName = charSequence;
        this.senderKey = str;
        this.senderAvatar = bitmap;
        this.text = charSequence2;
        this.timestampMillis = j;
        this.image = messageImage;
    }

    public static /* synthetic */ Message copy$default(Message message, CharSequence charSequence, String str, Bitmap bitmap, CharSequence charSequence2, long j, MessageImage messageImage, int i, Object obj) {
        if ((i & 1) != 0) {
            charSequence = message.senderName;
        }
        if ((i & 2) != 0) {
            str = message.senderKey;
        }
        if ((i & 4) != 0) {
            bitmap = message.senderAvatar;
        }
        if ((i & 8) != 0) {
            charSequence2 = message.text;
        }
        if ((i & 16) != 0) {
            j = message.timestampMillis;
        }
        if ((i & 32) != 0) {
            messageImage = message.image;
        }
        MessageImage messageImage2 = messageImage;
        long j2 = j;
        return message.copy(charSequence, str, bitmap, charSequence2, j2, messageImage2);
    }

    /* renamed from: component1, reason: from getter */
    public final CharSequence getSenderName() {
        return this.senderName;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSenderKey() {
        return this.senderKey;
    }

    /* renamed from: component3, reason: from getter */
    public final Bitmap getSenderAvatar() {
        return this.senderAvatar;
    }

    /* renamed from: component4, reason: from getter */
    public final CharSequence getText() {
        return this.text;
    }

    /* renamed from: component5, reason: from getter */
    public final long getTimestampMillis() {
        return this.timestampMillis;
    }

    /* renamed from: component6, reason: from getter */
    public final MessageImage getImage() {
        return this.image;
    }

    public final Message copy(CharSequence senderName, String senderKey, Bitmap senderAvatar, CharSequence text, long timestampMillis, MessageImage image) {
        return new Message(senderName, senderKey, senderAvatar, text, timestampMillis, image);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Message)) {
            return false;
        }
        Message message = (Message) other;
        return Intrinsics.areEqual(this.senderName, message.senderName) && Intrinsics.areEqual(this.senderKey, message.senderKey) && Intrinsics.areEqual(this.senderAvatar, message.senderAvatar) && Intrinsics.areEqual(this.text, message.text) && this.timestampMillis == message.timestampMillis && Intrinsics.areEqual(this.image, message.image);
    }

    public final MessageImage getImage() {
        return this.image;
    }

    public final Bitmap getSenderAvatar() {
        return this.senderAvatar;
    }

    public final String getSenderKey() {
        return this.senderKey;
    }

    public final CharSequence getSenderName() {
        return this.senderName;
    }

    public final CharSequence getText() {
        return this.text;
    }

    public final long getTimestampMillis() {
        return this.timestampMillis;
    }

    public int hashCode() {
        CharSequence charSequence = this.senderName;
        int iHashCode = charSequence == null ? 0 : charSequence.hashCode();
        String str = this.senderKey;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        int i = iHashCode * 31;
        Bitmap bitmap = this.senderAvatar;
        int iHashCode3 = (((i + iHashCode2) * 31) + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        CharSequence charSequence2 = this.text;
        int iHashCode4 = (((iHashCode3 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31) + Long.hashCode(this.timestampMillis)) * 31;
        MessageImage messageImage = this.image;
        return iHashCode4 + (messageImage != null ? messageImage.hashCode() : 0);
    }

    public String toString() {
        CharSequence charSequence = this.senderName;
        int length = String.valueOf(charSequence).length();
        String str = this.senderKey;
        int length2 = String.valueOf(str).length();
        Bitmap bitmap = this.senderAvatar;
        int length3 = String.valueOf(bitmap).length();
        CharSequence charSequence2 = this.text;
        int length4 = String.valueOf(charSequence2).length();
        long j = this.timestampMillis;
        int length5 = String.valueOf(j).length();
        MessageImage messageImage = this.image;
        StringBuilder sb = new StringBuilder(length + 31 + length2 + 15 + length3 + 7 + length4 + 18 + length5 + 8 + String.valueOf(messageImage).length() + 1);
        sb.append("Message(senderName=");
        sb.append((Object) charSequence);
        sb.append(", senderKey=");
        sb.append(str);
        sb.append(", senderAvatar=");
        sb.append(bitmap);
        sb.append(", text=");
        sb.append((Object) charSequence2);
        sb.append(", timestampMillis=");
        sb.append(j);
        sb.append(", image=");
        sb.append(messageImage);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ Message(CharSequence charSequence, String str, Bitmap bitmap, CharSequence charSequence2, long j, MessageImage messageImage, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(charSequence, str, (i & 4) != 0 ? null : bitmap, charSequence2, j, (i & 32) != 0 ? null : messageImage);
    }
}
