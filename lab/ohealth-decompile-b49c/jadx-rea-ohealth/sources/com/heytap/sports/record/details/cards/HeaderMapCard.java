package com.heytap.sports.record.details.cards;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.RelativeSizeSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.platform.ComposeView;
import androidx.core.graphics.drawable.DrawableKt;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.google.android.gms.maps.model.LatLng;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.health.account.AccountUserInfo;
import com.heytap.health.base.base.BaseViewSizeControl;
import com.heytap.health.base.view.recyclercard.RecyclerCardController;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.sport.R$drawable;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.map.model.TrackPoint;
import com.heytap.sports.record.details.RecordDetailsActivity;
import com.heytap.sports.record.details.SkiFieldListFragment;
import com.heytap.sports.record.details.cards.HeaderMapCard;
import com.heytap.sports.record.details.cards.widget.MapContainer;
import com.heytap.sports.record.details.map.MapHelper;
import com.heytap.sports.record.details.vm.HeaderMapCardViewModel;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.heytap.sports.record.details.vm.SportRecordViewModel;
import com.heytap.sports.track.TrackAniActivity;
import com.oplus.aiunit.vision.SportHeadCardMainDataState;
import com.oplus.aiunit.vision.SportSummaryBean;
import com.oplus.aiunit.vision.bfk;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.ki8;
import com.oplus.aiunit.vision.kqi;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.o56;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.rfa;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.v56;
import com.oplus.aiunit.vision.vmn;
import com.oplus.aiunit.vision.zs9;
import com.support.dialog.R$style;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 q2\u00020\u0001:\u0001rB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u0016J\u000f\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u0016J?\u0010%\u001a\u001c\u0012\u0004\u0012\u00020 \u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020$\u0018\u00010#0\"2\u0006\u0010\t\u001a\u00020\b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\fH\u0002¢\u0006\u0004\b'\u0010\u0016J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J#\u0010+\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b+\u0010\u000eJ#\u0010,\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0017¢\u0006\u0004\b,\u0010\u000eJ\u000f\u0010-\u001a\u00020\fH\u0016¢\u0006\u0004\b-\u0010\u0016J\u0015\u0010.\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b.\u0010\u0014J\u0010\u0010/\u001a\u00020\fH\u0096@¢\u0006\u0004\b/\u0010\u001cJ\u000f\u00100\u001a\u00020\u0011H\u0016¢\u0006\u0004\b0\u00101J\u0012\u00103\u001a\u0004\u0018\u000102H\u0096@¢\u0006\u0004\b3\u0010\u001cJ\u0017\u00105\u001a\u00020\f2\u0006\u00104\u001a\u00020\u0011H\u0016¢\u0006\u0004\b5\u0010\u0014J\u000f\u00106\u001a\u00020\fH\u0016¢\u0006\u0004\b6\u0010\u0016J\u000f\u00107\u001a\u00020\fH\u0016¢\u0006\u0004\b7\u0010\u0016J\u000f\u00108\u001a\u00020\fH\u0016¢\u0006\u0004\b8\u0010\u0016J\u000f\u00109\u001a\u00020\fH\u0016¢\u0006\u0004\b9\u0010\u0016J\u0019\u0010<\u001a\u00020\f2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\fH\u0016¢\u0006\u0004\b>\u0010\u0016J\u000f\u0010?\u001a\u00020\u0011H\u0016¢\u0006\u0004\b?\u00101J\r\u0010@\u001a\u00020\f¢\u0006\u0004\b@\u0010\u0016J\u000f\u0010A\u001a\u00020\fH\u0016¢\u0006\u0004\bA\u0010\u0016J\u000f\u0010B\u001a\u00020\fH\u0016¢\u0006\u0004\bB\u0010\u0016J\u000f\u0010C\u001a\u00020\fH\u0016¢\u0006\u0004\bC\u0010\u0016J\r\u0010D\u001a\u00020\f¢\u0006\u0004\bD\u0010\u0016R\u0016\u0010G\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010J\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010L\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010KR\u0018\u0010P\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010R\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010OR\u0018\u0010U\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010\u0018\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010Z\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010KR\u0018\u0010[\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010KR\u0018\u0010]\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010KR\u0018\u0010_\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010KR\u0018\u0010c\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010e\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010KR\u0018\u0010g\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010KR\u0014\u0010k\u001a\u00020h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010o\u001a\u00020l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010p\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010F¨\u0006s"}, d2 = {"Lcom/heytap/sports/record/details/cards/HeaderMapCard;", "Lcom/heytap/sports/record/details/cards/BaseRecordHeaderCard;", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "Lcom/heytap/databaseengine/model/SportMetaData;", "metaData", "<init>", "(Lcom/heytap/databaseengine/model/OneTimeSport;Lcom/heytap/databaseengine/model/SportMetaData;)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "L1", "(Landroid/content/Context;Landroid/view/View;)V", "Q1", "(Landroid/view/View;)V", "", "forceHide", "t2", "(Z)V", "G1", "()V", "Landroid/view/ViewGroup;", "mapLayout", "K1", "(Landroid/content/Context;Landroid/view/ViewGroup;)V", "W1", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Y1", "v2", "", "", "countSet", "", "Lkotlin/Pair;", "", "C1", "(Landroid/content/Context;Ljava/util/List;)Ljava/util/Map;", "Z1", "", "e", "()I", "k", "S1", "X0", "s2", "K0", "m0", "()Z", "Landroid/graphics/Bitmap;", "g0", "visibility", "U0", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.STREAMING_FORMAT_HLS, "y0", "A0", "Landroid/os/Bundle;", "bundle", "u0", "(Landroid/os/Bundle;)V", "g", "W0", "B1", "x0", "w0", "B0", "r2", "e0", "Z", "mIsShowMap", "f0", "Landroid/graphics/Bitmap;", "sportBackgroundBitmap", "Landroid/view/View;", "ivMapTransparentBg", "Landroid/widget/ImageButton;", "h0", "Landroid/widget/ImageButton;", "mBtnBackOrigin", "i0", "mBtnChangeStyle", "j0", "Landroid/view/ViewGroup;", "mCardRootView", "Lcom/heytap/sports/record/details/cards/widget/MapContainer;", "k0", "Lcom/heytap/sports/record/details/cards/widget/MapContainer;", "l0", "mCardBg", "mDataLocation", "n0", "mDataLayout", "o0", "ivPlayer", "Lcom/heytap/sports/record/details/vm/HeaderMapCardViewModel;", "p0", "Lcom/heytap/sports/record/details/vm/HeaderMapCardViewModel;", "mHeaderViewModel", "q0", "mapIconButtonGroup", "r0", "mNoTrackGV", "Lcom/oplus/aiunit/vision/zs9;", "s0", "Lcom/oplus/aiunit/vision/zs9;", "mMapHelper", "Lcom/oplus/aiunit/vision/vmn;", "t0", "Lcom/oplus/aiunit/vision/vmn;", "trackAniData", "skiFieldVisibleBeforeShot", "v0", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeaderMapCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeaderMapCard.kt\ncom/heytap/sports/record/details/cards/HeaderMapCard\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,583:1\n1#2:584\n1869#3,2:585\n*S KotlinDebug\n*F\n+ 1 HeaderMapCard.kt\ncom/heytap/sports/record/details/cards/HeaderMapCard\n*L\n471#1:585,2\n*E\n"})
/* loaded from: classes7.dex */
public class HeaderMapCard extends BaseRecordHeaderCard {
    public static final int w0 = 8;

    /* renamed from: e0, reason: from kotlin metadata */
    public boolean mIsShowMap;

    /* renamed from: f0, reason: from kotlin metadata */
    @Nullable
    public Bitmap sportBackgroundBitmap;

    /* renamed from: g0, reason: from kotlin metadata */
    @Nullable
    public View ivMapTransparentBg;

    /* renamed from: h0, reason: from kotlin metadata */
    @Nullable
    public ImageButton mBtnBackOrigin;

    /* renamed from: i0, reason: from kotlin metadata */
    @Nullable
    public ImageButton mBtnChangeStyle;

    /* renamed from: j0, reason: from kotlin metadata */
    @Nullable
    public ViewGroup mCardRootView;

    /* renamed from: k0, reason: from kotlin metadata */
    @Nullable
    public MapContainer mapLayout;

    /* renamed from: l0, reason: from kotlin metadata */
    @Nullable
    public View mCardBg;

    /* renamed from: m0, reason: from kotlin metadata */
    @Nullable
    public View mDataLocation;

    /* renamed from: n0, reason: from kotlin metadata */
    @Nullable
    public View mDataLayout;

    /* renamed from: o0, reason: from kotlin metadata */
    @Nullable
    public View ivPlayer;

    /* renamed from: p0, reason: from kotlin metadata */
    @Nullable
    public HeaderMapCardViewModel mHeaderViewModel;

    /* renamed from: q0, reason: from kotlin metadata */
    @Nullable
    public View mapIconButtonGroup;

    /* renamed from: r0, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public View mNoTrackGV;

    /* renamed from: s0, reason: from kotlin metadata */
    @NotNull
    public final zs9 mMapHelper;

    /* renamed from: t0, reason: from kotlin metadata */
    @NotNull
    public vmn trackAniData;

    /* renamed from: u0, reason: from kotlin metadata */
    public boolean skiFieldVisibleBeforeShot;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public b(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderMapCard(@NotNull OneTimeSport oneTimeSport, @Nullable SportMetaData sportMetaData) {
        super(oneTimeSport, sportMetaData);
        Intrinsics.checkNotNullParameter(oneTimeSport, "oneTimeSport");
        this.mIsShowMap = true;
        this.mMapHelper = new MapHelper(getMOneTimeSport());
        this.trackAniData = new vmn(0L, null, null, null, null, 0.0f, 0.0f, null, null, null, 0, null, null, null, null, null, null, null, null, 524287, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object D1(HeaderMapCard headerMapCard, Continuation<? super Bitmap> continuation) {
        HeaderMapCard$getMapScreenShot$1 headerMapCard$getMapScreenShot$1;
        HeaderMapCard headerMapCard2;
        if (continuation instanceof HeaderMapCard$getMapScreenShot$1) {
            headerMapCard$getMapScreenShot$1 = (HeaderMapCard$getMapScreenShot$1) continuation;
            int i = headerMapCard$getMapScreenShot$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                headerMapCard$getMapScreenShot$1.label = i - Integer.MIN_VALUE;
            } else {
                headerMapCard$getMapScreenShot$1 = new HeaderMapCard$getMapScreenShot$1(headerMapCard, continuation);
            }
        }
        Object objJ = headerMapCard$getMapScreenShot$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = headerMapCard$getMapScreenShot$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objJ);
            headerMapCard.T0(null);
            zs9 zs9Var = headerMapCard.mMapHelper;
            headerMapCard$getMapScreenShot$1.L$0 = headerMapCard;
            headerMapCard$getMapScreenShot$1.L$1 = headerMapCard;
            headerMapCard$getMapScreenShot$1.label = 1;
            objJ = zs9Var.j(headerMapCard$getMapScreenShot$1);
            if (objJ == coroutine_suspended) {
                return coroutine_suspended;
            }
            headerMapCard2 = headerMapCard;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            headerMapCard = (HeaderMapCard) headerMapCard$getMapScreenShot$1.L$1;
            headerMapCard2 = (HeaderMapCard) headerMapCard$getMapScreenShot$1.L$0;
            ResultKt.throwOnFailure(objJ);
        }
        headerMapCard.T0((Bitmap) objJ);
        return headerMapCard2.getMapBitmap();
    }

    public static final Unit H1(HeaderMapCard headerMapCard, String str) {
        headerMapCard.X().setValue(SportHeadCardMainDataState.b(headerMapCard.X().getValue(), null, false, false, null, null, 0, null, false, null, str == null ? "" : str, null, null, null, false, null, null, false, false, 0, 0, 0, 0, null, 0L, null, 33553919, null));
        return Unit.INSTANCE;
    }

    public static final Unit N1(HeaderMapCard headerMapCard, Context context, kqi kqiVar) {
        if (kqiVar != null) {
            MutableState<SportHeadCardMainDataState> mutableStateX = headerMapCard.X();
            SportHeadCardMainDataState value = headerMapCard.X().getValue();
            String name = kqiVar.getName();
            if (name == null) {
                name = context.getString(R$string.sports_record_detail_skifield_pannal_title);
                Intrinsics.checkNotNullExpressionValue(name, "getString(...)");
            }
            mutableStateX.setValue(SportHeadCardMainDataState.b(value, null, false, false, null, null, 0, null, false, null, null, null, null, null, false, name, ml0.o(context) ? kqiVar.getDarkIcon() : kqiVar.getLightIcon(), false, false, 0, 0, 0, 0, null, 0L, null, 33505279, null));
            headerMapCard.V0(kqiVar);
            pqc.a().a("moduleid", 4).a("element", kqiVar.getName()).b();
        } else {
            headerMapCard.V0(null);
            MutableState<SportHeadCardMainDataState> mutableStateX2 = headerMapCard.X();
            SportHeadCardMainDataState value2 = headerMapCard.X().getValue();
            String string = context.getString(R$string.sports_record_detail_skifield_pannal_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            mutableStateX2.setValue(SportHeadCardMainDataState.b(value2, null, false, false, null, null, 0, null, false, null, null, null, null, null, false, string, "", false, false, 0, 0, 0, 0, null, 0L, null, 33505279, null));
        }
        return Unit.INSTANCE;
    }

    public static final void R1(HeaderMapCard headerMapCard, View view) {
        SportRecordViewModel mSportRecordViewModel = headerMapCard.getMSportRecordViewModel();
        if (mSportRecordViewModel != null) {
            mSportRecordViewModel.a0();
        }
        pqc.a().c("moduleid", 3);
    }

    public static final boolean U1(HeaderMapCard headerMapCard, View view, MotionEvent event) {
        RecyclerView recyclerViewL;
        Intrinsics.checkNotNullParameter(event, "event");
        if (headerMapCard.getMContext() instanceof RecordDetailsActivity) {
            Context mContext = headerMapCard.getMContext();
            Intrinsics.checkNotNull(mContext, "null cannot be cast to non-null type com.heytap.sports.record.details.RecordDetailsActivity");
            RecyclerCardController cardController = ((RecordDetailsActivity) mContext).getCardController();
            if (cardController != null && (recyclerViewL = cardController.l()) != null) {
                recyclerViewL.requestDisallowInterceptTouchEvent(event.getAction() == 3);
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object X1(HeaderMapCard headerMapCard, Continuation<? super Unit> continuation) {
        HeaderMapCard$resetMap$1 headerMapCard$resetMap$1;
        if (continuation instanceof HeaderMapCard$resetMap$1) {
            headerMapCard$resetMap$1 = (HeaderMapCard$resetMap$1) continuation;
            int i = headerMapCard$resetMap$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                headerMapCard$resetMap$1.label = i - Integer.MIN_VALUE;
            } else {
                headerMapCard$resetMap$1 = new HeaderMapCard$resetMap$1(headerMapCard, continuation);
            }
        }
        Object obj = headerMapCard$resetMap$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = headerMapCard$resetMap$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zs9 zs9Var = headerMapCard.mMapHelper;
            headerMapCard$resetMap$1.L$0 = SpillingKt.nullOutSpilledVariable(headerMapCard);
            headerMapCard$resetMap$1.label = 1;
            if (zs9Var.g(headerMapCard$resetMap$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        f2b.g("HeaderMapCard", "not yet implemented");
        return Unit.INSTANCE;
    }

    public static final void d2(HeaderMapCard headerMapCard, View v) {
        List<String> listMutableListOf;
        String clientDataId;
        Intrinsics.checkNotNullParameter(v, "v");
        List<TrackPoint> listE = headerMapCard.mMapHelper.e();
        if (headerMapCard.trackAniData.g() == null) {
            f2b.o("HeaderMapCard", "track_diy ---- > origin: " + (listE != null ? Integer.valueOf(listE.size()) : null));
            iin.e(v.getContext().getString(R$string.sports_track_record_no_support3));
            pqc.a().a("moduleid", 2).b();
            return;
        }
        SportMetaData mTrackMetaData = headerMapCard.getMTrackMetaData();
        if ((mTrackMetaData != null ? mTrackMetaData.getTotalDistance() : 0) < 1000) {
            List<LatLng> listG = headerMapCard.trackAniData.g();
            int size = listG != null ? listG.size() : 0;
            SportMetaData mTrackMetaData2 = headerMapCard.getMTrackMetaData();
            long jMax = Math.max(((mTrackMetaData2 != null ? mTrackMetaData2.getTotalTime() : 0L) / 1000) / 4, 16L);
            f2b.o("HeaderMapCard", "track_diy ----num LatLng list: " + size + " > origin: " + (listE != null ? Integer.valueOf(listE.size()) : null) + " minimumSize:" + jMax);
            if (size < jMax) {
                iin.e(v.getContext().getString(R$string.sports_track_record_no_support3));
                return;
            }
        }
        AccountUserInfo mAccountUserInfo = headerMapCard.getMAccountUserInfo();
        if (mAccountUserInfo != null) {
            vmn vmnVar = headerMapCard.trackAniData;
            String avatarUrl = mAccountUserInfo.avatarUrl;
            Intrinsics.checkNotNullExpressionValue(avatarUrl, "avatarUrl");
            vmnVar.t(avatarUrl);
            vmn vmnVar2 = headerMapCard.trackAniData;
            String userName = mAccountUserInfo.userName;
            Intrinsics.checkNotNullExpressionValue(userName, "userName");
            vmnVar2.J(userName);
        }
        SportMetaData mTrackMetaData3 = headerMapCard.getMTrackMetaData();
        if (mTrackMetaData3 != null) {
            headerMapCard.trackAniData.v(mTrackMetaData3.getTotalDistance());
            headerMapCard.trackAniData.D((float) ((mTrackMetaData3.getAvgPace() == 0 ? AudioStats.AUDIO_AMPLITUDE_NONE : 1 / (mTrackMetaData3.getAvgPace() / 3600.0d)) * 3.6d));
            headerMapCard.trackAniData.w(mTrackMetaData3.getTotalTime());
            vmn vmnVar3 = headerMapCard.trackAniData;
            String str = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(new Date(headerMapCard.getMStartTime()));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            vmnVar3.I(str);
        }
        if (headerMapCard.getMSportMode() == 705) {
            listMutableListOf = CollectionsKt.mutableListOf("ski_duration", "trip_count", "calories");
        } else {
            listMutableListOf = CollectionsKt.mutableListOf("duration", headerMapCard.getMSportMode() == 3 ? "avg_speed" : Element.ELEMENT_NAME_AVG_PACE, "calories");
        }
        Context context = v.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Map<String, Pair<String, CharSequence>> mapC1 = headerMapCard.C1(context, listMutableListOf);
        headerMapCard.trackAniData.z(mapC1.get(listMutableListOf.get(0)));
        headerMapCard.trackAniData.A(mapC1.get(listMutableListOf.get(1)));
        headerMapCard.trackAniData.C(mapC1.get(listMutableListOf.get(2)));
        vmn vmnVar4 = headerMapCard.trackAniData;
        String clientDataId2 = headerMapCard.getMOneTimeSport().getClientDataId();
        if (clientDataId2 == null || clientDataId2.length() == 0) {
            clientDataId = String.valueOf(headerMapCard.getMOneTimeSport().getStartTimestamp());
        } else {
            clientDataId = headerMapCard.getMOneTimeSport().getClientDataId();
            Intrinsics.checkNotNullExpressionValue(clientDataId, "getClientDataId(...)");
        }
        vmnVar4.u(clientDataId);
        Intent intent = new Intent(headerMapCard.getMContext(), (Class<?>) TrackAniActivity.class);
        com.heytap.sports.track.e.b(headerMapCard.trackAniData);
        Context mContext = headerMapCard.getMContext();
        if (mContext != null) {
            mContext.startActivity(intent);
        }
    }

    public static final Unit h2(HeaderMapCard headerMapCard, List list) {
        headerMapCard.trackAniData.s(list);
        return Unit.INSTANCE;
    }

    public static final Unit i2(HeaderMapCard headerMapCard, List list) {
        headerMapCard.trackAniData.x(list);
        return Unit.INSTANCE;
    }

    public static final Unit m2(HeaderMapCard headerMapCard, List list) {
        headerMapCard.trackAniData.G(list);
        return Unit.INSTANCE;
    }

    public static final Unit n2(HeaderMapCard headerMapCard, List list) {
        headerMapCard.trackAniData.E(list);
        return Unit.INSTANCE;
    }

    public static final Unit o2(HeaderMapCard headerMapCard, List list) {
        headerMapCard.trackAniData.B(list);
        return Unit.INSTANCE;
    }

    public static final Unit p2(HeaderMapCard headerMapCard, List list) {
        headerMapCard.trackAniData.H(list);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sports.record.details.cards.BaseRecordHeaderCard
    public void A0() {
        this.mMapHelper.onStop();
    }

    @Override // com.heytap.sports.record.details.cards.BaseRecordHeaderCard
    public void B0() {
        Drawable drawable;
        super.B0();
        MapContainer mapContainer = this.mapLayout;
        if (mapContainer != null) {
            Bitmap mapBitmap = getMapBitmap();
            if (mapBitmap == null && (mapBitmap = this.sportBackgroundBitmap) == null) {
                Context mContext = getMContext();
                mapBitmap = null;
                if (mContext != null && (drawable = AppCompatResources.getDrawable(mContext, R$drawable.lib_base_record_default_image)) != null) {
                    mapBitmap = DrawableKt.toBitmap$default(drawable, 0, 0, null, 7, null);
                }
            }
            mapContainer.setMapBitmap(mapBitmap);
        }
    }

    public final void B1() {
        List<TrackPoint> listE;
        Context mContext = getMContext();
        if (mContext == null || (listE = this.mMapHelper.e()) == null) {
            return;
        }
        String strA = new ki8().a(mContext, listE);
        if (strA.length() == 0) {
            iin.e("没有轨迹点，无法生成GPX文件");
            return;
        }
        new COUIAlertDialogBuilder(mContext, R$style.COUIAlertDialog_Center).setTitle("生成gpx文件成功").setMessage("存储路径:" + strA).setCancelable(true).show();
    }

    public final Map<String, Pair<String, CharSequence>> C1(Context context, List<String> countSet) {
        String strInvoke;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (SportSummaryBean sportSummaryBean : c0()) {
            if (countSet.contains(sportSummaryBean.getShareName()) && !linkedHashMap.keySet().contains(sportSummaryBean.getShareName())) {
                String shareName = sportSummaryBean.getShareName();
                String strInvoke2 = sportSummaryBean.o().invoke(context, Integer.valueOf(sportSummaryBean.getQuantity()));
                String strInvoke3 = sportSummaryBean.p().invoke(context, Integer.valueOf(sportSummaryBean.getQuantity()));
                if (strInvoke3.length() == 0) {
                    strInvoke = sportSummaryBean.q().invoke(context, Integer.valueOf(sportSummaryBean.getQuantity()));
                } else {
                    SpannableString spannableString = new SpannableString(((Object) sportSummaryBean.q().invoke(context, Integer.valueOf(sportSummaryBean.getQuantity()))) + strInvoke3);
                    MatchResult matchResultFind$default = Regex.find$default(new Regex("[^0-9|'|.|\"]+"), spannableString, 0, 2, null);
                    IntRange range = matchResultFind$default != null ? matchResultFind$default.getRange() : null;
                    if (range != null) {
                        spannableString.setSpan(new RelativeSizeSpan(0.4f), range.getFirst(), range.getLast() + 1, 33);
                    }
                    strInvoke = spannableString;
                }
                linkedHashMap.put(shareName, TuplesKt.to(strInvoke2, strInvoke));
            }
        }
        return linkedHashMap;
    }

    public final void G1() {
        J0(new Function1() { // from class: com.oplus.aiunit.vision.zq8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HeaderMapCard.H1(this.i, (String) obj);
            }
        });
    }

    @Override // com.heytap.sports.record.details.cards.BaseRecordHeaderCard
    @Nullable
    public Object K0(@NotNull Continuation<? super Unit> continuation) {
        return X1(this, continuation);
    }

    public final void K1(Context context, ViewGroup mapLayout) {
        LifecycleCoroutineScope lifecycleCoroutineScopeT = t();
        if (lifecycleCoroutineScopeT != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScopeT, null, null, new HeaderMapCard$initMapView$1(this, mapLayout, context, null), 3, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L1(final Context context, View cardView) {
        LiveData<kqi> liveDataP;
        if (rfa.a().n() && Intrinsics.areEqual("merge", getMOneTimeSport().getDeviceType()) && 705 == getMOneTimeSport().getSportMode()) {
            MutableState<SportHeadCardMainDataState> mutableStateX = X();
            SportHeadCardMainDataState value = X().getValue();
            String string = context.getString(R$string.sports_record_detail_skifield_pannal_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            mutableStateX.setValue(SportHeadCardMainDataState.b(value, null, false, false, null, null, 0, null, false, null, null, null, null, null, true, string, "", false, false, 0, 0, 0, 0, null, 0L, null, 33497087, null));
            HeaderMapCardViewModel headerMapCardViewModel = this.mHeaderViewModel;
            if (headerMapCardViewModel == null || (liveDataP = headerMapCardViewModel.p()) == null) {
                return;
            }
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            liveDataP.observe((LifecycleOwner) context, new b(new Function1() { // from class: com.oplus.aiunit.vision.ir8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HeaderMapCard.N1(this.i, context, (kqi) obj);
                }
            }));
        }
    }

    public final void Q1(View cardView) {
        if (Intrinsics.areEqual("merge", getMOneTimeSport().getDeviceType()) || Intrinsics.areEqual(o56.i, getMOneTimeSport().getDeviceType()) || 705 != getMOneTimeSport().getSportMode()) {
            return;
        }
        View viewA = a(cardView, R$id.btn_ski_merge);
        viewA.setVisibility(0);
        viewA.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.hr8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HeaderMapCard.R1(this.i, view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ClickableViewAccessibility"})
    public void S1(@Nullable Context context, @Nullable View cardView) throws Resources.NotFoundException {
        RecyclerCardController cardController;
        RecyclerView recyclerViewL;
        Integer fatMode;
        View view;
        View viewA = a(cardView, R$id.base_card_root);
        Intrinsics.checkNotNull(viewA, "null cannot be cast to non-null type android.view.ViewGroup");
        this.mCardRootView = (ViewGroup) viewA;
        View viewA2 = a(cardView, R$id.rl_map);
        Intrinsics.checkNotNull(viewA2, "null cannot be cast to non-null type com.heytap.sports.record.details.cards.widget.MapContainer");
        this.mapLayout = (MapContainer) viewA2;
        this.mCardBg = a(cardView, R$id.card_background);
        this.mDataLocation = a(cardView, R$id.rl_user_data_location);
        int i = R$id.sport_head_card_main_data_compose;
        this.mDataLayout = a(cardView, i);
        this.mNoTrackGV = a(cardView, R$id.tv_no_track_but_permission);
        this.mapIconButtonGroup = a(cardView, R$id.map_icon);
        View viewA3 = a(cardView, R$id.btn_back_to_origin);
        Intrinsics.checkNotNull(viewA3, "null cannot be cast to non-null type android.widget.ImageButton");
        this.mBtnBackOrigin = (ImageButton) viewA3;
        View viewA4 = a(cardView, R$id.btn_change_style);
        Intrinsics.checkNotNull(viewA4, "null cannot be cast to non-null type android.widget.ImageButton");
        this.mBtnChangeStyle = (ImageButton) viewA4;
        View viewA5 = a(cardView, i);
        ComposeView composeView = viewA5 instanceof ComposeView ? (ComposeView) viewA5 : null;
        if (composeView != null) {
            P0(composeView);
        }
        this.ivPlayer = a(cardView, R$id.iv_track_play);
        this.ivMapTransparentBg = a(cardView, R$id.fl_data_card);
        if (cardView != null) {
            if (context != 0) {
                L1(context, cardView);
            }
            Q1(cardView);
        }
        boolean zA = this.mMapHelper.a();
        if (context != 0) {
            if (zA) {
                s2(false);
                K1(context, this.mapLayout);
            } else {
                Y1();
            }
        }
        G1();
        if (context != 0) {
            n0(context, c0());
        }
        View view2 = this.mDataLayout;
        if (view2 != null) {
            view2.setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.gr8
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view3, MotionEvent motionEvent) {
                    return HeaderMapCard.U1(this.i, view3, motionEvent);
                }
            });
        }
        RunExtra runExtra = getRunExtra();
        if (runExtra != null && (fatMode = runExtra.getFatMode()) != null && fatMode.intValue() == 1 && (view = this.mCardBg) != null) {
            view.setBackgroundResource(com.heytap.sports.R$drawable.sports_record_header_fat_max_bg);
        }
        BaseViewSizeControl baseViewSizeControl = context instanceof BaseViewSizeControl ? (BaseViewSizeControl) context : null;
        if (baseViewSizeControl != null) {
            f2b.c("HeaderMapCard", "initView viewSizeControl");
            rlo.d(baseViewSizeControl, this.mCardRootView);
            rlo.f(baseViewSizeControl, this.mapLayout);
            rlo.f(baseViewSizeControl, this.ivMapTransparentBg);
            rlo.f(baseViewSizeControl, this.mCardBg);
        }
        RecordDetailsActivity recordDetailsActivity = context instanceof RecordDetailsActivity ? (RecordDetailsActivity) context : null;
        if (recordDetailsActivity == null || (cardController = recordDetailsActivity.getCardController()) == null || (recyclerViewL = cardController.l()) == null) {
            return;
        }
        recyclerViewL.addOnItemTouchListener(new RecyclerView.SimpleOnItemTouchListener() { // from class: com.heytap.sports.record.details.cards.HeaderMapCard$initView$6
            @Override // androidx.recyclerview.widget.RecyclerView.SimpleOnItemTouchListener, androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
                Intrinsics.checkNotNullParameter(rv, "rv");
                Intrinsics.checkNotNullParameter(e, "e");
                View viewFindChildViewUnder = rv.findChildViewUnder(e.getX(), e.getY());
                View viewFindViewById = viewFindChildViewUnder != null ? viewFindChildViewUnder.findViewById(R$id.rl_map) : null;
                View view3 = this.a.mDataLocation;
                int height = view3 != null ? view3.getHeight() : 0;
                f2b.c("HeaderMapCard", "onInterceptTouchEvent: e->y:" + e.getY() + " maxY:" + height);
                if (viewFindViewById != null && e.getY() <= height && this.a.mMapHelper.a()) {
                    Intrinsics.checkNotNull(viewFindChildViewUnder, "null cannot be cast to non-null type android.view.ViewGroup");
                    ((ViewGroup) viewFindChildViewUnder).requestDisallowInterceptTouchEvent(true);
                }
                return super.onInterceptTouchEvent(rv, e);
            }
        });
    }

    @Override // com.heytap.sports.record.details.cards.BaseRecordHeaderCard
    public void U0(boolean visibility) {
        boolean z;
        if (this.mIsShowMap == visibility) {
            return;
        }
        if (visibility) {
            this.mMapHelper.c();
            z = true;
        } else {
            this.mMapHelper.d();
            z = false;
        }
        this.mIsShowMap = z;
    }

    @Override // com.heytap.sports.record.details.cards.BaseRecordHeaderCard
    public boolean W0() {
        return false;
    }

    public final Object W1(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new HeaderMapCard$prepareTrackVideoData$2(this, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.heytap.sports.record.details.cards.BaseRecordHeaderCard
    public void X0() {
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = new COUIBottomSheetDialogFragment();
        SkiFieldListFragment skiFieldListFragment = new SkiFieldListFragment();
        kqi skiField = getSkiField();
        if (skiField != null) {
            Bundle bundle = new Bundle();
            bundle.putString(SkiFieldListFragment.ARGUMENTS_KEY_FIELD_NAME, skiField.getName());
            skiFieldListFragment.setArguments(bundle);
        }
        cOUIBottomSheetDialogFragment.setMainPanelFragment(skiFieldListFragment);
        Context mContext = getMContext();
        Intrinsics.checkNotNull(mContext, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        cOUIBottomSheetDialogFragment.show(((FragmentActivity) mContext).getSupportFragmentManager(), "");
    }

    public final void Y1() {
        this.mIsShowMap = false;
        MapContainer mapContainer = this.mapLayout;
        if (mapContainer != null) {
            mapContainer.setVisibility(8);
        }
        s2(false);
    }

    public final void Z1() {
        SportChartDataViewModel viewModel;
        LiveData<List<TimeStampedData>> liveDataF;
        View view = this.ivPlayer;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.ivPlayer;
        if (view2 != null) {
            view2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.yq8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    HeaderMapCard.d2(this.i, view3);
                }
            });
        }
        LifecycleOwner lifecycleOwner = (LifecycleOwner) getMContext();
        if (lifecycleOwner == null || (viewModel = getViewModel()) == null) {
            return;
        }
        if (v56.a.a(getMOneTimeSport().getDeviceType()) && (liveDataF = viewModel.F()) != null) {
            liveDataF.observe(lifecycleOwner, new b(new Function1() { // from class: com.oplus.aiunit.vision.ar8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HeaderMapCard.h2(this.i, (List) obj);
                }
            }));
        }
        LiveData<List<TimeStampedData>> liveDataQ = viewModel.Q();
        if (liveDataQ != null) {
            liveDataQ.observe(lifecycleOwner, new b(new Function1() { // from class: com.oplus.aiunit.vision.br8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HeaderMapCard.i2(this.i, (List) obj);
                }
            }));
        }
        LiveData<List<TimeStampedData>> liveDataE0 = viewModel.e0();
        if (liveDataE0 != null) {
            liveDataE0.observe(lifecycleOwner, new b(new Function1() { // from class: com.oplus.aiunit.vision.cr8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HeaderMapCard.m2(this.i, (List) obj);
                }
            }));
        }
        if (bfk.i(getMSportMode()) || 705 == getMSportMode()) {
            LiveData<List<TimeStampedData>> liveDataS = viewModel.S();
            if (liveDataS != null) {
                liveDataS.observe(lifecycleOwner, new b(new Function1() { // from class: com.oplus.aiunit.vision.dr8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HeaderMapCard.n2(this.i, (List) obj);
                    }
                }));
            }
        } else {
            LiveData<List<TimeStampedData>> liveDataU = viewModel.U();
            if (liveDataU != null) {
                liveDataU.observe(lifecycleOwner, new b(new Function1() { // from class: com.oplus.aiunit.vision.er8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HeaderMapCard.o2(this.i, (List) obj);
                    }
                }));
            }
        }
        LiveData<List<TimeStampedData>> liveDataF0 = viewModel.f0();
        if (liveDataF0 != null) {
            liveDataF0.observe(lifecycleOwner, new b(new Function1() { // from class: com.oplus.aiunit.vision.fr8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HeaderMapCard.p2(this.i, (List) obj);
                }
            }));
        }
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public int e() {
        return R$layout.sports_activity_record_details_mapview_card;
    }

    @Override // com.heytap.sports.record.details.cards.BaseRecordHeaderCard, com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void g() {
        super.g();
        this.mMapHelper.onDestroy();
        f2b.c("HeaderMapCard", "onDestory: ");
    }

    @Override // com.heytap.sports.record.details.cards.BaseRecordHeaderCard
    @Nullable
    public Object g0(@NotNull Continuation<? super Bitmap> continuation) {
        return D1(this, continuation);
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void h() {
        super.h();
        this.mMapHelper.onPause();
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void i() {
        super.i();
        this.mMapHelper.onResume();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.sports.record.details.cards.BaseRecordHeaderCard, com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        super.k(context, cardView);
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        HeaderMapCardViewModel headerMapCardViewModel = (HeaderMapCardViewModel) new ViewModelProvider((FragmentActivity) context).get(HeaderMapCardViewModel.class);
        this.mHeaderViewModel = headerMapCardViewModel;
        if (headerMapCardViewModel != null) {
            headerMapCardViewModel.r(getMSportMode());
        }
        try {
            S1(context, cardView);
            D0((LifecycleOwner) context, this.mHeaderViewModel);
            v2();
        } catch (Exception e) {
            f2b.c("HeaderMapCard", "renderView: " + e.getMessage());
        }
    }

    @Override // com.heytap.sports.record.details.cards.BaseRecordHeaderCard
    public boolean m0() {
        return this.mMapHelper.a();
    }

    public final void r2() {
        this.mMapHelper.k();
    }

    public final void s2(boolean forceHide) {
        ViewGroup.LayoutParams layoutParams;
        if (this.mMapHelper.a()) {
            return;
        }
        View view = this.mDataLocation;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.height = oth.a(getMContext(), 132.0f);
        }
        View view2 = this.mCardBg;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        if (forceHide) {
            View view3 = this.mNoTrackGV;
            if (view3 != null) {
                view3.setVisibility(8);
                return;
            }
            return;
        }
        View view4 = this.mNoTrackGV;
        if (view4 != null) {
            view4.setVisibility(0);
        }
    }

    public final void t2(boolean forceHide) {
        if (!forceHide) {
            if (this.skiFieldVisibleBeforeShot) {
                X().setValue(SportHeadCardMainDataState.b(X().getValue(), null, false, false, null, null, 0, null, false, null, null, null, null, null, true, null, null, false, false, 0, 0, 0, 0, null, 0L, null, 33546239, null));
                this.skiFieldVisibleBeforeShot = false;
                return;
            }
            return;
        }
        boolean showSkiField = X().getValue().getShowSkiField();
        this.skiFieldVisibleBeforeShot = showSkiField;
        if (showSkiField) {
            X().setValue(SportHeadCardMainDataState.b(X().getValue(), null, false, false, null, null, 0, null, false, null, null, null, null, null, false, null, null, false, false, 0, 0, 0, 0, null, 0L, null, 33546239, null));
        }
    }

    @Override // com.heytap.sports.record.details.cards.BaseRecordHeaderCard
    public void u0(@Nullable Bundle bundle) {
        this.mMapHelper.onSaveInstanceState(bundle);
    }

    public final void v2() {
        LifecycleCoroutineScope lifecycleCoroutineScopeT = t();
        if (lifecycleCoroutineScopeT != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScopeT, null, null, new HeaderMapCard$uploadSportBackground$1(this, null), 3, null);
        }
    }

    @Override // com.heytap.sports.record.details.cards.BaseRecordHeaderCard
    public void w0() {
        super.w0();
        View view = this.mapIconButtonGroup;
        if (view != null) {
            view.setVisibility(0);
        }
        s2(false);
        t2(false);
        T0(null);
        MapContainer mapContainer = this.mapLayout;
        if (mapContainer != null) {
            mapContainer.setMapBitmap(null);
        }
    }

    @Override // com.heytap.sports.record.details.cards.BaseRecordHeaderCard
    public void x0() {
        super.x0();
        View view = this.mapIconButtonGroup;
        if (view != null) {
            view.setVisibility(8);
        }
        s2(true);
        t2(true);
    }

    @Override // com.heytap.sports.record.details.cards.BaseRecordHeaderCard
    public void y0() {
        this.mMapHelper.onStart();
    }
}
