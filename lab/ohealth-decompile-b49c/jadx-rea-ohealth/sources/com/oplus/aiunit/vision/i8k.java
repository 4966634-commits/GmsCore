package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJC\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/i8k;", "", "<init>", "()V", "", "sportMode", "e", "(I)I", "Landroid/content/Context;", "context", "", "deviceSportName", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;ILjava/lang/String;)Ljava/lang/String;", "mappedLocalName", "customizeFallback", "fitnessFallback", "defaultName", "c", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportDisplayNameResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportDisplayNameResolver.kt\ncom/heytap/sports/cast/data/SportDisplayNameResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,68:1\n1#2:69\n*E\n"})
/* loaded from: classes7.dex */
public final class i8k {

    @NotNull
    public static final i8k a = new i8k();

    public static /* synthetic */ String b(i8k i8kVar, Context context, int i, String str, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str = null;
        }
        return i8kVar.a(context, i, str);
    }

    public static /* synthetic */ String d(i8k i8kVar, int i, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 32) != 0) {
            str5 = "--";
        }
        return i8kVar.c(i, str, str2, str3, str4, str5);
    }

    @NotNull
    public final String a(@NotNull Context context, int sportMode, @Nullable String deviceSportName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Integer numE = fuf.e(sportMode);
        String string = numE != null ? context.getString(numE.intValue()) : null;
        String string2 = context.getString(com.heytap.health.sport.R$string.sport_his_record_title_exclusive_custom_sports);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = context.getString(com.heytap.sports.sportcast.R$string.sport_cast_training_assistant);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return d(this, sportMode, deviceSportName, string, string2, string3, null, 32, null);
    }

    @NotNull
    public final String c(int sportMode, @Nullable String deviceSportName, @Nullable String mappedLocalName, @NotNull String customizeFallback, @NotNull String fitnessFallback, @NotNull String defaultName) {
        Intrinsics.checkNotNullParameter(customizeFallback, "customizeFallback");
        Intrinsics.checkNotNullParameter(fitnessFallback, "fitnessFallback");
        Intrinsics.checkNotNullParameter(defaultName, "defaultName");
        if (!bfk.b(sportMode)) {
            return mappedLocalName == null ? sportMode == 9 ? fitnessFallback : defaultName : mappedLocalName;
        }
        String string = deviceSportName != null ? StringsKt.trim((CharSequence) deviceSportName).toString() : null;
        if (string == null) {
            string = "";
        }
        return string.length() == 0 ? customizeFallback : string;
    }

    public final int e(int sportMode) {
        Integer numD;
        if (sportMode != 9 && (numD = fuf.d(sportMode)) != null) {
            return numD.intValue();
        }
        return fuf.a.a();
    }
}
