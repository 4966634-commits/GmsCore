package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.sport.services.CourseWatchOverlayLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/d94;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/g94;", "state", "Landroid/os/Bundle;", "b", "(Lcom/oplus/aiunit/vision/g94;)Landroid/os/Bundle;", "bundle", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/os/Bundle;)Lcom/oplus/aiunit/vision/g94;", "sport_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCourseWatchOverlayIpc.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CourseWatchOverlayIpc.kt\ncom/heytap/health/sport/services/CourseWatchOverlayIpc\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,66:1\n1#2:67\n*E\n"})
/* loaded from: classes11.dex */
public final class d94 {

    @NotNull
    public static final d94 a = new d94();

    @NotNull
    public final CourseWatchOverlayUiState a(@Nullable Bundle bundle) {
        Object objM4889constructorimpl;
        if (bundle == null) {
            return new CourseWatchOverlayUiState(null, null, null, null, 0, null, 0.0f, false, null, null, null, null, null, null, false, 32767, null);
        }
        String string = bundle.getString(TtmlNode.TAG_LAYOUT);
        if (string == null) {
            string = "";
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(CourseWatchOverlayLayout.valueOf(string));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        CourseWatchOverlayLayout courseWatchOverlayLayout = CourseWatchOverlayLayout.HEART_ONLY;
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = courseWatchOverlayLayout;
        }
        CourseWatchOverlayLayout courseWatchOverlayLayout2 = (CourseWatchOverlayLayout) objM4889constructorimpl;
        int[] intArray = bundle.getIntArray("zone_colors");
        List<Integer> list = intArray != null ? ArraysKt.toList(intArray) : null;
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        List<Integer> list2 = list;
        String string2 = bundle.getString("hr");
        if (string2 == null) {
            string2 = "";
        }
        if (string2.length() == 0) {
            string2 = "--";
        }
        String string3 = bundle.getString("hr_a11y");
        String str = string3 == null ? "" : string3;
        String string4 = bundle.getString("zone_label");
        String str2 = string4 == null ? "" : string4;
        int i = bundle.getInt("zone_color", -1);
        float f = bundle.getFloat("zone_progress", 0.0f);
        boolean z = bundle.getBoolean("show_tracker", false);
        String string5 = bundle.getString("cal_v");
        if (string5 == null) {
            string5 = "";
        }
        String str3 = string5.length() == 0 ? "--" : string5;
        String string6 = bundle.getString("cal_u");
        String str4 = string6 == null ? "" : string6;
        String string7 = bundle.getString("fat_v");
        if (string7 == null) {
            string7 = "";
        }
        String str5 = string7.length() == 0 ? "--" : string7;
        String string8 = bundle.getString("fat_u");
        String str6 = string8 == null ? "" : string8;
        String string9 = bundle.getString("sugar_v");
        if (string9 == null) {
            string9 = "";
        }
        String str7 = string9.length() == 0 ? "--" : string9;
        String string10 = bundle.getString("sugar_u");
        return new CourseWatchOverlayUiState(courseWatchOverlayLayout2, string2, str, str2, i, list2, f, z, str3, str4, str5, str6, str7, string10 == null ? "" : string10, bundle.getBoolean("connected", true));
    }

    @NotNull
    public final Bundle b(@NotNull CourseWatchOverlayUiState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Bundle bundle = new Bundle();
        bundle.putString(TtmlNode.TAG_LAYOUT, state.getLayout().name());
        bundle.putString("hr", state.getHeartRate());
        bundle.putString("hr_a11y", state.getHeartRateContentDescription());
        bundle.putString("zone_label", state.getZoneLabel());
        bundle.putInt("zone_color", state.getZoneLabelColorArgb());
        bundle.putIntArray("zone_colors", CollectionsKt.toIntArray(state.n()));
        bundle.putFloat("zone_progress", state.getZoneProgress());
        bundle.putBoolean("show_tracker", state.getShowZoneTracker());
        bundle.putString("cal_v", state.getCalorieValue());
        bundle.putString("cal_u", state.getCalorieUnit());
        bundle.putString("fat_v", state.getFatValue());
        bundle.putString("fat_u", state.getFatUnit());
        bundle.putString("sugar_v", state.getSugarValue());
        bundle.putString("sugar_u", state.getSugarUnit());
        bundle.putBoolean("connected", state.getIsWatchConnected());
        return bundle;
    }
}
