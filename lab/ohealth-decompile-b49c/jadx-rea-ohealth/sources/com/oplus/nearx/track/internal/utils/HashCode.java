package com.oplus.nearx.track.internal.utils;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b&\u0018\u0000 \u000e2\u00020\u0001:\u0002\u000f\u0010B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H&¢\u0006\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/oplus/nearx/track/internal/utils/HashCode;", "", "<init>", "()V", "", "asInt", "()I", "", "bArr", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "i2", "", "writeBytesToImpl", "([BII)V", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "IntHashCode", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public abstract class HashCode {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0002\u0018\u0000 \u00122\u00020\u00012\u00020\u0002:\u0001\u0013B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/oplus/nearx/track/internal/utils/HashCode$IntHashCode;", "Lcom/oplus/nearx/track/internal/utils/HashCode;", "Ljava/io/Serializable;", "", "hash", "<init>", "(I)V", "asInt", "()I", "", "dest", TypedValues.CycleType.S_WAVE_OFFSET, "maxLength", "", "writeBytesToImpl", "([BII)V", "I", "getHash", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    public static final class IntHashCode extends HashCode implements Serializable {
        private static final long serialVersionUID = 0;
        private final int hash;

        public IntHashCode(int i) {
            this.hash = i;
        }

        @Override // com.oplus.nearx.track.internal.utils.HashCode
        /* renamed from: asInt, reason: from getter */
        public int getHash() {
            return this.hash;
        }

        public final int getHash() {
            return this.hash;
        }

        @Override // com.oplus.nearx.track.internal.utils.HashCode
        public void writeBytesToImpl(@Nullable byte[] dest, int offset, int maxLength) {
            for (int i = 0; i < maxLength; i++) {
                if (dest != null) {
                    dest[offset + i] = (byte) (this.hash >> (i * 8));
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/nearx/track/internal/utils/HashCode$a;", "", "<init>", "()V", "", "hash", "Lcom/oplus/nearx/track/internal/utils/HashCode;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Lcom/oplus/nearx/track/internal/utils/HashCode;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.oplus.nearx.track.internal.utils.HashCode$a, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final HashCode a(int hash) {
            return new IntHashCode(hash);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: asInt */
    public abstract int getHash();

    public abstract void writeBytesToImpl(@Nullable byte[] bArr, int i, int i2);
}
