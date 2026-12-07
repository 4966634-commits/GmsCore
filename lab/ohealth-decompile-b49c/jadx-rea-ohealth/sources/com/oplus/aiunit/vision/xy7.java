package com.oplus.aiunit.vision;

import android.content.Context;
import android.provider.Settings;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0001\u0018\u0000 )2\u00020\u0001:\u0001\u001eBi\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u001a\u0010\u0007\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u000b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0084\u0001\u0010\u001b\u001a\u00020\f2u\u0010\u001a\u001aq\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010 \u001a\u00020\u0006¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010#R(\u0010\u0007\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010$R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010$R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010$R \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010$¨\u0006*"}, d2 = {"Lcom/oplus/aiunit/vision/xy7;", "", "Landroid/content/Context;", "appContext", "Lkotlin/Function0;", "Lkotlin/Pair;", "", "getDisplaySize", "", "getDensity", "getCastState", "Lkotlin/Function1;", "", "setCastState", "getCurrentDisplayId", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function5;", "Lkotlin/ParameterName;", "name", "prevCastState", "castState", "targetDisplayId", "", "enteredSingleApp", "fromEmptySettings", "onParsed", "b", "(Lkotlin/jvm/functions/Function5;)V", "dataWidthDp", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)F", "operationWidthDp", "c", "(I)Lkotlin/Pair;", "Landroid/content/Context;", "Lkotlin/jvm/functions/Function0;", "d", "e", "Lkotlin/jvm/functions/Function1;", "f", "g", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class xy7 {
    public static final int h = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context appContext;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<Pair<Integer, Integer>> getDisplaySize;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<Float> getDensity;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<Integer> getCastState;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function1<Integer, Unit> setCastState;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function0<Integer> getCurrentDisplayId;

    /* JADX WARN: Multi-variable type inference failed */
    public xy7(@NotNull Context appContext, @NotNull Function0<Pair<Integer, Integer>> getDisplaySize, @NotNull Function0<Float> getDensity, @NotNull Function0<Integer> getCastState, @NotNull Function1<? super Integer, Unit> setCastState, @NotNull Function0<Integer> getCurrentDisplayId) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(getDisplaySize, "getDisplaySize");
        Intrinsics.checkNotNullParameter(getDensity, "getDensity");
        Intrinsics.checkNotNullParameter(getCastState, "getCastState");
        Intrinsics.checkNotNullParameter(setCastState, "setCastState");
        Intrinsics.checkNotNullParameter(getCurrentDisplayId, "getCurrentDisplayId");
        this.appContext = appContext;
        this.getDisplaySize = getDisplaySize;
        this.getDensity = getDensity;
        this.getCastState = getCastState;
        this.setCastState = setCastState;
        this.getCurrentDisplayId = getCurrentDisplayId;
    }

    public final float a(int dataWidthDp) {
        Pair<Integer, Integer> pairInvoke = this.getDisplaySize.invoke();
        if (pairInvoke == null) {
            return 1.5f;
        }
        int iIntValue = pairInvoke.component1().intValue();
        int iIntValue2 = pairInvoke.component2().intValue();
        float fFloatValue = this.getDensity.invoke().floatValue();
        if (fFloatValue <= 0.0f) {
            return 1.5f;
        }
        return (Math.max(iIntValue2 * 1.7777778f, iIntValue) * 0.0953125f) / (dataWidthDp * fFloatValue);
    }

    public final void b(@NotNull Function5<? super Integer, ? super Integer, ? super Integer, ? super Boolean, ? super Boolean, Unit> onParsed) {
        Intrinsics.checkNotNullParameter(onParsed, "onParsed");
        try {
            String string = Settings.Global.getString(this.appContext.getContentResolver(), "cast_business_info");
            if (string == null || string.length() == 0) {
                int iIntValue = this.getCastState.invoke().intValue();
                this.setCastState.invoke(0);
                onParsed.invoke(Integer.valueOf(iIntValue), 0, 0, Boolean.FALSE, Boolean.TRUE);
                return;
            }
            JSONObject jSONObject = new JSONObject(string);
            int iOptInt = jSONObject.optInt("CastState", 0);
            int iIntValue2 = this.getCastState.invoke().intValue();
            this.setCastState.invoke(Integer.valueOf(iOptInt));
            boolean z = iOptInt == 2 && iIntValue2 != 2;
            int iOptInt2 = iOptInt == 2 ? jSONObject.optInt("VirtualDisplayId", 0) : 0;
            qz7.a.f("castSettings changed: prevCastState=" + iIntValue2 + ", castState=" + iOptInt + ", targetDisplayId=" + iOptInt2 + ", currentDisplayId=" + this.getCurrentDisplayId.invoke());
            onParsed.invoke(Integer.valueOf(iIntValue2), Integer.valueOf(iOptInt), Integer.valueOf(iOptInt2), Boolean.valueOf(z), Boolean.FALSE);
        } catch (Exception e) {
            qz7.e(qz7.a, "handleCastSettingsChanged failed: " + e.getMessage(), null, 2, null);
        }
    }

    @NotNull
    public final Pair<Integer, Integer> c(int operationWidthDp) {
        Pair<Integer, Integer> pairInvoke = this.getDisplaySize.invoke();
        if (pairInvoke == null) {
            return TuplesKt.to(0, 0);
        }
        int iIntValue = pairInvoke.component1().intValue();
        float fFloatValue = this.getDensity.invoke().floatValue();
        int i = (int) (24 * fFloatValue);
        return TuplesKt.to(Integer.valueOf((iIntValue - ((int) ((operationWidthDp * a(122)) * fFloatValue))) - i), Integer.valueOf(i));
    }
}
