package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.cervicalspine.CervicalSpineAction;
import com.heytap.databaseengine.model.cervicalspine.DetectType;
import com.heytap.health.cervical_vertebra.datamodel.Procedure;
import com.heytap.health.core.widget.charts.utils.UIExtensionKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J#\u0010\u000b\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0014\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010!R\u0016\u0010%\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0006\u0010!R\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020\t0&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010'R\u0016\u0010*\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u001b\u00103\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b \u00102R\u0014\u00105\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u00104¨\u00066"}, d2 = {"Lcom/oplus/aiunit/vision/zbc;", "Lcom/heytap/health/base/view/recyclercard/a;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "q", "", "Lcom/heytap/health/cervical_vertebra/datamodel/Procedure;", "Lcom/heytap/databaseengine/model/cervicalspine/DetectType;", "proc2Data", CmcdData.STREAMING_FORMAT_SS, "(Ljava/util/Map;)V", "", "e", "()I", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "k", "(Landroid/content/Context;Landroid/view/View;)V", "v", "onClick", "(Landroid/view/View;)V", "Lcom/heytap/databaseengine/model/cervicalspine/CervicalSpineAction;", "data", "", "currentTime", "r", "(Lcom/heytap/databaseengine/model/cervicalspine/CervicalSpineAction;J)V", "Landroid/widget/TextView;", "o", "Landroid/widget/TextView;", "flexionSymmetry", TtmlNode.TAG_P, "rotationSymmetry", "mTvSuggest", "", "Ljava/util/List;", "detectTypeList", "J", "currentTimeMills", "", "t", "Z", "needRefresh", "Lcom/oplus/aiunit/vision/ecc;", "u", "Lkotlin/Lazy;", "()Lcom/oplus/aiunit/vision/ecc;", "mMobilityResultsRules", "I", "mColorBlack30Alpha", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobilityResultSymmetryCard2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobilityResultSymmetryCard2.kt\ncom/heytap/health/cervical_vertebra/ui/card/MobilityResultSymmetryCard2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,294:1\n1869#2,2:295\n37#3:297\n36#3,3:298\n37#3:301\n36#3,3:302\n37#3:305\n36#3,3:306\n37#3:309\n36#3,3:310\n37#3:313\n36#3,3:314\n37#3:317\n36#3,3:318\n37#3:321\n36#3,3:322\n37#3:325\n36#3,3:326\n*S KotlinDebug\n*F\n+ 1 MobilityResultSymmetryCard2.kt\ncom/heytap/health/cervical_vertebra/ui/card/MobilityResultSymmetryCard2\n*L\n88#1:295,2\n127#1:297\n127#1:298,3\n133#1:301\n133#1:302,3\n188#1:305\n188#1:306,3\n194#1:309\n194#1:310,3\n200#1:313\n200#1:314,3\n206#1:317\n206#1:318,3\n212#1:321\n212#1:322,3\n218#1:325\n218#1:326,3\n*E\n"})
/* loaded from: classes8.dex */
public final class zbc extends com.heytap.health.base.view.recyclercard.a implements View.OnClickListener {

    /* renamed from: o, reason: from kotlin metadata */
    public TextView flexionSymmetry;

    /* renamed from: p, reason: from kotlin metadata */
    public TextView rotationSymmetry;

    /* renamed from: q, reason: from kotlin metadata */
    public TextView mTvSuggest;

    /* renamed from: t, reason: from kotlin metadata */
    public boolean needRefresh;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public List<DetectType> detectTypeList = new ArrayList();

    /* renamed from: s, reason: from kotlin metadata */
    public long currentTimeMills = System.currentTimeMillis();

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Lazy mMobilityResultsRules = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: com.oplus.aiunit.vision.ybc
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return zbc.p();
        }
    });

    /* renamed from: v, reason: from kotlin metadata */
    public final int mColorBlack30Alpha = Color.parseColor("#4C000000");

    public static final ecc p() {
        return new ecc();
    }

    private final void q() {
        DetectType detectType;
        DetectType detectType2;
        DetectType detectType3;
        String str;
        String str2;
        String str3;
        if (this.detectTypeList.size() < 6) {
            f2b.o("MRSCard2", "refreshView error detectTypeList size less than 6");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (DetectType detectType4 : this.detectTypeList) {
            Procedure procedureA = ize.a(detectType4.getType());
            if (procedureA != null) {
                linkedHashMap.put(procedureA, detectType4);
            }
        }
        s(linkedHashMap);
        Procedure procedure = Procedure.ROTATE_LEFT;
        DetectType detectType5 = linkedHashMap.get(procedure);
        Procedure procedure2 = Procedure.ROTATE_RIGHT;
        DetectType detectType6 = linkedHashMap.get(procedure2);
        Procedure procedure3 = Procedure.FORWARD;
        DetectType detectType7 = linkedHashMap.get(procedure3);
        Procedure procedure4 = Procedure.BACKWARD;
        DetectType detectType8 = linkedHashMap.get(procedure4);
        Procedure procedure5 = Procedure.LEFT_FLEXION;
        DetectType detectType9 = linkedHashMap.get(procedure5);
        Procedure procedure6 = Procedure.RIGHT_FLEXION;
        DetectType detectType10 = linkedHashMap.get(procedure6);
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        if (detectType9 == null || detectType10 == null) {
            detectType = detectType10;
            detectType2 = detectType5;
            detectType3 = detectType6;
        } else {
            detectType = detectType10;
            detectType2 = detectType5;
            detectType3 = detectType6;
            if (!o().d(detectType9.getAngle(), detectType.getAngle())) {
                String strF = xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_flexion_symmetry_unqualified);
                Intrinsics.checkNotNullExpressionValue(strF, "findString(...)");
                arrayList.add(strF);
            }
        }
        if (detectType2 != null && detectType3 != null && !o().j(detectType2.getAngle(), detectType3.getAngle())) {
            String strF2 = xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_rotate_symmetry_unqualified);
            Intrinsics.checkNotNullExpressionValue(strF2, "findString(...)");
            arrayList.add(strF2);
        }
        int size = arrayList.size();
        if (size == 1) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String strF3 = xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_symmetry_unqualified_1);
            Intrinsics.checkNotNullExpressionValue(strF3, "findString(...)");
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length);
            str = String.format(strF3, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else if (size != 2) {
            str = "";
        } else {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String strF4 = xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_symmetry_unqualified_2);
            Intrinsics.checkNotNullExpressionValue(strF4, "findString(...)");
            String[] strArr2 = (String[]) arrayList.toArray(new String[0]);
            Object[] objArrCopyOf2 = Arrays.copyOf(strArr2, strArr2.length);
            str = String.format(strF4, Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        sb.append(str);
        ArrayList arrayList2 = new ArrayList();
        if (detectType2 != null && o().c(procedure, detectType2.getAngle())) {
            String strF5 = xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_conclusion_rotate_left);
            Intrinsics.checkNotNullExpressionValue(strF5, "findString(...)");
            arrayList2.add(strF5);
        }
        if (detectType3 != null && o().c(procedure2, detectType3.getAngle())) {
            String strF6 = xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_conclusion_rotate_right);
            Intrinsics.checkNotNullExpressionValue(strF6, "findString(...)");
            arrayList2.add(strF6);
        }
        if (detectType7 != null && o().c(procedure3, detectType7.getAngle())) {
            String strF7 = xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_conclusion_forward);
            Intrinsics.checkNotNullExpressionValue(strF7, "findString(...)");
            arrayList2.add(strF7);
        }
        if (detectType8 != null && o().c(procedure4, detectType8.getAngle())) {
            String strF8 = xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_conclusion_backward);
            Intrinsics.checkNotNullExpressionValue(strF8, "findString(...)");
            arrayList2.add(strF8);
        }
        if (detectType9 != null && o().c(procedure5, detectType9.getAngle())) {
            String strF9 = xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_conclusion_left_flexion);
            Intrinsics.checkNotNullExpressionValue(strF9, "findString(...)");
            arrayList2.add(strF9);
        }
        if (detectType != null && o().c(procedure6, detectType.getAngle())) {
            String strF10 = xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_conclusion_right_flexion);
            Intrinsics.checkNotNullExpressionValue(strF10, "findString(...)");
            arrayList2.add(strF10);
        }
        switch (arrayList2.size()) {
            case 1:
                StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                String strF11 = xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_angle_unqualified_1);
                Intrinsics.checkNotNullExpressionValue(strF11, "findString(...)");
                String[] strArr3 = (String[]) arrayList2.toArray(new String[0]);
                Object[] objArrCopyOf3 = Arrays.copyOf(strArr3, strArr3.length);
                str2 = String.format(strF11, Arrays.copyOf(objArrCopyOf3, objArrCopyOf3.length));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                str3 = str2;
                break;
            case 2:
                StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
                String strF12 = xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_angle_unqualified_2);
                Intrinsics.checkNotNullExpressionValue(strF12, "findString(...)");
                String[] strArr4 = (String[]) arrayList2.toArray(new String[0]);
                Object[] objArrCopyOf4 = Arrays.copyOf(strArr4, strArr4.length);
                str2 = String.format(strF12, Arrays.copyOf(objArrCopyOf4, objArrCopyOf4.length));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                str3 = str2;
                break;
            case 3:
                StringCompanionObject stringCompanionObject5 = StringCompanionObject.INSTANCE;
                String strF13 = xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_angle_unqualified_3);
                Intrinsics.checkNotNullExpressionValue(strF13, "findString(...)");
                String[] strArr5 = (String[]) arrayList2.toArray(new String[0]);
                Object[] objArrCopyOf5 = Arrays.copyOf(strArr5, strArr5.length);
                str2 = String.format(strF13, Arrays.copyOf(objArrCopyOf5, objArrCopyOf5.length));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                str3 = str2;
                break;
            case 4:
                StringCompanionObject stringCompanionObject6 = StringCompanionObject.INSTANCE;
                String strF14 = xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_angle_unqualified_4);
                Intrinsics.checkNotNullExpressionValue(strF14, "findString(...)");
                String[] strArr6 = (String[]) arrayList2.toArray(new String[0]);
                Object[] objArrCopyOf6 = Arrays.copyOf(strArr6, strArr6.length);
                str2 = String.format(strF14, Arrays.copyOf(objArrCopyOf6, objArrCopyOf6.length));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                str3 = str2;
                break;
            case 5:
                StringCompanionObject stringCompanionObject7 = StringCompanionObject.INSTANCE;
                String strF15 = xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_angle_unqualified_5);
                Intrinsics.checkNotNullExpressionValue(strF15, "findString(...)");
                String[] strArr7 = (String[]) arrayList2.toArray(new String[0]);
                Object[] objArrCopyOf7 = Arrays.copyOf(strArr7, strArr7.length);
                str2 = String.format(strF15, Arrays.copyOf(objArrCopyOf7, objArrCopyOf7.length));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                str3 = str2;
                break;
            case 6:
                StringCompanionObject stringCompanionObject8 = StringCompanionObject.INSTANCE;
                String strF16 = xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_angle_unqualified_6);
                Intrinsics.checkNotNullExpressionValue(strF16, "findString(...)");
                String[] strArr8 = (String[]) arrayList2.toArray(new String[0]);
                Object[] objArrCopyOf8 = Arrays.copyOf(strArr8, strArr8.length);
                str2 = String.format(strF16, Arrays.copyOf(objArrCopyOf8, objArrCopyOf8.length));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                str3 = str2;
                break;
            default:
                str3 = "";
                break;
        }
        sb.append(str3);
        if (sb.length() > 0) {
            sb.append(xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_suggestion));
        } else {
            sb.append(xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_mobility_good));
        }
        sb.append("\n");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb);
        SpannableString spannableString = new SpannableString(xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_disclaimer));
        spannableString.setSpan(new AbsoluteSizeSpan((int) UIExtensionKt.getPx(12.0f), false), 0, spannableString.length(), 33);
        spannableString.setSpan(new ForegroundColorSpan(this.mColorBlack30Alpha), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        TextView textView = this.mTvSuggest;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvSuggest");
            textView = null;
        }
        textView.setText(spannableStringBuilder);
        this.needRefresh = false;
    }

    private final void s(Map<Procedure, DetectType> proc2Data) {
        DetectType detectType = proc2Data.get(Procedure.LEFT_FLEXION);
        DetectType detectType2 = proc2Data.get(Procedure.RIGHT_FLEXION);
        DetectType detectType3 = proc2Data.get(Procedure.ROTATE_LEFT);
        DetectType detectType4 = proc2Data.get(Procedure.ROTATE_RIGHT);
        TextView textView = null;
        if (detectType == null || detectType2 == null) {
            TextView textView2 = this.flexionSymmetry;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flexionSymmetry");
                textView2 = null;
            }
            textView2.setText(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_mobility_no_data);
            TextView textView3 = this.flexionSymmetry;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flexionSymmetry");
                textView3 = null;
            }
            textView3.setTextColor(Color.parseColor("#D9000000"));
        } else if (o().d(detectType.getAngle(), detectType2.getAngle())) {
            TextView textView4 = this.flexionSymmetry;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flexionSymmetry");
                textView4 = null;
            }
            textView4.setText(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_symmetry_qualified);
            TextView textView5 = this.flexionSymmetry;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flexionSymmetry");
                textView5 = null;
            }
            textView5.setTextColor(Color.parseColor("#D9000000"));
        } else {
            TextView textView6 = this.flexionSymmetry;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flexionSymmetry");
                textView6 = null;
            }
            textView6.setText(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_symmetry_unqualified);
            TextView textView7 = this.flexionSymmetry;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flexionSymmetry");
                textView7 = null;
            }
            textView7.setTextColor(Color.parseColor("#FF6738"));
        }
        if (detectType3 == null || detectType4 == null) {
            TextView textView8 = this.rotationSymmetry;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rotationSymmetry");
                textView8 = null;
            }
            textView8.setText(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_mobility_no_data);
            TextView textView9 = this.rotationSymmetry;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rotationSymmetry");
            } else {
                textView = textView9;
            }
            textView.setTextColor(Color.parseColor("#D9000000"));
            return;
        }
        if (o().j(detectType3.getAngle(), detectType4.getAngle())) {
            TextView textView10 = this.rotationSymmetry;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rotationSymmetry");
                textView10 = null;
            }
            textView10.setText(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_symmetry_qualified);
            TextView textView11 = this.rotationSymmetry;
            if (textView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rotationSymmetry");
            } else {
                textView = textView11;
            }
            textView.setTextColor(Color.parseColor("#D9000000"));
            return;
        }
        TextView textView12 = this.rotationSymmetry;
        if (textView12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rotationSymmetry");
            textView12 = null;
        }
        textView12.setText(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_symmetry_unqualified);
        TextView textView13 = this.rotationSymmetry;
        if (textView13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rotationSymmetry");
        } else {
            textView = textView13;
        }
        textView.setTextColor(Color.parseColor("#FF6738"));
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return com.heytap.health.cervical_vertebra.R$layout.health_cervical_vertebra_card_result_symmetry2;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @NotNull View cardView) {
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        super.k(context, cardView);
        View viewA = a(cardView, com.heytap.health.cervical_vertebra.R$id.tv_mobility_result_flexion_symmetry_result);
        Intrinsics.checkNotNull(viewA, "null cannot be cast to non-null type android.widget.TextView");
        this.flexionSymmetry = (TextView) viewA;
        View viewA2 = a(cardView, com.heytap.health.cervical_vertebra.R$id.tv_mobility_result_rotation_symmetry_result);
        Intrinsics.checkNotNull(viewA2, "null cannot be cast to non-null type android.widget.TextView");
        this.rotationSymmetry = (TextView) viewA2;
        View viewA3 = a(cardView, com.heytap.health.cervical_vertebra.R$id.tv_suggest);
        Intrinsics.checkNotNull(viewA3, "null cannot be cast to non-null type android.widget.TextView");
        this.mTvSuggest = (TextView) viewA3;
        a(cardView, com.heytap.health.cervical_vertebra.R$id.layout_card).setOnClickListener(this);
        a(cardView, com.heytap.health.cervical_vertebra.R$id.view_to_history).setOnClickListener(this);
        if (this.needRefresh) {
            q();
        }
    }

    public final ecc o() {
        return (ecc) this.mMobilityResultsRules.getValue();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        int id = v.getId();
        if (id == com.heytap.health.cervical_vertebra.R$id.layout_card) {
            u1.c().a("/cervicalVertebra/CervicalVertebraMobilityResultsActivity").withLong("start_time", this.currentTimeMills).navigation();
        } else if (id == com.heytap.health.cervical_vertebra.R$id.view_to_history) {
            u1.c().a("/cervicalVertebra/CervicalVertebraMobilityHistoryActivity").navigation();
        }
    }

    public final void r(@NotNull CervicalSpineAction data, long currentTime) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.detectTypeList = data.getDetectTypeList();
        this.currentTimeMills = currentTime;
        if (this.flexionSymmetry == null) {
            this.needRefresh = true;
        } else {
            q();
        }
    }
}
