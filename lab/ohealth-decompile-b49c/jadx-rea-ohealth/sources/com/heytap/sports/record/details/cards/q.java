package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.health.account.AccountUserInfo;
import com.heytap.health.base.R$string;
import com.heytap.health.base.base.BaseViewSizeControl;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.record.details.vm.HeaderMapCardViewModel;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.oplus.aiunit.vision.SportHeadCardMainDataState;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.xt7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010%\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\"¨\u0006&"}, d2 = {"Lcom/heytap/sports/record/details/cards/q;", "Lcom/heytap/sports/record/details/cards/BaseRecordHeaderCard;", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "Lcom/heytap/databaseengine/model/SportMetaData;", "metaData", "<init>", "(Lcom/heytap/databaseengine/model/OneTimeSport;Lcom/heytap/databaseengine/model/SportMetaData;)V", "", "e", "()I", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "", "l0", "()Z", "f1", "(Landroid/content/Context;)V", "view", "c1", "(Landroid/view/View;)V", "e1", "()V", "Landroid/view/ViewGroup;", "e0", "Landroid/view/ViewGroup;", "mCardRootView", "Landroid/widget/ImageView;", "f0", "Landroid/widget/ImageView;", "ivPlayBt", "g0", "ivBackgroundImg", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeaderNoMapCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeaderNoMapCard.kt\ncom/heytap/sports/record/details/cards/HeaderNoMapCard\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,136:1\n1#2:137\n*E\n"})
/* loaded from: classes7.dex */
public final class q extends BaseRecordHeaderCard {

    /* renamed from: e0, reason: from kotlin metadata */
    @Nullable
    public ViewGroup mCardRootView;

    /* renamed from: f0, reason: from kotlin metadata */
    @Nullable
    public ImageView ivPlayBt;

    /* renamed from: g0, reason: from kotlin metadata */
    @Nullable
    public ImageView ivBackgroundImg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(@NotNull OneTimeSport oneTimeSport, @Nullable SportMetaData sportMetaData) {
        super(oneTimeSport, sportMetaData);
        Intrinsics.checkNotNullParameter(oneTimeSport, "oneTimeSport");
    }

    public static final Unit i1(q qVar, String str) {
        qVar.X().setValue(SportHeadCardMainDataState.b(qVar.X().getValue(), null, false, false, null, null, 0, null, false, null, str == null ? "" : str, null, null, null, false, null, null, false, false, 0, 0, 0, 0, null, 0L, null, 33553919, null));
        return Unit.INSTANCE;
    }

    public static final Unit j1() {
        u1.c().a("/sports/RecordDetailInstructionActivity").withString("type", "climb_floors").navigation();
        return Unit.INSTANCE;
    }

    public final void c1(View view) {
        f2b.g("HeaderNoMapCard", "playVideo() not yet implemented!");
        xt7.l(R$string.lib_base_network_error_and_tips);
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public int e() {
        return l0() ? R$layout.sports_activity_record_details_nomap_badminton_card : R$layout.sports_activity_record_details_nomap_card;
    }

    public final void e1() {
        ImageView imageView;
        SportChartDataViewModel viewModel;
        Integer fatMode;
        RunExtra runExtra = getRunExtra();
        if (runExtra != null && (fatMode = runExtra.getFatMode()) != null && fatMode.intValue() == 1) {
            ImageView imageView2 = this.ivBackgroundImg;
            if (imageView2 != null) {
                imageView2.setBackgroundResource(R$drawable.sports_record_header_fat_max_bg);
                return;
            }
            return;
        }
        ImageView imageView3 = this.ivBackgroundImg;
        Object background = imageView3 != null ? imageView3.getBackground() : null;
        super.S(background instanceof GradientDrawable ? (GradientDrawable) background : null, getMSportMode());
        if (!l0() || (imageView = this.ivBackgroundImg) == null || (viewModel = getViewModel()) == null) {
            return;
        }
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        viewModel.n0(context, imageView, "", com.heytap.health.sport.R$drawable.lib_base_record_default_image);
    }

    public final void f1(Context context) throws Resources.NotFoundException {
        J0(new Function1() { // from class: com.oplus.aiunit.vision.kr8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return com.heytap.sports.record.details.cards.q.i1(this.i, (String) obj);
            }
        });
        if (context != null) {
            n0(context, c0());
            f2b.o("HeaderNoMapCard", "mSummaryList.size = " + c0().size());
        }
        ImageView imageView = this.ivPlayBt;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.lr8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.c1(view);
                }
            });
        }
        if (getMSportMode() == 5) {
            k0().setValue(new Function0() { // from class: com.oplus.aiunit.vision.mr8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.heytap.sports.record.details.cards.q.j1();
                }
            });
            X().setValue(SportHeadCardMainDataState.b(X().getValue(), null, true, false, null, null, 0, null, false, null, null, null, null, null, false, null, null, false, false, 0, 0, 0, 0, null, 0L, null, 33554429, null));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.sports.record.details.cards.BaseRecordHeaderCard, com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) throws Resources.NotFoundException {
        super.k(context, cardView);
        if (cardView != null) {
            this.mCardRootView = (ViewGroup) cardView.findViewById(R$id.base_card_root);
            this.ivPlayBt = (ImageView) cardView.findViewById(R$id.iv_play_badminton);
            ComposeView composeView = (ComposeView) cardView.findViewById(R$id.sport_head_card_main_data_compose);
            if (composeView != null) {
                P0(composeView);
            }
            this.ivBackgroundImg = (ImageView) cardView.findViewById(R$id.card_background);
            e1();
        }
        AccountUserInfo mAccountUserInfo = getMAccountUserInfo();
        if (mAccountUserInfo != null) {
            M0(getMContext(), mAccountUserInfo);
        }
        f1(context);
        if (context instanceof FragmentActivity) {
            D0((LifecycleOwner) context, (HeaderMapCardViewModel) new ViewModelProvider((ViewModelStoreOwner) context).get(HeaderMapCardViewModel.class));
        }
        BaseViewSizeControl baseViewSizeControl = context instanceof BaseViewSizeControl ? (BaseViewSizeControl) context : null;
        if (baseViewSizeControl != null) {
            f2b.c("HeaderNoMapCard", "initView viewSizeControl");
            rlo.d(baseViewSizeControl, this.mCardRootView);
            rlo.f(baseViewSizeControl, this.ivBackgroundImg);
        }
    }

    @Override // com.heytap.sports.record.details.cards.BaseRecordHeaderCard
    public boolean l0() {
        return false;
    }
}
