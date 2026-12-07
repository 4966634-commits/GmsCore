package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.cervicalspine.CervicalSpineAction;
import com.heytap.databaseengine.model.cervicalspine.DetectType;
import com.heytap.health.cervical_vertebra.datamodel.Procedure;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0016\u001a\u00020\u000b2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0018\u001a\u00020\u000b2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010 R\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010 R\u0016\u0010#\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010 R\u0016\u0010%\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010 R\u001b\u0010*\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001a\u0010)¨\u0006+"}, d2 = {"Lcom/oplus/aiunit/vision/acc;", "Lcom/heytap/health/base/view/recyclercard/a;", "<init>", "()V", "", "e", "()I", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "Lcom/heytap/databaseengine/model/cervicalspine/CervicalSpineAction;", "data", "q", "(Lcom/heytap/databaseengine/model/cervicalspine/CervicalSpineAction;)V", "", "Lcom/heytap/health/cervical_vertebra/datamodel/Procedure;", "Lcom/heytap/databaseengine/model/cervicalspine/DetectType;", "proc2Data", CmcdData.STREAMING_FORMAT_SS, "(Ljava/util/Map;)V", "r", "", "o", "Ljava/lang/String;", "TAG", TtmlNode.TAG_P, "Landroid/content/Context;", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "flexionSymmetry", "rotationSymmetry", "lastEvaluateTime", "t", "suggestionText", "Lcom/oplus/aiunit/vision/ecc;", "u", "Lkotlin/Lazy;", "()Lcom/oplus/aiunit/vision/ecc;", "rule", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobilityResultSymmetryCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobilityResultSymmetryCard.kt\ncom/heytap/health/cervical_vertebra/card/MobilityResultSymmetryCard\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,246:1\n1869#2,2:247\n37#3:249\n36#3,3:250\n37#3:253\n36#3,3:254\n37#3:257\n36#3,3:258\n37#3:261\n36#3,3:262\n37#3:265\n36#3,3:266\n37#3:269\n36#3,3:270\n37#3:273\n36#3,3:274\n37#3:277\n36#3,3:278\n37#3:281\n36#3,3:282\n37#3:285\n36#3,3:286\n37#3:289\n36#3,3:290\n37#3:293\n36#3,3:294\n37#3:297\n36#3,3:298\n37#3:301\n36#3,3:302\n37#3:305\n36#3,3:306\n37#3:309\n36#3,3:310\n37#3:313\n36#3,3:314\n37#3:317\n36#3,3:318\n37#3:321\n36#3,3:322\n*S KotlinDebug\n*F\n+ 1 MobilityResultSymmetryCard.kt\ncom/heytap/health/cervical_vertebra/card/MobilityResultSymmetryCard\n*L\n49#1:247,2\n113#1:249\n113#1:250,3\n116#1:253\n116#1:254,3\n170#1:257\n170#1:258,3\n173#1:261\n173#1:262,3\n176#1:265\n176#1:266,3\n179#1:269\n179#1:270,3\n182#1:273\n182#1:274,3\n189#1:277\n189#1:278,3\n192#1:281\n192#1:282,3\n195#1:285\n195#1:286,3\n198#1:289\n198#1:290,3\n201#1:293\n201#1:294,3\n204#1:297\n204#1:298,3\n217#1:301\n217#1:302,3\n220#1:305\n220#1:306,3\n223#1:309\n223#1:310,3\n226#1:313\n226#1:314,3\n229#1:317\n229#1:318,3\n232#1:321\n232#1:322,3\n*E\n"})
/* loaded from: classes8.dex */
public final class acc extends com.heytap.health.base.view.recyclercard.a {

    /* renamed from: p, reason: from kotlin metadata */
    public Context context;

    /* renamed from: q, reason: from kotlin metadata */
    public TextView flexionSymmetry;

    /* renamed from: r, reason: from kotlin metadata */
    public TextView rotationSymmetry;

    /* renamed from: s, reason: from kotlin metadata */
    public TextView lastEvaluateTime;

    /* renamed from: t, reason: from kotlin metadata */
    public TextView suggestionText;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "MobilityResultSymmetryCard";

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Lazy rule = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.xbc
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return acc.p();
        }
    });

    public static final ecc p() {
        return new ecc();
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return com.heytap.health.cervical_vertebra.R$layout.health_cervical_vertebra_card_result_symmetry;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @NotNull View cardView) {
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        super.k(context, cardView);
        if (context == null) {
            context = cardView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        }
        this.context = context;
        View viewA = a(cardView, com.heytap.health.cervical_vertebra.R$id.tv_mobility_result_flexion_symmetry_result);
        Intrinsics.checkNotNull(viewA, "null cannot be cast to non-null type android.widget.TextView");
        this.flexionSymmetry = (TextView) viewA;
        View viewA2 = a(cardView, com.heytap.health.cervical_vertebra.R$id.tv_mobility_result_rotation_symmetry_result);
        Intrinsics.checkNotNull(viewA2, "null cannot be cast to non-null type android.widget.TextView");
        this.rotationSymmetry = (TextView) viewA2;
        View viewA3 = a(cardView, com.heytap.health.cervical_vertebra.R$id.tv_mobility_result_last_evaluate_time);
        Intrinsics.checkNotNull(viewA3, "null cannot be cast to non-null type android.widget.TextView");
        this.lastEvaluateTime = (TextView) viewA3;
        View viewA4 = a(cardView, com.heytap.health.cervical_vertebra.R$id.tv_mobility_result_suggestion);
        Intrinsics.checkNotNull(viewA4, "null cannot be cast to non-null type android.widget.TextView");
        this.suggestionText = (TextView) viewA4;
    }

    public final ecc o() {
        return (ecc) this.rule.getValue();
    }

    public final void q(@NotNull CervicalSpineAction data) {
        Intrinsics.checkNotNullParameter(data, "data");
        List<DetectType> detectTypeList = data.getDetectTypeList();
        if (detectTypeList.size() < 6) {
            f2b.v(this.TAG, "角度数据个数少于6。 detectTypeList=" + detectTypeList);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (DetectType detectType : detectTypeList) {
            Procedure procedureA = ize.a(detectType.getType());
            if (procedureA != null) {
                linkedHashMap.put(procedureA, detectType);
            }
        }
        s(linkedHashMap);
        TextView textView = this.lastEvaluateTime;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lastEvaluateTime");
            textView = null;
        }
        String str = textView.getContext().getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_symmetry_time) + o().k(data.getStartTimestamp());
        TextView textView3 = this.lastEvaluateTime;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lastEvaluateTime");
        } else {
            textView2 = textView3;
        }
        textView2.setText(str);
        r(linkedHashMap);
    }

    public final void r(Map<Procedure, DetectType> proc2Data) {
        DetectType detectType;
        String str;
        DetectType detectType2;
        String str2;
        TextView textView;
        String str3;
        String str4;
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        Procedure procedure = Procedure.LEFT_FLEXION;
        DetectType detectType3 = proc2Data.get(procedure);
        Procedure procedure2 = Procedure.RIGHT_FLEXION;
        DetectType detectType4 = proc2Data.get(procedure2);
        if (detectType3 != null && detectType4 != null && !o().d(detectType3.getAngle(), detectType4.getAngle())) {
            Context context = this.context;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            String string = context.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_flexion_symmetry_unqualified);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            arrayList.add(string);
        }
        Procedure procedure3 = Procedure.ROTATE_LEFT;
        DetectType detectType5 = proc2Data.get(procedure3);
        Procedure procedure4 = Procedure.ROTATE_RIGHT;
        DetectType detectType6 = proc2Data.get(procedure4);
        if (detectType5 == null || detectType6 == null) {
            detectType = detectType3;
        } else {
            detectType = detectType3;
            if (!o().j(detectType5.getAngle(), detectType6.getAngle())) {
                Context context2 = this.context;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = null;
                }
                String string2 = context2.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_rotate_symmetry_unqualified);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                arrayList.add(string2);
            }
        }
        int size = arrayList.size();
        if (size == 1) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Context context3 = this.context;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context3 = null;
            }
            String string3 = context3.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_symmetry_unqualified_1);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length);
            str = String.format(string3, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else if (size != 2) {
            str = "";
        } else {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            Context context4 = this.context;
            if (context4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context4 = null;
            }
            String string4 = context4.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_symmetry_unqualified_2);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            String[] strArr2 = (String[]) arrayList.toArray(new String[0]);
            Object[] objArrCopyOf2 = Arrays.copyOf(strArr2, strArr2.length);
            str = String.format(string4, Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        sb.append(str);
        Procedure procedure5 = Procedure.FORWARD;
        DetectType detectType7 = proc2Data.get(procedure5);
        Procedure procedure6 = Procedure.BACKWARD;
        DetectType detectType8 = proc2Data.get(procedure6);
        ArrayList arrayList2 = new ArrayList();
        if (detectType5 != null) {
            detectType2 = detectType7;
            if (o().a(procedure3, detectType5.getAngle())) {
                Context context5 = this.context;
                if (context5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context5 = null;
                }
                String string5 = context5.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_conclusion_rotate_left);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                arrayList2.add(string5);
            }
        } else {
            detectType2 = detectType7;
        }
        if (detectType6 != null && o().a(procedure4, detectType6.getAngle())) {
            Context context6 = this.context;
            if (context6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context6 = null;
            }
            String string6 = context6.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_conclusion_rotate_right);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            arrayList2.add(string6);
        }
        if (detectType2 != null && o().a(procedure5, detectType2.getAngle())) {
            Context context7 = this.context;
            if (context7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context7 = null;
            }
            String string7 = context7.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_conclusion_forward);
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            arrayList2.add(string7);
        }
        if (detectType8 != null && o().a(procedure6, detectType8.getAngle())) {
            Context context8 = this.context;
            if (context8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context8 = null;
            }
            String string8 = context8.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_conclusion_backward);
            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
            arrayList2.add(string8);
        }
        if (detectType != null && o().a(procedure, detectType.getAngle())) {
            Context context9 = this.context;
            if (context9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context9 = null;
            }
            String string9 = context9.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_conclusion_left_flexion);
            Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
            arrayList2.add(string9);
        }
        if (detectType4 != null && o().a(procedure2, detectType4.getAngle())) {
            Context context10 = this.context;
            if (context10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context10 = null;
            }
            String string10 = context10.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_conclusion_right_flexion);
            Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
            arrayList2.add(string10);
        }
        ArrayList arrayList3 = new ArrayList();
        if (detectType5 != null && o().c(procedure3, detectType5.getAngle())) {
            Context context11 = this.context;
            if (context11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context11 = null;
            }
            String string11 = context11.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_conclusion_rotate_left);
            Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
            arrayList3.add(string11);
        }
        if (detectType6 != null && o().c(procedure4, detectType6.getAngle())) {
            Context context12 = this.context;
            if (context12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context12 = null;
            }
            String string12 = context12.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_conclusion_rotate_right);
            Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
            arrayList3.add(string12);
        }
        if (detectType2 != null && o().c(procedure5, detectType2.getAngle())) {
            Context context13 = this.context;
            if (context13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context13 = null;
            }
            String string13 = context13.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_conclusion_forward);
            Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
            arrayList3.add(string13);
        }
        if (detectType8 != null && o().c(procedure6, detectType8.getAngle())) {
            Context context14 = this.context;
            if (context14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context14 = null;
            }
            String string14 = context14.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_conclusion_backward);
            Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
            arrayList3.add(string14);
        }
        if (detectType != null && o().c(procedure, detectType.getAngle())) {
            Context context15 = this.context;
            if (context15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context15 = null;
            }
            String string15 = context15.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_conclusion_left_flexion);
            Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
            arrayList3.add(string15);
        }
        if (detectType4 != null && o().c(procedure2, detectType4.getAngle())) {
            Context context16 = this.context;
            if (context16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context16 = null;
            }
            String string16 = context16.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_conclusion_right_flexion);
            Intrinsics.checkNotNullExpressionValue(string16, "getString(...)");
            arrayList3.add(string16);
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList2.size();
            if (size2 == 1) {
                StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                Context context17 = this.context;
                if (context17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context17 = null;
                }
                String string17 = context17.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_angle_excellent_1);
                Intrinsics.checkNotNullExpressionValue(string17, "getString(...)");
                String[] strArr3 = (String[]) arrayList2.toArray(new String[0]);
                Object[] objArrCopyOf3 = Arrays.copyOf(strArr3, strArr3.length);
                str3 = String.format(string17, Arrays.copyOf(objArrCopyOf3, objArrCopyOf3.length));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            } else if (size2 == 2) {
                StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
                Context context18 = this.context;
                if (context18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context18 = null;
                }
                String string18 = context18.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_angle_excellent_2);
                Intrinsics.checkNotNullExpressionValue(string18, "getString(...)");
                String[] strArr4 = (String[]) arrayList2.toArray(new String[0]);
                Object[] objArrCopyOf4 = Arrays.copyOf(strArr4, strArr4.length);
                str3 = String.format(string18, Arrays.copyOf(objArrCopyOf4, objArrCopyOf4.length));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            } else if (size2 == 3) {
                StringCompanionObject stringCompanionObject5 = StringCompanionObject.INSTANCE;
                Context context19 = this.context;
                if (context19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context19 = null;
                }
                String string19 = context19.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_angle_excellent_3);
                Intrinsics.checkNotNullExpressionValue(string19, "getString(...)");
                String[] strArr5 = (String[]) arrayList2.toArray(new String[0]);
                Object[] objArrCopyOf5 = Arrays.copyOf(strArr5, strArr5.length);
                str3 = String.format(string19, Arrays.copyOf(objArrCopyOf5, objArrCopyOf5.length));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            } else if (size2 == 4) {
                StringCompanionObject stringCompanionObject6 = StringCompanionObject.INSTANCE;
                Context context20 = this.context;
                if (context20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context20 = null;
                }
                String string20 = context20.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_angle_excellent_4);
                Intrinsics.checkNotNullExpressionValue(string20, "getString(...)");
                String[] strArr6 = (String[]) arrayList2.toArray(new String[0]);
                Object[] objArrCopyOf6 = Arrays.copyOf(strArr6, strArr6.length);
                str3 = String.format(string20, Arrays.copyOf(objArrCopyOf6, objArrCopyOf6.length));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            } else if (size2 != 5) {
                str3 = "";
            } else {
                StringCompanionObject stringCompanionObject7 = StringCompanionObject.INSTANCE;
                Context context21 = this.context;
                if (context21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context21 = null;
                }
                String string21 = context21.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_angle_excellent_5);
                Intrinsics.checkNotNullExpressionValue(string21, "getString(...)");
                String[] strArr7 = (String[]) arrayList2.toArray(new String[0]);
                Object[] objArrCopyOf7 = Arrays.copyOf(strArr7, strArr7.length);
                str3 = String.format(string21, Arrays.copyOf(objArrCopyOf7, objArrCopyOf7.length));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            }
            sb.append(str3);
            switch (arrayList3.size()) {
                case 1:
                    StringCompanionObject stringCompanionObject8 = StringCompanionObject.INSTANCE;
                    Context context22 = this.context;
                    if (context22 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context22 = null;
                    }
                    String string22 = context22.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_angle_unqualified_1);
                    Intrinsics.checkNotNullExpressionValue(string22, "getString(...)");
                    String[] strArr8 = (String[]) arrayList3.toArray(new String[0]);
                    Object[] objArrCopyOf8 = Arrays.copyOf(strArr8, strArr8.length);
                    str4 = String.format(string22, Arrays.copyOf(objArrCopyOf8, objArrCopyOf8.length));
                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                    break;
                case 2:
                    StringCompanionObject stringCompanionObject9 = StringCompanionObject.INSTANCE;
                    Context context23 = this.context;
                    if (context23 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context23 = null;
                    }
                    String string23 = context23.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_angle_unqualified_2);
                    Intrinsics.checkNotNullExpressionValue(string23, "getString(...)");
                    String[] strArr9 = (String[]) arrayList3.toArray(new String[0]);
                    Object[] objArrCopyOf9 = Arrays.copyOf(strArr9, strArr9.length);
                    str4 = String.format(string23, Arrays.copyOf(objArrCopyOf9, objArrCopyOf9.length));
                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                    break;
                case 3:
                    StringCompanionObject stringCompanionObject10 = StringCompanionObject.INSTANCE;
                    Context context24 = this.context;
                    if (context24 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context24 = null;
                    }
                    String string24 = context24.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_angle_unqualified_3);
                    Intrinsics.checkNotNullExpressionValue(string24, "getString(...)");
                    String[] strArr10 = (String[]) arrayList3.toArray(new String[0]);
                    Object[] objArrCopyOf10 = Arrays.copyOf(strArr10, strArr10.length);
                    str4 = String.format(string24, Arrays.copyOf(objArrCopyOf10, objArrCopyOf10.length));
                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                    break;
                case 4:
                    StringCompanionObject stringCompanionObject11 = StringCompanionObject.INSTANCE;
                    Context context25 = this.context;
                    if (context25 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context25 = null;
                    }
                    String string25 = context25.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_angle_unqualified_4);
                    Intrinsics.checkNotNullExpressionValue(string25, "getString(...)");
                    String[] strArr11 = (String[]) arrayList3.toArray(new String[0]);
                    Object[] objArrCopyOf11 = Arrays.copyOf(strArr11, strArr11.length);
                    str4 = String.format(string25, Arrays.copyOf(objArrCopyOf11, objArrCopyOf11.length));
                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                    break;
                case 5:
                    StringCompanionObject stringCompanionObject12 = StringCompanionObject.INSTANCE;
                    Context context26 = this.context;
                    if (context26 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context26 = null;
                    }
                    String string26 = context26.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_angle_unqualified_5);
                    Intrinsics.checkNotNullExpressionValue(string26, "getString(...)");
                    String[] strArr12 = (String[]) arrayList3.toArray(new String[0]);
                    Object[] objArrCopyOf12 = Arrays.copyOf(strArr12, strArr12.length);
                    str4 = String.format(string26, Arrays.copyOf(objArrCopyOf12, objArrCopyOf12.length));
                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                    break;
                case 6:
                    StringCompanionObject stringCompanionObject13 = StringCompanionObject.INSTANCE;
                    Context context27 = this.context;
                    if (context27 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context27 = null;
                    }
                    String string27 = context27.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_angle_unqualified_6);
                    Intrinsics.checkNotNullExpressionValue(string27, "getString(...)");
                    String[] strArr13 = (String[]) arrayList3.toArray(new String[0]);
                    Object[] objArrCopyOf13 = Arrays.copyOf(strArr13, strArr13.length);
                    str4 = String.format(string27, Arrays.copyOf(objArrCopyOf13, objArrCopyOf13.length));
                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                    break;
                default:
                    str4 = "";
                    break;
            }
            sb.append(str4);
        } else if (arrayList2.isEmpty()) {
            Context context28 = this.context;
            if (context28 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context28 = null;
            }
            sb.append(context28.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_angle_all_qualified));
        } else {
            switch (arrayList2.size()) {
                case 1:
                    StringCompanionObject stringCompanionObject14 = StringCompanionObject.INSTANCE;
                    Context context29 = this.context;
                    if (context29 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context29 = null;
                    }
                    String string28 = context29.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_angle_qualified_excellent_1);
                    Intrinsics.checkNotNullExpressionValue(string28, "getString(...)");
                    String[] strArr14 = (String[]) arrayList2.toArray(new String[0]);
                    Object[] objArrCopyOf14 = Arrays.copyOf(strArr14, strArr14.length);
                    str2 = String.format(string28, Arrays.copyOf(objArrCopyOf14, objArrCopyOf14.length));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    break;
                case 2:
                    StringCompanionObject stringCompanionObject15 = StringCompanionObject.INSTANCE;
                    Context context30 = this.context;
                    if (context30 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context30 = null;
                    }
                    String string29 = context30.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_angle_qualified_excellent_2);
                    Intrinsics.checkNotNullExpressionValue(string29, "getString(...)");
                    String[] strArr15 = (String[]) arrayList2.toArray(new String[0]);
                    Object[] objArrCopyOf15 = Arrays.copyOf(strArr15, strArr15.length);
                    str2 = String.format(string29, Arrays.copyOf(objArrCopyOf15, objArrCopyOf15.length));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    break;
                case 3:
                    StringCompanionObject stringCompanionObject16 = StringCompanionObject.INSTANCE;
                    Context context31 = this.context;
                    if (context31 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context31 = null;
                    }
                    String string30 = context31.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_angle_qualified_excellent_3);
                    Intrinsics.checkNotNullExpressionValue(string30, "getString(...)");
                    String[] strArr16 = (String[]) arrayList2.toArray(new String[0]);
                    Object[] objArrCopyOf16 = Arrays.copyOf(strArr16, strArr16.length);
                    str2 = String.format(string30, Arrays.copyOf(objArrCopyOf16, objArrCopyOf16.length));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    break;
                case 4:
                    StringCompanionObject stringCompanionObject17 = StringCompanionObject.INSTANCE;
                    Context context32 = this.context;
                    if (context32 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context32 = null;
                    }
                    String string31 = context32.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_angle_qualified_excellent_4);
                    Intrinsics.checkNotNullExpressionValue(string31, "getString(...)");
                    String[] strArr17 = (String[]) arrayList2.toArray(new String[0]);
                    Object[] objArrCopyOf17 = Arrays.copyOf(strArr17, strArr17.length);
                    str2 = String.format(string31, Arrays.copyOf(objArrCopyOf17, objArrCopyOf17.length));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    break;
                case 5:
                    StringCompanionObject stringCompanionObject18 = StringCompanionObject.INSTANCE;
                    Context context33 = this.context;
                    if (context33 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context33 = null;
                    }
                    String string32 = context33.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_angle_qualified_excellent_5);
                    Intrinsics.checkNotNullExpressionValue(string32, "getString(...)");
                    String[] strArr18 = (String[]) arrayList2.toArray(new String[0]);
                    Object[] objArrCopyOf18 = Arrays.copyOf(strArr18, strArr18.length);
                    str2 = String.format(string32, Arrays.copyOf(objArrCopyOf18, objArrCopyOf18.length));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    break;
                case 6:
                    StringCompanionObject stringCompanionObject19 = StringCompanionObject.INSTANCE;
                    Context context34 = this.context;
                    if (context34 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context34 = null;
                    }
                    String string33 = context34.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_angle_qualified_excellent_6);
                    Intrinsics.checkNotNullExpressionValue(string33, "getString(...)");
                    String[] strArr19 = (String[]) arrayList2.toArray(new String[0]);
                    Object[] objArrCopyOf19 = Arrays.copyOf(strArr19, strArr19.length);
                    str2 = String.format(string33, Arrays.copyOf(objArrCopyOf19, objArrCopyOf19.length));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    break;
                default:
                    str2 = "";
                    break;
            }
            sb.append(str2);
        }
        if (!arrayList.isEmpty() || !arrayList3.isEmpty()) {
            Context context35 = this.context;
            if (context35 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context35 = null;
            }
            sb.append(context35.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_suggestion));
        }
        TextView textView2 = this.suggestionText;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("suggestionText");
            textView = null;
        } else {
            textView = textView2;
        }
        textView.setText(sb.toString());
    }

    public final void s(Map<Procedure, DetectType> proc2Data) {
        DetectType detectType = proc2Data.get(Procedure.LEFT_FLEXION);
        DetectType detectType2 = proc2Data.get(Procedure.RIGHT_FLEXION);
        TextView textView = null;
        if (detectType == null || detectType2 == null) {
            TextView textView2 = this.flexionSymmetry;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flexionSymmetry");
                textView2 = null;
            }
            textView2.setText(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_mobility_no_data);
        } else if (!o().d(detectType.getAngle(), detectType2.getAngle())) {
            TextView textView3 = this.flexionSymmetry;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flexionSymmetry");
                textView3 = null;
            }
            textView3.setText(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_symmetry_unqualified);
            TextView textView4 = this.flexionSymmetry;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flexionSymmetry");
                textView4 = null;
            }
            textView4.setTextColor(Color.parseColor("#FF6738"));
        }
        DetectType detectType3 = proc2Data.get(Procedure.ROTATE_LEFT);
        DetectType detectType4 = proc2Data.get(Procedure.ROTATE_RIGHT);
        if (detectType3 == null || detectType4 == null) {
            TextView textView5 = this.rotationSymmetry;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rotationSymmetry");
            } else {
                textView = textView5;
            }
            textView.setText(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_mobility_no_data);
            return;
        }
        if (o().j(detectType3.getAngle(), detectType4.getAngle())) {
            return;
        }
        TextView textView6 = this.rotationSymmetry;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rotationSymmetry");
            textView6 = null;
        }
        textView6.setText(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_symmetry_unqualified);
        TextView textView7 = this.rotationSymmetry;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rotationSymmetry");
        } else {
            textView = textView7;
        }
        textView.setTextColor(Color.parseColor("#FF6738"));
    }
}
