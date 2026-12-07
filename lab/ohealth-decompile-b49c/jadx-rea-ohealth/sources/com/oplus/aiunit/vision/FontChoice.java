package com.oplus.aiunit.vision;

import android.graphics.Typeface;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B3\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0010\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0014\u0010\u000fR\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/y38;", "Lcom/oplus/aiunit/vision/v53;", "", "id", "rawValue", "relativePath", "Lkotlin/Function0;", "Lcom/oplus/aiunit/vision/com;", "loaderProvider", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Landroid/graphics/Typeface;", "d", "()Landroid/graphics/Typeface;", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getId", "b", "c", "Lkotlin/jvm/functions/Function0;", "fontFamilyName", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFontChoice.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontChoice.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/palette/FontChoice\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,38:1\n1#2:39\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.y38, reason: from toString */
/* loaded from: classes2.dex */
public final class FontChoice implements v53 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String id;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final String relativePath;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<com> loaderProvider;

    public FontChoice(@NotNull String id, @NotNull String rawValue, @Nullable String str, @NotNull Function0<com> loaderProvider) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(rawValue, "rawValue");
        Intrinsics.checkNotNullParameter(loaderProvider, "loaderProvider");
        this.id = id;
        this.rawValue = rawValue;
        this.relativePath = str;
        this.loaderProvider = loaderProvider;
    }

    @Override // com.oplus.aiunit.vision.v53
    @NotNull
    /* renamed from: a, reason: from getter */
    public String getRawValue() {
        return this.rawValue;
    }

    @Nullable
    public final String b() {
        String rawValue = getRawValue();
        if (StringsKt.isBlank(rawValue)) {
            return null;
        }
        return rawValue;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final String getRelativePath() {
        return this.relativePath;
    }

    @Nullable
    public final Typeface d() {
        com comVarInvoke;
        String str = this.relativePath;
        if (str == null || (comVarInvoke = this.loaderProvider.invoke()) == null) {
            return null;
        }
        return comVarInvoke.b(str);
    }

    @Override // com.oplus.aiunit.vision.v53
    @NotNull
    public String getId() {
        return this.id;
    }

    @NotNull
    public String toString() {
        return "FontChoice(id=" + getId() + ", value=" + getRawValue() + ")";
    }
}
