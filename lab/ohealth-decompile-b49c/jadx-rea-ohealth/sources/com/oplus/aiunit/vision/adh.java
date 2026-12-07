package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.ColorKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.oplus.aiunit.vision.slot.picture.DupInputSlot;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0007J\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\nJ\u0015\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0007J\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\nJ\u0015\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0007J\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\nJ\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0007J#\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u001aJ#\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001aJ\u0011\u0010\u001d\u001a\u00020\u0004*\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u0007J\u0011\u0010\u001f\u001a\u00020\u001e*\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\u0011\u0010!\u001a\u00020\u0004*\u00020\u0004¢\u0006\u0004\b!\u0010\u0007J\u0011\u0010\"\u001a\u00020\u0004*\u00020\u0004¢\u0006\u0004\b\"\u0010\u0007J\u0015\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u0011H\u0002¢\u0006\u0004\b$\u0010\u0014¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/adh;", "", "<init>", "()V", "", DBPhysicalMentalAchievement.LEVEL, "b", "(I)I", "Landroidx/compose/ui/graphics/Color;", "c", "(I)J", "d", "e", "f", "g", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "", "Lcom/oplus/aiunit/vision/gkn;", "j", "()Ljava/util/List;", "avgRunningSpeed", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "effectiveAveragePaceLevel", "Lcom/oplus/aiunit/vision/b9h;", CmcdData.STREAM_TYPE_LIVE, "(II)Ljava/util/List;", CmcdData.OBJECT_TYPE_MANIFEST, "n", "r", "", "o", "(F)F", TtmlNode.TAG_P, "q", "", "k", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunningPostureHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunningPostureHelper.kt\ncom/heytap/sports/record/details/widget/RunningPostureHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,496:1\n1563#2:497\n1634#2,2:498\n1636#2:501\n1#3:500\n*S KotlinDebug\n*F\n+ 1 RunningPostureHelper.kt\ncom/heytap/sports/record/details/widget/RunningPostureHelper\n*L\n487#1:497\n487#1:498,2\n487#1:501\n*E\n"})
/* loaded from: classes7.dex */
public final class adh {

    @NotNull
    public static final adh a = new adh();

    public final int a(int avgRunningSpeed) {
        if (120 <= avgRunningSpeed && avgRunningSpeed < 300) {
            return 1;
        }
        if (300 <= avgRunningSpeed && avgRunningSpeed < 360) {
            return 2;
        }
        if (360 <= avgRunningSpeed && avgRunningSpeed < 420) {
            return 3;
        }
        if (420 > avgRunningSpeed || avgRunningSpeed >= 480) {
            return (480 > avgRunningSpeed || avgRunningSpeed >= 3000) ? 0 : 5;
        }
        return 4;
    }

    public final int b(int level) {
        if (level == 1) {
            return com.heytap.sports.R$string.sports_running_posture_leftright_touchdown_balance_unbalance_r;
        }
        if (level != 2) {
            if (level == 3) {
                return com.heytap.sports.R$string.sports_running_posture_leftright_touchdown_balance_excellent;
            }
            if (level != 4) {
                if (level == 5) {
                    return com.heytap.sports.R$string.sports_running_posture_leftright_touchdown_balance_unbalance_l;
                }
                f2b.o("RunningPostureHelper", "calculateLeftRightBalanceLevel() out of [1,2,3,4]");
                return com.heytap.sports.R$string.sports_running_posture_leftright_touchdown_balance_good;
            }
        }
        return com.heytap.sports.R$string.sports_running_posture_leftright_touchdown_balance_good;
    }

    public final long c(int level) {
        if (level != 1) {
            if (level != 2) {
                if (level == 3) {
                    return ColorKt.Color(4280929577L);
                }
                if (level != 4) {
                    if (level != 5) {
                        f2b.o("RunningPostureHelper", "calculateLeftRightBalanceLevelColor() out of [1,2,3,4,5]");
                        return ColorKt.Color(4287027230L);
                    }
                }
            }
            return ColorKt.Color(4287027230L);
        }
        return ColorKt.Color(4289708701L);
    }

    public final int d(int level) {
        if (level == 1) {
            return com.heytap.sports.R$string.sports_running_posture_touchdown_time_grade_evaluation_excellent;
        }
        if (level == 2) {
            return com.heytap.sports.R$string.sports_running_posture_touchdown_time_grade_evaluation_good;
        }
        if (level == 3) {
            return com.heytap.sports.R$string.sports_running_posture_touchdown_time_grade_evaluation_average;
        }
        if (level == 4) {
            return com.heytap.sports.R$string.sports_running_posture_touchdown_time_grade_evaluation_bad;
        }
        if (level == 5) {
            return com.heytap.sports.R$string.sports_running_posture_touchdown_time_grade_evaluation_poor;
        }
        f2b.o("RunningPostureHelper", "calculateTouchdownTimeLevel() out of [1,2,3,4,5]");
        return com.heytap.sports.R$string.sports_running_posture_touchdown_time_grade_evaluation_poor;
    }

    public final long e(int level) {
        if (level == 1) {
            return ColorKt.Color(4280929640L);
        }
        if (level == 2) {
            return ColorKt.Color(4287027230L);
        }
        if (level == 3) {
            return ColorKt.Color(4294951694L);
        }
        if (level == 4) {
            return ColorKt.Color(4294804262L);
        }
        if (level == 5) {
            return ColorKt.Color(4293672510L);
        }
        f2b.o("RunningPostureHelper", "calculateTouchdownTimeLevelColor() out of [1,2,3,4,5]");
        return ColorKt.Color(4293672510L);
    }

    public final int f(int level) {
        if (level == 1) {
            return com.heytap.sports.R$string.sports_running_posture_vertical_amplitude_grade_evaluation_excellent;
        }
        if (level == 2) {
            return com.heytap.sports.R$string.sports_running_posture_vertical_amplitude_grade_evaluation_good;
        }
        if (level == 3) {
            return com.heytap.sports.R$string.sports_running_posture_vertical_amplitude_grade_evaluation_average;
        }
        if (level == 4) {
            return com.heytap.sports.R$string.sports_running_posture_vertical_amplitude_grade_evaluation_bad;
        }
        if (level == 5) {
            return com.heytap.sports.R$string.sports_running_posture_vertical_amplitude_grade_evaluation_poor;
        }
        f2b.o("RunningPostureHelper", "calculateVerticalAmplitudeLevel() out of [1,2,3,4,5]");
        return com.heytap.sports.R$string.sports_running_posture_vertical_amplitude_grade_evaluation_poor;
    }

    public final long g(int level) {
        if (level == 1) {
            return ColorKt.Color(4280929640L);
        }
        if (level == 2) {
            return ColorKt.Color(4287027230L);
        }
        if (level == 3) {
            return ColorKt.Color(4294951694L);
        }
        if (level == 4) {
            return ColorKt.Color(4294804262L);
        }
        if (level == 5) {
            return ColorKt.Color(4293672510L);
        }
        f2b.o("RunningPostureHelper", "calculateVerticalAmplitudeLevelColor() out of [1,2,3,4,5]");
        return ColorKt.Color(4293672510L);
    }

    public final int h(int level) {
        if (level == 1) {
            return com.heytap.sports.R$string.sports_running_posture_vertical_stride_ratio_grade_evaluation_excellent;
        }
        if (level == 2) {
            return com.heytap.sports.R$string.sports_running_posture_vertical_stride_ratio_grade_evaluation_good;
        }
        if (level == 3) {
            return com.heytap.sports.R$string.sports_running_posture_vertical_stride_ratio_grade_evaluation_average;
        }
        if (level == 4) {
            return com.heytap.sports.R$string.sports_running_posture_vertical_stride_ratio_grade_evaluation_bad;
        }
        if (level == 5) {
            return com.heytap.sports.R$string.sports_running_posture_vertical_stride_ratio_grade_evaluation_poor;
        }
        f2b.o("RunningPostureHelper", "calculateVerticalStrideRatioLevel() out of [1,2,3,4,5]");
        return com.heytap.sports.R$string.sports_running_posture_vertical_stride_ratio_grade_evaluation_poor;
    }

    public final long i(int level) {
        if (level == 1) {
            return ColorKt.Color(4280929640L);
        }
        if (level == 2) {
            return ColorKt.Color(4287027230L);
        }
        if (level == 3) {
            return ColorKt.Color(4294951694L);
        }
        if (level == 4) {
            return ColorKt.Color(4294804262L);
        }
        if (level == 5) {
            return ColorKt.Color(4293672510L);
        }
        f2b.o("RunningPostureHelper", "calculateVerticalStrideRatioLevelColor() out of [1,2,3,4,5]");
        return ColorKt.Color(4293672510L);
    }

    @NotNull
    public final List<TouchdownBalanceEvaluationCriteriaBean> j() {
        ArrayList arrayList = new ArrayList();
        String string = w0h.d().getString(com.heytap.sports.R$string.sports_running_posture_leftright_touchdown_balance_table_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = w0h.d().getString(com.heytap.sports.R$string.sports_running_posture_touchdown_balance_left);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = w0h.d().getString(com.heytap.sports.R$string.sports_running_posture_touchdown_balance_right);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        arrayList.add(new TouchdownBalanceEvaluationCriteriaBean(string, string2, string3));
        String string4 = w0h.d().getString(com.heytap.sports.R$string.sports_running_posture_leftright_touchdown_balance_unbalance_r);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        arrayList.add(new TouchdownBalanceEvaluationCriteriaBean(string4, "40.0%-49.0%", "51.0%-60.0%"));
        Context contextD = w0h.d();
        int i = com.heytap.sports.R$string.sports_running_posture_leftright_touchdown_balance_good;
        String string5 = contextD.getString(i);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        arrayList.add(new TouchdownBalanceEvaluationCriteriaBean(string5, "49.0%-49.5%", "50.5%-51.0%"));
        String string6 = w0h.d().getString(com.heytap.sports.R$string.sports_running_posture_leftright_touchdown_balance_excellent);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        arrayList.add(new TouchdownBalanceEvaluationCriteriaBean(string6, "49.5%-50.5%", "49.5%-50.5%"));
        String string7 = w0h.d().getString(i);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        arrayList.add(new TouchdownBalanceEvaluationCriteriaBean(string7, "50.5%-51.0%", "49.0%-49.5%"));
        String string8 = w0h.d().getString(com.heytap.sports.R$string.sports_running_posture_leftright_touchdown_balance_unbalance_l);
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        arrayList.add(new TouchdownBalanceEvaluationCriteriaBean(string8, "51.0%-60.0%", "40.0%-49.0%"));
        return arrayList;
    }

    public final List<String> k() {
        String strValueOf;
        List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{120, 300, Integer.valueOf(LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE), Integer.valueOf(TypedValues.CycleType.TYPE_EASING), Integer.valueOf(DupInputSlot.DupOptions.DEFAULT_COMPRESS_TARGET_WIDTH), 3000});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            int iL = (int) fwk.l(((Number) it.next()).intValue());
            String strValueOf2 = String.valueOf(iL / 60);
            int i = iL % 60;
            if (i < 10) {
                strValueOf = "0" + i;
            } else {
                strValueOf = String.valueOf(i);
            }
            arrayList.add(strValueOf2 + "'" + strValueOf + "''");
        }
        f2b.c("RunningPostureHelper", arrayList.toString());
        return arrayList;
    }

    @NotNull
    public final List<RuningEvaluationCriteriaBean> l(int level, int effectiveAveragePaceLevel) {
        int i;
        long j;
        long jE = e(level);
        long jColor = ColorKt.Color(ContextCompat.getColor(w0h.d(), com.heytap.sports.R$color.sports_record_detail_card));
        ArrayList arrayList = new ArrayList();
        List<String> listK = k();
        List listMutableListOf = CollectionsKt.mutableListOf("[" + ((Object) listK.get(0)) + "-" + ((Object) listK.get(1)) + ")", "(0, 215)", "[215, 230)", "[230, 240)", "[240, 254)", "[254, 999)");
        List listMutableListOf2 = CollectionsKt.mutableListOf("[" + ((Object) listK.get(1)) + "-" + ((Object) listK.get(2)) + ")", "(0, 230)", "[230, 246)", "[246, 257)", "[257, 274)", "[274, 999)");
        List listMutableListOf3 = CollectionsKt.mutableListOf("[" + ((Object) listK.get(2)) + "-" + ((Object) listK.get(3)) + ")", "(0, 242)", "[242, 260)", "[260, 273)", "[273, 292)", "[292, 999)");
        List listMutableListOf4 = CollectionsKt.mutableListOf("[" + ((Object) listK.get(3)) + "-" + ((Object) listK.get(4)) + ")", "(0, 250)", "[250, 270)", "[270, 285)", "[285, 305)", "[305, 999)");
        List listMutableListOf5 = CollectionsKt.mutableListOf("[" + ((Object) listK.get(4)) + "-" + ((Object) listK.get(5)) + ")", "(0, 256)", "[256, 295)", "[295, 320)", "[320, 360)", "[360, 999)");
        int i2 = effectiveAveragePaceLevel == 1 ? level : -1;
        if (effectiveAveragePaceLevel == 1) {
            i = 5;
            j = jE;
        } else {
            i = 5;
            j = jColor;
        }
        int i3 = i;
        arrayList.add(new RuningEvaluationCriteriaBean(listMutableListOf, i2, j, null));
        arrayList.add(new RuningEvaluationCriteriaBean(listMutableListOf2, effectiveAveragePaceLevel == 2 ? level : -1, effectiveAveragePaceLevel == 2 ? jE : jColor, null));
        arrayList.add(new RuningEvaluationCriteriaBean(listMutableListOf3, effectiveAveragePaceLevel == 3 ? level : -1, effectiveAveragePaceLevel == 3 ? jE : jColor, null));
        arrayList.add(new RuningEvaluationCriteriaBean(listMutableListOf4, effectiveAveragePaceLevel == 4 ? level : -1, effectiveAveragePaceLevel == 4 ? jE : jColor, null));
        arrayList.add(new RuningEvaluationCriteriaBean(listMutableListOf5, effectiveAveragePaceLevel == i3 ? level : -1, effectiveAveragePaceLevel == i3 ? jE : jColor, null));
        return arrayList;
    }

    @NotNull
    public final List<RuningEvaluationCriteriaBean> m(int level, int effectiveAveragePaceLevel) {
        int i;
        long j;
        long jG = g(level);
        long jColor = ColorKt.Color(ContextCompat.getColor(w0h.d(), com.heytap.sports.R$color.sports_record_detail_card));
        ArrayList arrayList = new ArrayList();
        List<String> listK = k();
        List listMutableListOf = CollectionsKt.mutableListOf("[" + ((Object) listK.get(0)) + "-" + ((Object) listK.get(1)) + ")", "(0, 7.7)", "[7.7, 8.6)", "[8.6, 9.2)", "[9.2, 10.1)", "[10.1, 20.0)");
        List listMutableListOf2 = CollectionsKt.mutableListOf("[" + ((Object) listK.get(1)) + "-" + ((Object) listK.get(2)) + ")", "(0, 7.4)", "[7.4, 8.3)", "[8.3, 8.9)", "[8.9, 9.8)", "[9.8, 20.0)");
        List listMutableListOf3 = CollectionsKt.mutableListOf("[" + ((Object) listK.get(2)) + "-" + ((Object) listK.get(3)) + ")", "(0, 7.2)", "[7.2, 8.1)", "[8.1, 8.7)", "[8.7, 9.6)", "[9.6, 20.0)");
        List listMutableListOf4 = CollectionsKt.mutableListOf("[" + ((Object) listK.get(3)) + "-" + ((Object) listK.get(4)) + ")", "(0, 7.1)", "[7.1, 8.0)", "[8.0, 8.6)", "[8.6, 9.5)", "[9.5, 20.0)");
        List listMutableListOf5 = CollectionsKt.mutableListOf("[" + ((Object) listK.get(4)) + "-" + ((Object) listK.get(5)) + ")", "(0, 7.0)", "[7.0, 7.4)", "[7.4, 8.5)", "[8.5, 9.4)", "[9.4, 20.0)");
        int i2 = effectiveAveragePaceLevel == 1 ? level : -1;
        if (effectiveAveragePaceLevel == 1) {
            i = 5;
            j = jG;
        } else {
            i = 5;
            j = jColor;
        }
        int i3 = i;
        arrayList.add(new RuningEvaluationCriteriaBean(listMutableListOf, i2, j, null));
        arrayList.add(new RuningEvaluationCriteriaBean(listMutableListOf2, effectiveAveragePaceLevel == 2 ? level : -1, effectiveAveragePaceLevel == 2 ? jG : jColor, null));
        arrayList.add(new RuningEvaluationCriteriaBean(listMutableListOf3, effectiveAveragePaceLevel == 3 ? level : -1, effectiveAveragePaceLevel == 3 ? jG : jColor, null));
        arrayList.add(new RuningEvaluationCriteriaBean(listMutableListOf4, effectiveAveragePaceLevel == 4 ? level : -1, effectiveAveragePaceLevel == 4 ? jG : jColor, null));
        arrayList.add(new RuningEvaluationCriteriaBean(listMutableListOf5, effectiveAveragePaceLevel == i3 ? level : -1, effectiveAveragePaceLevel == i3 ? jG : jColor, null));
        return arrayList;
    }

    @NotNull
    public final List<RuningEvaluationCriteriaBean> n(int level, int effectiveAveragePaceLevel) {
        int i;
        long j;
        long jG = g(level);
        long jColor = ColorKt.Color(ContextCompat.getColor(w0h.d(), com.heytap.sports.R$color.sports_record_detail_card));
        ArrayList arrayList = new ArrayList();
        List<String> listK = k();
        List listMutableListOf = CollectionsKt.mutableListOf("[" + ((Object) listK.get(0)) + "-" + ((Object) listK.get(1)) + ")", "(0, 6.3)", "[6.3, 6.9)", "[6.9, 7.5)", "[7.5, 8.2)", "[8.2, 40)");
        List listMutableListOf2 = CollectionsKt.mutableListOf("[" + ((Object) listK.get(1)) + "-" + ((Object) listK.get(2)) + ")", "(0, 7.2)", "[7.2, 7.9)", "[7.9, 8.5)", "[8.5, 9.0)", "[9.0, 40)");
        List listMutableListOf3 = CollectionsKt.mutableListOf("[" + ((Object) listK.get(2)) + "-" + ((Object) listK.get(3)) + ")", "(0, 7.9)", "[7.9, 8.7)", "[8.7, 9.3)", "[9.3, 10.1)", "[10.1, 40)");
        List listMutableListOf4 = CollectionsKt.mutableListOf("[" + ((Object) listK.get(3)) + "-" + ((Object) listK.get(4)) + ")", "(0, 8.3)", "[8.3, 9.3)", "[9.3, 9.9)", "[9.9, 10.8)", "[10.8, 40)");
        List listMutableListOf5 = CollectionsKt.mutableListOf("[" + ((Object) listK.get(4)) + "-" + ((Object) listK.get(5)) + ")", "(0, 8.4)", "[8.4, 9.5)", "[9.5, 10.4)", "[10.4, 11.6)", "[11.6, 40)");
        int i2 = effectiveAveragePaceLevel == 1 ? level : -1;
        if (effectiveAveragePaceLevel == 1) {
            i = 5;
            j = jG;
        } else {
            i = 5;
            j = jColor;
        }
        int i3 = i;
        arrayList.add(new RuningEvaluationCriteriaBean(listMutableListOf, i2, j, null));
        arrayList.add(new RuningEvaluationCriteriaBean(listMutableListOf2, effectiveAveragePaceLevel == 2 ? level : -1, effectiveAveragePaceLevel == 2 ? jG : jColor, null));
        arrayList.add(new RuningEvaluationCriteriaBean(listMutableListOf3, effectiveAveragePaceLevel == 3 ? level : -1, effectiveAveragePaceLevel == 3 ? jG : jColor, null));
        arrayList.add(new RuningEvaluationCriteriaBean(listMutableListOf4, effectiveAveragePaceLevel == 4 ? level : -1, effectiveAveragePaceLevel == 4 ? jG : jColor, null));
        arrayList.add(new RuningEvaluationCriteriaBean(listMutableListOf5, effectiveAveragePaceLevel == i3 ? level : -1, effectiveAveragePaceLevel == i3 ? jG : jColor, null));
        return arrayList;
    }

    public final float o(float f) {
        return 100.0f - f;
    }

    public final int p(int i) {
        if (i < 100) {
            return 100;
        }
        if (i > 600) {
            return 600;
        }
        return i;
    }

    public final int q(int i) {
        if (i < 20) {
            return 20;
        }
        if (i > 200) {
            return 200;
        }
        return i;
    }

    public final int r(int i) {
        if (i < 400) {
            return 400;
        }
        if (i > 600) {
            return 600;
        }
        return i;
    }
}
