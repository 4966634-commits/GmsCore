package com.heytap.sports.recommend.viewmodel;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.sports.recommend.R$string;
import com.heytap.sports.recommend.ui.SelectItemDetail;
import com.heytap.sports.recommend.ui.UploadSelectedData;
import com.heytap.sports.recommend.ui.UserAnswer;
import com.heytap.sportwatch.proto.RecommendProto;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0004¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fR)\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00040\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/heytap/sports/recommend/viewmodel/GuideVM;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "Lcom/heytap/sports/recommend/ui/SelectItemDetail;", "selectedAll", "", "u", "(Ljava/util/List;)V", "Lcom/heytap/sports/recommend/ui/UploadSelectedData;", CmcdData.STREAMING_FORMAT_SS, "(Ljava/util/List;)Lcom/heytap/sports/recommend/ui/UploadSelectedData;", "", "t", "(Ljava/util/List;)[B", "Landroidx/compose/runtime/MutableState;", "j", "Landroidx/compose/runtime/MutableState;", "r", "()Landroidx/compose/runtime/MutableState;", "contentState", "k", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGuideVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuideVM.kt\ncom/heytap/sports/recommend/viewmodel/GuideVM\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,149:1\n1878#2,2:150\n1869#2,2:152\n1880#2:154\n1878#2,2:155\n1869#2,2:157\n1880#2:159\n1#3:160\n*S KotlinDebug\n*F\n+ 1 GuideVM.kt\ncom/heytap/sports/recommend/viewmodel/GuideVM\n*L\n91#1:150,2\n93#1:152,2\n91#1:154\n116#1:155,2\n118#1:157,2\n116#1:159\n*E\n"})
/* loaded from: classes7.dex */
public final class GuideVM extends BaseViewModel {
    public static final int l = 8;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final MutableState<List<List<SelectItemDetail>>> contentState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.listOf((Object[]) new List[]{CollectionsKt.listOf((Object[]) new SelectItemDetail[]{new SelectItemDetail(1, R$string.recommend_setting_1_health, false, 0, 12, null), new SelectItemDetail(2, R$string.recommend_setting_1_fat_loss, false, 0, 12, null), new SelectItemDetail(3, R$string.recommend_setting_1_sleep, false, 0, 12, null), new SelectItemDetail(4, R$string.recommend_setting_1_physical_fitness, false, 0, 12, null)}), CollectionsKt.listOf((Object[]) new SelectItemDetail[]{new SelectItemDetail(1, R$string.recommend_setting_2_very_hard, false, 0, 12, null), new SelectItemDetail(2, R$string.recommend_setting_2_more_hard, false, 0, 12, null), new SelectItemDetail(3, R$string.recommend_setting_2_more_easy, false, 0, 12, null), new SelectItemDetail(4, R$string.recommend_setting_2_very_easy, false, 0, 12, null), new SelectItemDetail(5, R$string.recommend_setting_2_not_sure, false, 0, 12, null)}), CollectionsKt.listOf((Object[]) new SelectItemDetail[]{new SelectItemDetail(1, R$string.recommend_setting_3_3low, false, 0, 12, null), new SelectItemDetail(2, R$string.recommend_setting_3_3to5, false, 0, 12, null), new SelectItemDetail(3, R$string.recommend_setting_3_6to10, false, 0, 12, null), new SelectItemDetail(4, R$string.recommend_setting_3_10upper, false, 0, 12, null), new SelectItemDetail(5, R$string.recommend_setting_3_no_run, false, 0, 12, null)}), CollectionsKt.listOf((Object[]) new SelectItemDetail[]{new SelectItemDetail(1, R$string.recommend_setting_4_40upper, false, 0, 12, null), new SelectItemDetail(2, R$string.recommend_setting_4_36to40, false, 0, 12, null), new SelectItemDetail(3, R$string.recommend_setting_4_30to35, false, 0, 12, null), new SelectItemDetail(4, R$string.recommend_setting_4_25to29, false, 0, 12, null), new SelectItemDetail(5, R$string.recommend_setting_4_25low, false, 0, 12, null), new SelectItemDetail(6, R$string.recommend_setting_4_never_run, false, 0, 12, null)}), CollectionsKt.listOf((Object[]) new SelectItemDetail[]{new SelectItemDetail(1, R$string.recommend_setting_5_run, false, 0, 12, null), new SelectItemDetail(2, R$string.recommend_setting_5_badminton, false, 0, 12, null), new SelectItemDetail(3, R$string.recommend_setting_5_swim, false, 0, 12, null), new SelectItemDetail(4, R$string.recommend_setting_5_other, false, 0, 12, null)})}), null, 2, null);

    @NotNull
    public final MutableState<List<List<SelectItemDetail>>> r() {
        return this.contentState;
    }

    public final UploadSelectedData s(List<? extends List<SelectItemDetail>> selectedAll) {
        UploadSelectedData uploadSelectedData = new UploadSelectedData(1, null, 2, null);
        int i = 0;
        for (Object obj : selectedAll) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            UserAnswer userAnswer = new UserAnswer(i2, null, 2, null);
            for (SelectItemDetail selectItemDetail : (List) obj) {
                if (selectItemDetail.getSelected()) {
                    userAnswer.getAnsList().add(Integer.valueOf(selectItemDetail.getIndex()));
                }
            }
            uploadSelectedData.getUserAnsList().add(userAnswer);
            i = i2;
        }
        return uploadSelectedData;
    }

    public final byte[] t(List<? extends List<SelectItemDetail>> selectedAll) {
        Object next;
        List<? extends List<SelectItemDetail>> listSubList = selectedAll.subList(1, selectedAll.size());
        RecommendProto.base_info.Builder builderNewBuilder = RecommendProto.base_info.newBuilder();
        try {
            RecommendProto.question_naire.Builder builderNewBuilder2 = RecommendProto.question_naire.newBuilder();
            ArrayList arrayList = new ArrayList();
            int i = 0;
            for (Object obj : listSubList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ArrayList arrayList2 = new ArrayList();
                for (SelectItemDetail selectItemDetail : (List) obj) {
                    if (selectItemDetail.getSelected()) {
                        arrayList2.add(Integer.valueOf(selectItemDetail.getIndex()));
                    }
                }
                RecommendProto.motion_question motion_questionVarBuild = RecommendProto.motion_question.newBuilder().setQuestionId(RecommendProto.QUESTION_ID.forNumber(i2)).addAllAnswer(arrayList2).build();
                Intrinsics.checkNotNullExpressionValue(motion_questionVarBuild, "build(...)");
                arrayList.add(motion_questionVarBuild);
                i = i2;
            }
            long j = 1000;
            builderNewBuilder2.addAllAns(arrayList).setAnswerTimestamp((int) (System.currentTimeMillis() / j));
            Iterator<T> it = selectedAll.get(0).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((SelectItemDetail) next).getSelected()) {
                    break;
                }
            }
            SelectItemDetail selectItemDetail2 = (SelectItemDetail) next;
            builderNewBuilder.setVersion(1).setData((RecommendProto.question_naire) builderNewBuilder2.build()).setPInfo(RecommendProto.purpose_info.newBuilder().setPurposeValue(selectItemDetail2 != null ? selectItemDetail2.getIndex() : 1).setSourceValue(1).setModifyTimestamp((int) (System.currentTimeMillis() / j)).build()).build();
            f2b.o("GuideVM", "guideDataConvert2Device: questionnaire encoded");
        } catch (Exception e) {
            f2b.g("GuideVM", "guideDataConvert2Device: " + e.getMessage());
        }
        byte[] byteArray = builderNewBuilder.build().toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public final void u(@NotNull List<? extends List<SelectItemDetail>> selectedAll) {
        Intrinsics.checkNotNullParameter(selectedAll, "selectedAll");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), fw8.a.b("GuideVM"), null, new GuideVM$updateGuideState$1(this, selectedAll, null), 2, null);
    }
}
