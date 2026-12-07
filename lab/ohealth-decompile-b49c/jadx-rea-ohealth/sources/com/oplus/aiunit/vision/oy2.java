package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J3\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00042\u0012\u0010\u0017\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0016\"\u00020\u0001H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001d\u001a\u00020\b8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0013\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/oy2;", "", "<init>", "()V", "", "int", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Integer;)I", "", "str", "", "revert", "", "e", "(Ljava/lang/String;Z)Ljava/util/List;", "Landroid/content/Context;", "context", "itemsStr", "disableEcg", "b", "(Landroid/content/Context;Ljava/lang/String;ZZ)Ljava/lang/String;", "resId", "", "formatArgs", "c", "(Landroid/content/Context;I[Ljava/lang/Object;)Ljava/lang/String;", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "TAG", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardiovascularDataUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardiovascularDataUtil.kt\ncom/heytap/health/cardiovascular/util/CardiovascularDataUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,157:1\n1617#2,9:158\n1869#2:167\n1870#2:169\n1626#2:170\n774#2:171\n865#2,2:172\n1617#2,9:174\n1869#2:183\n1870#2:185\n1626#2:186\n1#3:168\n1#3:184\n37#4:187\n36#4,3:188\n*S KotlinDebug\n*F\n+ 1 CardiovascularDataUtil.kt\ncom/heytap/health/cardiovascular/util/CardiovascularDataUtil\n*L\n85#1:158,9\n85#1:167\n85#1:169\n85#1:170\n88#1:171\n88#1:172,2\n134#1:174,9\n134#1:183\n134#1:185\n134#1:186\n85#1:168\n134#1:184\n138#1:187\n138#1:188,3\n*E\n"})
/* loaded from: classes8.dex */
public final class oy2 {

    @NotNull
    public static final oy2 a = new oy2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String TAG = "CardiovascularDataUtil";

    public static /* synthetic */ List f(oy2 oy2Var, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return oy2Var.e(str, z);
    }

    public final int a(@Nullable Integer num) {
        return (num != null && num.intValue() == 0) ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_ecg_arr_nml : (num != null && num.intValue() == 1) ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_ecg_arr_af : (num != null && num.intValue() == 2) ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_ecg_arr_fre_pvc : (num != null && num.intValue() == 3) ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_ecg_arr_fre_pac : (num != null && num.intValue() == 4) ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_ecg_arr_hr_extra_low : (num != null && num.intValue() == 5) ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_ecg_arr_hr_low : (num != null && num.intValue() == 6) ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_ecg_arr_hr_high : (num != null && num.intValue() == 7) ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_ecg_arr_hr_extra_high : (num != null && num.intValue() == 8) ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_ecg_arr_inconclusive : (num != null && num.intValue() == 9) ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_ecg_arr_nosie : (num != null && num.intValue() == 10) ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_ecg_arr_weak_signal : com.heytap.health.cardiovascular.R$string.health_cardiovascular_heart_valid;
    }

    @NotNull
    public final String b(@NotNull Context context, @NotNull String itemsStr, boolean disableEcg, boolean revert) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemsStr, "itemsStr");
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to(5, Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_blood_oxygen_title)), TuplesKt.to(6, Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_hrv_title)), TuplesKt.to(3, Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_vascular_title)), TuplesKt.to(4, Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_heart_rate_title)), TuplesKt.to(2, Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_ecg_title)));
        if (disableEcg) {
            mapMutableMapOf.remove(2);
        }
        List<Integer> listE = e(itemsStr, revert);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listE.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) mapMutableMapOf.get(Integer.valueOf(((Number) it.next()).intValue()));
            String string = num != null ? context.getString(num.intValue()) : null;
            if (string != null) {
                arrayList.add(string);
            }
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        switch (strArr.length) {
            case 1:
                return c(context, com.heytap.health.cardiovascular.R$string.health_cardiovascular_dunhao1, Arrays.copyOf(strArr, strArr.length));
            case 2:
                return c(context, com.heytap.health.cardiovascular.R$string.health_cardiovascular_dunhao2, Arrays.copyOf(strArr, strArr.length));
            case 3:
                return c(context, com.heytap.health.cardiovascular.R$string.health_cardiovascular_dunhao3, Arrays.copyOf(strArr, strArr.length));
            case 4:
                return c(context, com.heytap.health.cardiovascular.R$string.health_cardiovascular_dunhao4, Arrays.copyOf(strArr, strArr.length));
            case 5:
                return c(context, com.heytap.health.cardiovascular.R$string.health_cardiovascular_dunhao5, Arrays.copyOf(strArr, strArr.length));
            case 6:
                return c(context, com.heytap.health.cardiovascular.R$string.health_cardiovascular_dunhao6, Arrays.copyOf(strArr, strArr.length));
            case 7:
                return c(context, com.heytap.health.cardiovascular.R$string.health_cardiovascular_dunhao7, Arrays.copyOf(strArr, strArr.length));
            default:
                return "";
        }
    }

    public final String c(Context context, int resId, Object... formatArgs) throws Resources.NotFoundException {
        String string = context.getResources().getString(resId, Arrays.copyOf(formatArgs, formatArgs.length));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public final String d() {
        return TAG;
    }

    @NotNull
    public final List<Integer> e(@NotNull String str, boolean revert) {
        Intrinsics.checkNotNullParameter(str, "str");
        LinkedHashMap linkedHashMapLinkedMapOf = MapsKt.linkedMapOf(TuplesKt.to("3", 3), TuplesKt.to("5", 2), TuplesKt.to("4", 4), TuplesKt.to("2", 6), TuplesKt.to("1", 5));
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) linkedHashMapLinkedMapOf.get(StringsKt.trim((CharSequence) it.next()).toString());
            if (num != null) {
                arrayList.add(num);
            }
        }
        Collection collectionValues = linkedHashMapLinkedMapOf.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectionValues) {
            int iIntValue = ((Number) obj).intValue();
            if (revert ? !arrayList.contains(Integer.valueOf(iIntValue)) : arrayList.contains(Integer.valueOf(iIntValue))) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }
}
