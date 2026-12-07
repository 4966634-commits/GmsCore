package com.heytap.health.data_migration.protocol;

import androidx.annotation.Keep;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/data_migration/protocol/Message;", "", "", "type", "value", "<init>", "(ILjava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "I", "getType", "()I", "Ljava/lang/Object;", "getValue", "()Ljava/lang/Object;", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class Message {
    public static final int TYPE_CHECK_STORAGE_SIZE = 6;
    public static final int TYPE_EXCHANGE_MY = 2;
    public static final int TYPE_EXCHANGE_PUBLIC = 3;
    public static final int TYPE_RESULT = 1;
    public static final int TYPE_USER = 5;
    public static final int TYPE_VERSION = 4;
    private final int type;

    @NotNull
    private final Object value;

    public Message(int i, @NotNull Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.type = i;
        this.value = value;
    }

    public final int getType() {
        return this.type;
    }

    @NotNull
    public final Object getValue() {
        return this.value;
    }

    @NotNull
    public String toString() {
        return "Message(type=" + this.type + ", value=" + this.value + ")";
    }
}
