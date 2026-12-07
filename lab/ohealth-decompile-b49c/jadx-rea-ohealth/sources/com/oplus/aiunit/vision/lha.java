package com.oplus.aiunit.vision;

import androidx.collection.ArrayMap;
import androidx.collection.ArrayMapKt;
import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\tR\"\u0010\r\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R#\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R#\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00118\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/lha;", "", "<init>", "()V", "", "b", "", "name", "d", "(Ljava/lang/String;)Ljava/lang/String;", "e", "", "Z", "isNeedToJapanese", "()Z", "setNeedToJapanese", "(Z)V", "Landroidx/collection/ArrayMap;", "c", "Landroidx/collection/ArrayMap;", "getAppNames", "()Landroidx/collection/ArrayMap;", "appNames", "getControlNames", "controlNames", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class lha {

    /* renamed from: b, reason: from kotlin metadata */
    public static boolean isNeedToJapanese;

    @NotNull
    public static final lha a = new lha();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final ArrayMap<String, String> appNames = ArrayMapKt.arrayMapOf(TuplesKt.to("Workout", "ワークアウト"), TuplesKt.to("Workout Record", "ワークアウト記録"), TuplesKt.to("Sleep", "睡眠"), TuplesKt.to("Blood Oxygen", "血中酸素レベル"), TuplesKt.to("Heart Rate", "心拍数"), TuplesKt.to("Stress", "ストレス"), TuplesKt.to("Daily Activities", "一日のアクティビティ"), TuplesKt.to("Weather", "天気"), TuplesKt.to("Timer", "タイマー"), TuplesKt.to("Alarm", "アラーム"), TuplesKt.to("Stopwatch", "ストップウォッチ"), TuplesKt.to("Breathing", "呼吸"), TuplesKt.to("Reminder to Hydrate", "水分補給リマインダー"), TuplesKt.to("Music Control", "メディアコントロール"), TuplesKt.to("Flashlight", "フラッシュライト"), TuplesKt.to("Find My Phone", "端末を探す"), TuplesKt.to("Setting", "設定"));

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final ArrayMap<String, String> controlNames = ArrayMapKt.arrayMapOf(TuplesKt.to("Screen Brightness", "画面の明るさ"), TuplesKt.to("Sleep Mode", "スリープモード"), TuplesKt.to("Do Not Disturb", "おやすみモード"), TuplesKt.to("Flashlight", "フラッシュライト"), TuplesKt.to("Find My Phone", "端末を探す"), TuplesKt.to("Setting", "設定"));
    public static final int e = 8;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit c(uv5 applyInfo) {
        boolean z;
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        if (applyInfo.I7()) {
            String language = Locale.getDefault().getLanguage();
            Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = language.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            z = Intrinsics.areEqual(lowerCase, Locale.JAPANESE.getLanguage());
        }
        isNeedToJapanese = z;
        return Unit.INSTANCE;
    }

    public final void b() {
        ur5.d(lo4.managerApi.getCurrentConnectId()).a(new Function1() { // from class: com.oplus.aiunit.vision.kha
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return lha.c((uv5) obj);
            }
        });
    }

    @NotNull
    public final String d(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!isNeedToJapanese) {
            return name;
        }
        String orDefault = appNames.getOrDefault(name, name);
        Intrinsics.checkNotNullExpressionValue(orDefault, "getOrDefault(...)");
        return orDefault;
    }

    @NotNull
    public final String e(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!isNeedToJapanese) {
            return name;
        }
        String orDefault = controlNames.getOrDefault(name, name);
        Intrinsics.checkNotNullExpressionValue(orDefault, "getOrDefault(...)");
        return orDefault;
    }
}
