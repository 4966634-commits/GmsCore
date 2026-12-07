package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001eR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001eR \u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001eR \u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001eR\u0017\u0010*\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b\u0010\u0010(\u001a\u0004\b$\u0010)R\u0017\u0010,\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b\"\u0010)R\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020-0\u00188\u0006¢\u0006\f\n\u0004\b.\u0010\u001e\u001a\u0004\b \u0010/¨\u00061"}, d2 = {"Lcom/oplus/aiunit/vision/cy2;", "", "<init>", "()V", "", "isMale", "", "age", "", "", "f", "(ZI)Ljava/util/List;", "Landroid/view/View;", "view", "hasGomoreData", "", "g", "(Landroid/view/View;Z)V", "n", "()I", "Lcom/heytap/databaseengine/model/SportMetaData;", "metaData", TtmlNode.TAG_P, "(Lcom/heytap/databaseengine/model/SportMetaData;)F", "", "", "limitArrStr", "o", "(Ljava/util/List;)Ljava/util/List;", "b", "Ljava/util/List;", "yearsOldRowText", "c", "maleLimitStrArr", "d", "femaleLimitStrArr", "e", "maleLimit", "femaleLimit", "", "[I", "()[I", "levelStringId", CmcdData.STREAMING_FORMAT_HLS, "levelExplainStringId", "Landroidx/compose/ui/graphics/Color;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Ljava/util/List;", "evaluateColor", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardioCapacityCommon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardioCapacityCommon.kt\ncom/heytap/sports/record/details/cards/CardioCapacityCommon\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,194:1\n1869#2,2:195\n1869#2,2:197\n1869#2,2:199\n60#3,2:201\n60#3,4:203\n63#3:207\n*S KotlinDebug\n*F\n+ 1 CardioCapacityCommon.kt\ncom/heytap/sports/record/details/cards/CardioCapacityCommon\n*L\n110#1:195,2\n137#1:197,2\n144#1:199,2\n155#1:201,2\n157#1:203,4\n155#1:207\n*E\n"})
/* loaded from: classes7.dex */
public final class cy2 {

    @NotNull
    public static final cy2 a;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<Integer> yearsOldRowText;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<String> maleLimitStrArr;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<String> femaleLimitStrArr;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<List<Float>> maleLimit;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<List<Float>> femaleLimit;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final int[] levelStringId;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final int[] levelExplainStringId;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<Color> evaluateColor;
    public static final int j;

    static {
        cy2 cy2Var = new cy2();
        a = cy2Var;
        yearsOldRowText = CollectionsKt.mutableListOf(Integer.valueOf(com.heytap.sports.R$string.sports_record_max_vo2_level_20yearold), Integer.valueOf(com.heytap.sports.R$string.sports_record_max_vo2_level_30yearold), Integer.valueOf(com.heytap.sports.R$string.sports_record_max_vo2_level_40yearold), Integer.valueOf(com.heytap.sports.R$string.sports_record_max_vo2_level_50yearold), Integer.valueOf(com.heytap.sports.R$string.sports_record_max_vo2_level_60yearold));
        List<String> listListOf = CollectionsKt.listOf((Object[]) new String[]{"57.1-66,54.3-64,52.4-62,49.3-59,45.6-55", "49.7-57,48.2-54.2,46.5-52.3,43.1-49.2,39.7-45.5", "43.8-49.6,42.8-48.1,40.5-46.4,37.6-43,34.4-39.6", "38.1-43.7,36.8-42.7,34.9-40.4,32.1-37.5,28.8-34.3", "31.8-38,31.2-36.7,29.4-34.8,26.9-32,23.6-28.7", "22-31.7,21-31.1,20-29.3,19-26.8,17-23.5"});
        maleLimitStrArr = listListOf;
        List<String> listListOf2 = CollectionsKt.listOf((Object[]) new String[]{"46.9-59,45.4-57,42.6-55,39.7-52,35.7-48", "41.6-46.8,39.8-45.3,38-42.5,34.7-39.6,31.8-35.6", "37.2-41.5,35.3-39.7,33.9-37.9,31-34.6,28.4-31.7", "32.4-37.1,31-35.2,29.5-33.8,26.9-30.9,24.7-28.3", "27.7-32.3,26-30.9,25.2-29.4,23.1-26.8,21.9-24.6", "22-27.6,19-25.9,18-25.1,17-23,14-21.8"});
        femaleLimitStrArr = listListOf2;
        maleLimit = cy2Var.o(listListOf);
        femaleLimit = cy2Var.o(listListOf2);
        levelStringId = new int[]{com.heytap.sports.R$string.operation_physique_evaluation_level_to_be_improved, com.heytap.sports.R$string.operation_physique_evaluation_level_range, com.heytap.sports.R$string.operation_physique_evaluation_level_medium, com.heytap.sports.R$string.operation_physique_evaluation_level_good, com.heytap.sports.R$string.operation_physique_evaluation_level_excellent, com.heytap.sports.R$string.operation_physique_evaluation_level_professional};
        levelExplainStringId = new int[]{com.heytap.sports.R$string.operation_physique_cardiovascular_fitness_interpretation_bad, com.heytap.sports.R$string.operation_physique_cardiovascular_fitness_interpretation_range, com.heytap.sports.R$string.operation_physique_cardiovascular_fitness_interpretation_medium, com.heytap.sports.R$string.operation_physique_cardiovascular_fitness_interpretation_good, com.heytap.sports.R$string.operation_physique_cardiovascular_fitness_interpretation_excellent, com.heytap.sports.R$string.operation_physique_cardiovascular_fitness_interpretation_professional};
        evaluateColor = CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4293672510L)), Color.m2049boximpl(ColorKt.Color(4294804262L)), Color.m2049boximpl(ColorKt.Color(4294951694L)), Color.m2049boximpl(ColorKt.Color(4287027230L)), Color.m2049boximpl(ColorKt.Color(4280929640L)), Color.m2049boximpl(ColorKt.Color(4280708085L))});
        j = 8;
    }

    public static /* synthetic */ void h(cy2 cy2Var, View view, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        cy2Var.g(view, z);
    }

    public static final String i(View view, int i) {
        int[] iArr = levelStringId;
        String string = i < iArr.length ? view.getContext().getString(iArr[(iArr.length - 1) - i]) : "";
        Intrinsics.checkNotNull(string);
        return string;
    }

    public static final List<String> j(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        Iterator it = StringsKt.split$default((CharSequence) str2, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null).iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        return arrayList;
    }

    public static final List k() {
        return maleLimitStrArr;
    }

    public static final List l() {
        return femaleLimitStrArr;
    }

    public static final void m(View view, int i, int i2, Function0<? extends List<String>> function0) {
        ArrayList arrayList = new ArrayList();
        String string = view.getContext().getString(i2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        arrayList.add(string);
        Iterator<T> it = yearsOldRowText.iterator();
        while (it.hasNext()) {
            String string2 = view.getContext().getString(((Number) it.next()).intValue());
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            arrayList.add(string2);
        }
        Unit unit = Unit.INSTANCE;
        List listMutableListOf = CollectionsKt.mutableListOf(arrayList);
        List<String> listInvoke = function0.invoke();
        int size = listInvoke.size();
        for (int i3 = 0; i3 < size; i3++) {
            listMutableListOf.add(j(i(view, i3), listInvoke.get(i3)));
        }
        ViewGroup viewGroup = (ViewGroup) view.findViewById(i);
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = viewGroup.getChildAt(i4);
                if (i4 < listMutableListOf.size()) {
                    List list = (List) listMutableListOf.get(i4);
                    Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
                    ViewGroup viewGroup2 = (ViewGroup) childAt;
                    int childCount2 = viewGroup2.getChildCount();
                    for (int i5 = 0; i5 < childCount2; i5++) {
                        View childAt2 = viewGroup2.getChildAt(i5);
                        if (i5 < list.size()) {
                            Intrinsics.checkNotNull(childAt2, "null cannot be cast to non-null type android.widget.TextView");
                            ((TextView) childAt2).setText((CharSequence) list.get(i5));
                        }
                    }
                }
            }
        }
    }

    @NotNull
    public final List<Color> c() {
        return evaluateColor;
    }

    @NotNull
    public final int[] d() {
        return levelExplainStringId;
    }

    @NotNull
    public final int[] e() {
        return levelStringId;
    }

    @NotNull
    public final List<Float> f(boolean isMale, int age) {
        return (isMale ? maleLimit : femaleLimit).get(age < 30 ? 0 : age < 40 ? 1 : age < 50 ? 2 : age < 60 ? 3 : 4);
    }

    public final void g(@NotNull View view, boolean hasGomoreData) {
        Intrinsics.checkNotNullParameter(view, "view");
        m(view, com.heytap.sports.R$id.male_table_layout, com.heytap.sports.R$string.sports_record_max_vo2_male, new Function0() { // from class: com.oplus.aiunit.vision.ay2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return cy2.k();
            }
        });
        m(view, com.heytap.sports.R$id.female_table_layout, com.heytap.sports.R$string.sports_record_max_vo2_female, new Function0() { // from class: com.oplus.aiunit.vision.by2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return cy2.l();
            }
        });
        if (hasGomoreData) {
            return;
        }
        String string = view.getContext().getString(com.heytap.sports.R$string.sports_health_record_cardio_capacity_explain_what_detail);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = (string + "\n") + view.getContext().getString(com.heytap.sports.R$string.sports_health_record_cardio_capacity_explain_what_detail2);
        TextView textView = (TextView) view.findViewById(com.heytap.sports.R$id.tv_vo2max_explain);
        if (textView != null) {
            textView.setText(str);
        }
    }

    public final int n() {
        return com.heytap.sports.R$layout.sports_activity_record_details_cardio_capacity_card_instruction;
    }

    public final List<List<Float>> o(List<String> limitArrStr) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = limitArrStr.iterator();
        while (it.hasNext()) {
            arrayList2.add(StringsKt.split$default((CharSequence) it.next(), new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null));
        }
        CollectionsKt.reverse(arrayList2);
        for (int i = 0; i < 5; i++) {
            ArrayList arrayList3 = new ArrayList();
            List listSplit$default = StringsKt.split$default((CharSequence) ((List) arrayList2.get(0)).get(i), new String[]{"-"}, false, 0, 6, (Object) null);
            arrayList3.add(Float.valueOf(Float.parseFloat((String) listSplit$default.get(0))));
            arrayList3.add(Float.valueOf(Float.parseFloat((String) listSplit$default.get(1))));
            arrayList3.add(Float.valueOf(Float.parseFloat((String) StringsKt.split$default((CharSequence) ((List) arrayList2.get(1)).get(i), new String[]{"-"}, false, 0, 6, (Object) null).get(1))));
            arrayList3.add(Float.valueOf(Float.parseFloat((String) StringsKt.split$default((CharSequence) ((List) arrayList2.get(2)).get(i), new String[]{"-"}, false, 0, 6, (Object) null).get(1))));
            arrayList3.add(Float.valueOf(Float.parseFloat((String) StringsKt.split$default((CharSequence) ((List) arrayList2.get(3)).get(i), new String[]{"-"}, false, 0, 6, (Object) null).get(1))));
            arrayList3.add(Float.valueOf(Float.parseFloat((String) StringsKt.split$default((CharSequence) ((List) arrayList2.get(4)).get(i), new String[]{"-"}, false, 0, 6, (Object) null).get(1))));
            arrayList3.add(Float.valueOf(Float.parseFloat((String) StringsKt.split$default((CharSequence) ((List) arrayList2.get(5)).get(i), new String[]{"-"}, false, 0, 6, (Object) null).get(1))));
            arrayList.add(arrayList3);
        }
        return arrayList;
    }

    public final float p(@Nullable SportMetaData metaData) {
        if (metaData == null || metaData.getVo2MaxExtra() == null) {
            return 0.0f;
        }
        return metaData.getVo2MaxExtra().getVo2max();
    }
}
