package com.heytap.health.watchface.business.creation.category.template.fragment;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.scrollview.COUIScrollView;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.view.ColorPickerView;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity;
import com.heytap.health.watchface.business.creation.category.template.TemplateEditPresenter;
import com.heytap.health.watchface.business.creation.category.template.fragment.BaseTemplateTabFragment;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel;
import com.oplus.aiunit.vision.TemplateUiSection;
import com.oplus.aiunit.vision.hen;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.n7n;
import com.oplus.aiunit.vision.qnm;
import com.oplus.aiunit.vision.qym;
import com.oplus.aiunit.vision.rpp;
import com.oplus.aiunit.vision.wuh;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u0000 D2\u00020\u0001:\u0001EB\u0011\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0004¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0014¢\u0006\u0004\b \u0010!J\u0011\u0010#\u001a\u0004\u0018\u00010\"H\u0014¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0019H\u0004¢\u0006\u0004\b%\u0010\u001dJ\u0010\u0010&\u001a\u00020\u0006H\u0084@¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0006H\u0084@¢\u0006\u0004\b(\u0010'J)\u0010.\u001a\u00020\u00192\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020\u0002H\u0004¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u0015H\u0004¢\u0006\u0004\b0\u00101R\u001b\u00107\u001a\u0002028DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0014\u0010;\u001a\u0002088DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0016\u0010?\u001a\u0004\u0018\u00010<8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0016\u0010C\u001a\u0004\u0018\u00010@8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006F"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/BaseTemplateTabFragment;", "Landroidx/fragment/app/Fragment;", "", "contentLayoutId", "<init>", "(I)V", "", "F0", "()Z", "Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/a;", "q0", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/a;", "Lcom/oplus/aiunit/vision/hen;", "H0", "()Lcom/oplus/aiunit/vision/hen;", "Lcom/oplus/aiunit/vision/n7n;", "G0", "()Lcom/oplus/aiunit/vision/n7n;", "Lcom/oplus/aiunit/vision/rpp;", "I0", "()Lcom/oplus/aiunit/vision/rpp;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "r0", "()V", "", "Lcom/oplus/aiunit/vision/w2n;", "l0", "()Ljava/util/List;", "", "D0", "()Ljava/lang/Object;", "t0", "k0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j0", "Lcom/coui/appcompat/scrollview/COUIScrollView;", "scrollView", "Lcom/heytap/health/watch/watchface/business/view/ColorPickerView;", "colorPicker", "revealMarginDp", "w0", "(Lcom/coui/appcompat/scrollview/COUIScrollView;Lcom/heytap/health/watch/watchface/business/view/ColorPickerView;I)V", "u0", "(Landroid/view/View;)I", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateEditViewModel;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "p0", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateEditViewModel;", "templateViewModel", "", "n0", "()Ljava/lang/String;", "elementId", "Lcom/oplus/aiunit/vision/qnm;", "o0", "()Lcom/oplus/aiunit/vision/qnm;", "template", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "m0", "()Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "j", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseTemplateTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseTemplateTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/BaseTemplateTabFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,205:1\n172#2,9:206\n1#3:215\n1#3:229\n774#4:216\n865#4,2:217\n1617#4,9:219\n1869#4:228\n1870#4:230\n1626#4:231\n*S KotlinDebug\n*F\n+ 1 BaseTemplateTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/BaseTemplateTabFragment\n*L\n34#1:206,9\n186#1:229\n181#1:216\n181#1:217,2\n186#1:219,9\n186#1:228\n186#1:230\n186#1:231\n*E\n"})
/* loaded from: classes2.dex */
public abstract class BaseTemplateTabFragment extends Fragment {
    public static final int k = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy templateViewModel;

    public BaseTemplateTabFragment() {
        this(0, 1, null);
    }

    public static final void A0(COUIScrollView cOUIScrollView, BaseTemplateTabFragment baseTemplateTabFragment, ColorPickerView colorPickerView, int i) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        B0(cOUIScrollView, baseTemplateTabFragment, colorPickerView, i, false);
    }

    public static final void B0(COUIScrollView cOUIScrollView, BaseTemplateTabFragment baseTemplateTabFragment, ColorPickerView colorPickerView, int i, boolean z) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        View childAt = cOUIScrollView.getChildAt(0);
        if (childAt == null) {
            return;
        }
        int iU0 = baseTemplateTabFragment.u0(cOUIScrollView);
        int iCoerceAtLeast = RangesKt.coerceAtLeast(cOUIScrollView.getHeight() - iU0, 0);
        if (iCoerceAtLeast <= 0) {
            return;
        }
        int iG0 = colorPickerView.g0();
        int i2 = iU0 + i;
        if (childAt.getPaddingBottom() < i2) {
            childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i2);
        }
        int iCoerceIn = RangesKt.coerceIn(((colorPickerView.getBottom() + iG0) + i) - iCoerceAtLeast, 0, RangesKt.coerceAtLeast(childAt.getHeight() - cOUIScrollView.getHeight(), 0));
        if (iCoerceIn > cOUIScrollView.getScrollY()) {
            if (z) {
                cOUIScrollView.smoothScrollTo(0, iCoerceIn);
            } else {
                cOUIScrollView.scrollTo(0, iCoerceIn);
            }
        }
    }

    public static final void s0(BaseTemplateTabFragment baseTemplateTabFragment, View view) {
        baseTemplateTabFragment.r0();
    }

    public static /* synthetic */ void x0(BaseTemplateTabFragment baseTemplateTabFragment, COUIScrollView cOUIScrollView, ColorPickerView colorPickerView, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: revealColorPickerSeekBar");
        }
        if ((i2 & 4) != 0) {
            i = 8;
        }
        baseTemplateTabFragment.w0(cOUIScrollView, colorPickerView, i);
    }

    public static final void y0(ColorPickerView colorPickerView, COUIScrollView cOUIScrollView, BaseTemplateTabFragment baseTemplateTabFragment, int i, View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        B0(cOUIScrollView, baseTemplateTabFragment, colorPickerView, i, false);
        if (colorPickerView.g0() <= 0) {
            int i10 = R$id.color_picker;
            Object tag = colorPickerView.getTag(i10);
            View.OnLayoutChangeListener onLayoutChangeListener = tag instanceof View.OnLayoutChangeListener ? (View.OnLayoutChangeListener) tag : null;
            if (onLayoutChangeListener != null) {
                colorPickerView.removeOnLayoutChangeListener(onLayoutChangeListener);
                colorPickerView.setTag(i10, null);
            }
            B0(cOUIScrollView, baseTemplateTabFragment, colorPickerView, i, true);
        }
    }

    @Nullable
    public Object D0() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean F0() {
        FragmentActivity activity = getActivity();
        TemplateEditActivity templateEditActivity = activity instanceof TemplateEditActivity ? (TemplateEditActivity) activity : null;
        if (templateEditActivity == null || !((TemplateEditPresenter) templateEditActivity.pa()).getIsTransferring()) {
            return false;
        }
        iin.e(getString(R$string.watch_face_album_operate_no_allow));
        return true;
    }

    @Nullable
    public final n7n G0() {
        qnm qnmVarO0 = o0();
        if (qnmVarO0 == null) {
            return null;
        }
        qym qymVarO = qnmVarO0.o(n0());
        n7n n7nVar = qymVarO instanceof n7n ? (n7n) qymVarO : null;
        return n7nVar == null ? qnmVarO0.getTextPalette() : n7nVar;
    }

    @Nullable
    public final hen H0() {
        qnm qnmVarO0 = o0();
        if (qnmVarO0 == null) {
            return null;
        }
        qym qymVarO = qnmVarO0.o(n0());
        hen henVar = qymVarO instanceof hen ? (hen) qymVarO : null;
        return henVar == null ? qnmVarO0.getTimePalette() : henVar;
    }

    @Nullable
    public final rpp I0() {
        qnm qnmVarO0 = o0();
        if (qnmVarO0 == null) {
            return null;
        }
        qym qymVarO = qnmVarO0.o(n0());
        rpp rppVar = qymVarO instanceof rpp ? (rpp) qymVarO : null;
        return rppVar == null ? qnmVarO0.getWidgetPalette() : rppVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j0(@NotNull Continuation<? super Boolean> continuation) {
        BaseTemplateTabFragment$awaitPreviewFramesReady$1 baseTemplateTabFragment$awaitPreviewFramesReady$1;
        if (continuation instanceof BaseTemplateTabFragment$awaitPreviewFramesReady$1) {
            baseTemplateTabFragment$awaitPreviewFramesReady$1 = (BaseTemplateTabFragment$awaitPreviewFramesReady$1) continuation;
            int i = baseTemplateTabFragment$awaitPreviewFramesReady$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                baseTemplateTabFragment$awaitPreviewFramesReady$1.label = i - Integer.MIN_VALUE;
            } else {
                baseTemplateTabFragment$awaitPreviewFramesReady$1 = new BaseTemplateTabFragment$awaitPreviewFramesReady$1(this, continuation);
            }
        }
        Object objWithTimeoutOrNull = baseTemplateTabFragment$awaitPreviewFramesReady$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = baseTemplateTabFragment$awaitPreviewFramesReady$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            BaseTemplateTabFragment$awaitPreviewFramesReady$2 baseTemplateTabFragment$awaitPreviewFramesReady$2 = new BaseTemplateTabFragment$awaitPreviewFramesReady$2(this, null);
            baseTemplateTabFragment$awaitPreviewFramesReady$1.label = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(15000L, baseTemplateTabFragment$awaitPreviewFramesReady$2, baseTemplateTabFragment$awaitPreviewFramesReady$1);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
        }
        return Boxing.boxBoolean(objWithTimeoutOrNull != null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k0(@NotNull Continuation<? super Boolean> continuation) {
        BaseTemplateTabFragment$awaitSamplingImageReady$1 baseTemplateTabFragment$awaitSamplingImageReady$1;
        if (continuation instanceof BaseTemplateTabFragment$awaitSamplingImageReady$1) {
            baseTemplateTabFragment$awaitSamplingImageReady$1 = (BaseTemplateTabFragment$awaitSamplingImageReady$1) continuation;
            int i = baseTemplateTabFragment$awaitSamplingImageReady$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                baseTemplateTabFragment$awaitSamplingImageReady$1.label = i - Integer.MIN_VALUE;
            } else {
                baseTemplateTabFragment$awaitSamplingImageReady$1 = new BaseTemplateTabFragment$awaitSamplingImageReady$1(this, continuation);
            }
        }
        Object objWithTimeoutOrNull = baseTemplateTabFragment$awaitSamplingImageReady$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = baseTemplateTabFragment$awaitSamplingImageReady$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            BaseTemplateTabFragment$awaitSamplingImageReady$2 baseTemplateTabFragment$awaitSamplingImageReady$2 = new BaseTemplateTabFragment$awaitSamplingImageReady$2(this, null);
            baseTemplateTabFragment$awaitSamplingImageReady$1.label = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(15000L, baseTemplateTabFragment$awaitSamplingImageReady$2, baseTemplateTabFragment$awaitSamplingImageReady$1);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
        }
        return Boxing.boxBoolean(objWithTimeoutOrNull != null);
    }

    @NotNull
    public List<TemplateUiSection> l0() {
        return CollectionsKt.emptyList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final Proto.DeviceInfo m0() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity");
        return ((TemplateEditPresenter) ((TemplateEditActivity) fragmentActivityRequireActivity).pa()).s();
    }

    @NotNull
    public final String n0() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("arg_element_id") : null;
        return string == null ? "" : string;
    }

    @Nullable
    public final qnm o0() {
        return p0().c1();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("arg_title") : null;
        if (string == null) {
            string = "";
        }
        String str = StringsKt.isBlank(string) ? "" : string;
        TextView textView = (TextView) view.findViewById(R$id.tv_tab_title);
        if (textView != null) {
            textView.setText(str);
        }
        Button button = (Button) view.findViewById(R$id.btn_test);
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.gf1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BaseTemplateTabFragment.s0(this.i, view2);
                }
            });
        }
    }

    @NotNull
    public final TemplateEditViewModel p0() {
        return (TemplateEditViewModel) this.templateViewModel.getValue();
    }

    @Nullable
    public final com.heytap.health.watchface.business.creation.category.template.engine.palette.a q0() {
        qnm qnmVarO0 = o0();
        if (qnmVarO0 == null) {
            return null;
        }
        qym qymVarO = qnmVarO0.o(n0());
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a aVar = qymVarO instanceof com.heytap.health.watchface.business.creation.category.template.engine.palette.a ? (com.heytap.health.watchface.business.creation.category.template.engine.palette.a) qymVarO : null;
        return aVar == null ? qnmVarO0.getImagePalette() : aVar;
    }

    public void r0() {
    }

    public final void t0() {
        wuh.a.b(l0(), D0());
    }

    public final int u0(@NotNull View scrollView) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return 0;
        }
        List listListOf = CollectionsKt.listOf(activity.findViewById(R$id.progress_view));
        ArrayList<View> arrayList = new ArrayList();
        for (Object obj : listListOf) {
            View view = (View) obj;
            if (view != null && view.isShown()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return 0;
        }
        int[] iArr = new int[2];
        scrollView.getLocationOnScreen(iArr);
        int height = iArr[1] + scrollView.getHeight();
        ArrayList arrayList2 = new ArrayList();
        for (View view2 : arrayList) {
            if (view2 == null) {
                numValueOf = null;
            } else {
                int[] iArr2 = new int[2];
                view2.getLocationOnScreen(iArr2);
                numValueOf = Integer.valueOf(iArr2[1]);
            }
            if (numValueOf != null) {
                arrayList2.add(numValueOf);
            }
        }
        Integer num = (Integer) CollectionsKt.minOrNull((Iterable) arrayList2);
        if (num != null) {
            return RangesKt.coerceIn(height - num.intValue(), 0, scrollView.getHeight());
        }
        return 0;
    }

    public final void w0(@NotNull final COUIScrollView scrollView, @NotNull final ColorPickerView colorPicker, int revealMarginDp) {
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        Intrinsics.checkNotNullParameter(colorPicker, "colorPicker");
        final int iRoundToInt = MathKt.roundToInt(revealMarginDp * getResources().getDisplayMetrics().density);
        int i = R$id.color_picker;
        Object tag = colorPicker.getTag(i);
        View.OnLayoutChangeListener onLayoutChangeListener = tag instanceof View.OnLayoutChangeListener ? (View.OnLayoutChangeListener) tag : null;
        if (onLayoutChangeListener != null) {
            colorPicker.removeOnLayoutChangeListener(onLayoutChangeListener);
        }
        View.OnLayoutChangeListener onLayoutChangeListener2 = new View.OnLayoutChangeListener() { // from class: com.oplus.aiunit.vision.hf1
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
                BaseTemplateTabFragment.y0(colorPicker, scrollView, this, iRoundToInt, view, i2, i3, i4, i5, i6, i7, i8, i9);
            }
        };
        colorPicker.setTag(i, onLayoutChangeListener2);
        colorPicker.addOnLayoutChangeListener(onLayoutChangeListener2);
        colorPicker.requestLayout();
        colorPicker.post(new Runnable() { // from class: com.oplus.aiunit.vision.if1
            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
                BaseTemplateTabFragment.A0(scrollView, this, colorPicker, iRoundToInt);
            }
        });
    }

    public /* synthetic */ BaseTemplateTabFragment(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? R$layout.watch_face_fragment_template_tab_placeholder : i);
    }

    public BaseTemplateTabFragment(@LayoutRes int i) {
        super(i);
        final Function0 function0 = null;
        this.templateViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(TemplateEditViewModel.class), new Function0<ViewModelStore>() { // from class: com.heytap.health.watchface.business.creation.category.template.fragment.BaseTemplateTabFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<CreationExtras>() { // from class: com.heytap.health.watchface.business.creation.category.template.fragment.BaseTemplateTabFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = function0;
                if (function02 != null && (creationExtras = (CreationExtras) function02.invoke()) != null) {
                    return creationExtras;
                }
                CreationExtras defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.heytap.health.watchface.business.creation.category.template.fragment.BaseTemplateTabFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = this.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
    }
}
