package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.activity.ComponentActivity;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.health.network.core.BaseResponse;
import com.heytap.health.operations.bean.MedalListBean;
import com.heytap.health.sport.model.MovingGoal;
import com.heytap.sports.home.SportsHomeViewModel;
import com.heytap.sports.tabEdit.net.UserSportsConfigReq;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0011\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\tH&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H&¢\u0006\u0004\b\"\u0010#J\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010%\u001a\u00020$H&¢\u0006\u0004\b(\u0010)J+\u0010.\u001a\u00020\u00042\f\u0010*\u001a\b\u0012\u0004\u0012\u00020'0&2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+H'¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0010H&¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0010H&¢\u0006\u0004\b2\u00101J\u001d\u00105\u001a\b\u0012\u0004\u0012\u00020\u001c042\u0006\u00103\u001a\u00020\u0007H&¢\u0006\u0004\b5\u0010\u000bJ\u0017\u00108\u001a\u00020\u00042\u0006\u00107\u001a\u000206H&¢\u0006\u0004\b8\u00109J'\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00070;2\u0006\u00103\u001a\u00020\u00072\b\b\u0002\u0010:\u001a\u00020\u0007H&¢\u0006\u0004\b<\u0010=J\u000f\u0010?\u001a\u00020>H&¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\u00042\u0006\u0010B\u001a\u00020AH&¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020>H&¢\u0006\u0004\bE\u0010@J\u0018\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010G0FH¦@¢\u0006\u0004\bH\u0010IJ2\u0010M\u001a\b\u0012\u0004\u0012\u00020\u001c0F2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020J0\t2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020J0\tH¦@¢\u0006\u0004\bM\u0010NJ\u0011\u0010O\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\bO\u00101¨\u0006PÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/qfa;", "", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "toolbar", "", "o", "(Lcom/coui/appcompat/toolbar/COUIToolbar;)V", "", "visibleSeparator", "", TtmlNode.TAG_P, "(I)Ljava/util/List;", "Lcom/heytap/sports/home/SportsHomeViewModel;", "vm", "Landroidx/activity/ComponentActivity;", "lifecycleOwner", "Lcom/heytap/health/base/view/recyclercard/a;", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/sports/home/SportsHomeViewModel;Landroidx/activity/ComponentActivity;)Lcom/heytap/health/base/view/recyclercard/a;", "Lcom/oplus/aiunit/vision/g3l;", "b", "()Lcom/oplus/aiunit/vision/g3l;", "Landroidx/fragment/app/Fragment;", "c", "()Landroidx/fragment/app/Fragment;", "Lcom/heytap/health/operations/bean/MedalListBean;", "u", "()Ljava/util/List;", "", "dataReadType", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/heytap/databaseengine/model/TrackMetadataStat;", "Lcom/oplus/aiunit/vision/odk;", "q", "()Lcom/oplus/aiunit/vision/odk;", "Landroidx/fragment/app/FragmentActivity;", "act", "Landroidx/compose/runtime/MutableState;", "Lcom/oplus/aiunit/vision/e1l;", "f", "(Landroidx/fragment/app/FragmentActivity;)Landroidx/compose/runtime/MutableState;", "coachState", "Landroidx/lifecycle/LiveData;", "Lcom/oplus/aiunit/vision/ach;", "highOrderData", "k", "(Landroidx/compose/runtime/MutableState;Landroidx/lifecycle/LiveData;Landroidx/compose/runtime/Composer;I)V", "d", "()Lcom/heytap/health/base/view/recyclercard/a;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "sportMode", "", "g", "Lcom/heytap/health/sport/model/MovingGoal;", "movingGoal", "e", "(Lcom/heytap/health/sport/model/MovingGoal;)V", "version", "", "t", "(II)[Ljava/lang/Integer;", "", "r", "()Z", "Landroid/content/Context;", "context", CmcdData.STREAM_TYPE_LIVE, "(Landroid/content/Context;)V", "n", "Lcom/heytap/health/network/core/BaseResponse;", "Lcom/heytap/sports/tabEdit/net/UserSportsConfigReq$b;", "j", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/sports/tabEdit/net/UserSportsConfigReq$a;", "cardList", "hideCardList", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_MANIFEST, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public interface qfa {
    @NotNull
    TrackMetadataStat a(@NotNull String dataReadType);

    @Nullable
    SportsTabEnum b();

    @Nullable
    Fragment c();

    @NotNull
    com.heytap.health.base.view.recyclercard.a d();

    void e(@NotNull MovingGoal movingGoal);

    @NotNull
    MutableState<SportsHomeGeneralReviewBean> f(@NotNull FragmentActivity act);

    @NotNull
    List<String> g(int sportMode);

    @Nullable
    Object h(@NotNull List<UserSportsConfigReq.CardInfo> list, @NotNull List<UserSportsConfigReq.CardInfo> list2, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @NotNull
    com.heytap.health.base.view.recyclercard.a i();

    @Nullable
    Object j(@NotNull Continuation<? super BaseResponse<UserSportsConfigReq.QueryResult>> continuation);

    @Composable
    void k(@NotNull MutableState<SportsHomeGeneralReviewBean> mutableState, @NotNull LiveData<RunningHighOrderBean> liveData, @Nullable Composer composer, int i);

    void l(@NotNull Context context);

    @Nullable
    com.heytap.health.base.view.recyclercard.a m();

    boolean n();

    void o(@NotNull COUIToolbar toolbar);

    @NotNull
    List<Integer> p(int visibleSeparator);

    @NotNull
    odk q();

    boolean r();

    @NotNull
    com.heytap.health.base.view.recyclercard.a s(@Nullable SportsHomeViewModel vm, @NotNull ComponentActivity lifecycleOwner);

    @NotNull
    Integer[] t(int sportMode, int version);

    @NotNull
    List<MedalListBean> u();
}
