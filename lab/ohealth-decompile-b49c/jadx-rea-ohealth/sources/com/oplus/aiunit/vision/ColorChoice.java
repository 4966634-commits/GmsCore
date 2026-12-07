package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\tB\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\n\u001a\u0004\b\t\u0010\bR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\u0010R\u0011\u0010\u0012\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/jf3;", "Lcom/oplus/aiunit/vision/v53;", "", "id", "rawValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getId", "b", "", "c", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "argb", "hex", "d", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.jf3, reason: from toString */
/* loaded from: classes2.dex */
public final class ColorChoice implements v53 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String id;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final Integer argb;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/jf3$a;", "", "<init>", "()V", "", "hex", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Ljava/lang/Integer;", "OPAQUE_ALPHA", "I", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.jf3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @Nullable
        public final Integer a(@Nullable String hex) {
            Object objM4889constructorimpl;
            if (hex == null || StringsKt.isBlank(hex)) {
                return null;
            }
            String strTrimStart = StringsKt.trimStart(hex, '#');
            try {
                Result.Companion companion = Result.INSTANCE;
                int length = strTrimStart.length();
                objM4889constructorimpl = Result.m4889constructorimpl(length != 6 ? length != 8 ? null : Integer.valueOf((int) Long.parseLong(strTrimStart, CharsKt.checkRadix(16))) : Integer.valueOf(((int) Long.parseLong(strTrimStart, CharsKt.checkRadix(16))) | ViewCompat.MEASURED_STATE_MASK));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            return (Integer) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
        }

        public Companion() {
        }
    }

    public ColorChoice(@NotNull String id, @NotNull String rawValue) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(rawValue, "rawValue");
        this.id = id;
        this.rawValue = rawValue;
        this.argb = INSTANCE.a(getRawValue());
    }

    @Override // com.oplus.aiunit.vision.v53
    @NotNull
    /* renamed from: a, reason: from getter */
    public String getRawValue() {
        return this.rawValue;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Integer getArgb() {
        return this.argb;
    }

    @NotNull
    public final String c() {
        return getRawValue();
    }

    @Override // com.oplus.aiunit.vision.v53
    @NotNull
    public String getId() {
        return this.id;
    }

    @NotNull
    public String toString() {
        return "ColorChoice(id=" + getId() + ", hex=" + getRawValue() + ")";
    }
}
