package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.FontOption;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B]\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u0018\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001c\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u0017R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b!\u0010\u0017R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\"\u001a\u0004\b\u001d\u0010#R\u001c\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0011\u0010(\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010'R\u0011\u0010+\u001a\u00020)8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010*¨\u0006,"}, d2 = {"Lcom/oplus/aiunit/vision/odn;", "Lcom/oplus/aiunit/vision/v53;", "", "id", "rawValue", "relativePath", "type", FontOption.TYPE_FONT, "align", "", "textSize", "Lkotlin/Function0;", "Lcom/oplus/aiunit/vision/com;", "loaderProvider", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/functions/Function0;)V", "Landroid/graphics/Typeface;", "g", "()Landroid/graphics/Typeface;", "Landroid/graphics/Bitmap;", "f", "()Landroid/graphics/Bitmap;", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getId", "b", "c", "d", "getType", "e", "getFont", "getAlign", "I", "()I", CmcdData.STREAMING_FORMAT_HLS, "Lkotlin/jvm/functions/Function0;", "", "()Z", "isFontType", "Landroid/graphics/Paint$Align;", "()Landroid/graphics/Paint$Align;", "paintAlign", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.odn, reason: from toString */
/* loaded from: classes2.dex */
public final class TimeFontChoice implements v53 {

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
    public final String type;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public final String font;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String align;

    /* renamed from: g, reason: from kotlin metadata */
    public final int textSize;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Function0<com> loaderProvider;

    public TimeFontChoice(@NotNull String id, @NotNull String rawValue, @Nullable String str, @NotNull String type, @Nullable String str2, @NotNull String align, int i, @NotNull Function0<com> loaderProvider) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(rawValue, "rawValue");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(align, "align");
        Intrinsics.checkNotNullParameter(loaderProvider, "loaderProvider");
        this.id = id;
        this.rawValue = rawValue;
        this.relativePath = str;
        this.type = type;
        this.font = str2;
        this.align = align;
        this.textSize = i;
        this.loaderProvider = loaderProvider;
    }

    @Override // com.oplus.aiunit.vision.v53
    @NotNull
    /* renamed from: a, reason: from getter */
    public String getRawValue() {
        return this.rawValue;
    }

    @NotNull
    public final Paint.Align b() {
        String str = this.align;
        return Intrinsics.areEqual(str, FontOption.ALIGN_LEFT) ? Paint.Align.LEFT : Intrinsics.areEqual(str, FontOption.ALIGN_RIGHT) ? Paint.Align.RIGHT : Paint.Align.CENTER;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final String getRelativePath() {
        return this.relativePath;
    }

    /* renamed from: d, reason: from getter */
    public final int getTextSize() {
        return this.textSize;
    }

    public final boolean e() {
        return Intrinsics.areEqual(this.type, FontOption.TYPE_FONT);
    }

    @Nullable
    public final Bitmap f() {
        com comVarInvoke = this.loaderProvider.invoke();
        if (comVarInvoke != null) {
            return comVarInvoke.a(getRawValue());
        }
        return null;
    }

    @Nullable
    public final Typeface g() {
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
        return "TimeFontChoice(id=" + getId() + ", value=" + getRawValue() + ")";
    }
}
