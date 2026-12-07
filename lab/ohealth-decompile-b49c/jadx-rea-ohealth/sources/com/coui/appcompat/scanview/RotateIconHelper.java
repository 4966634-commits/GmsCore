package com.coui.appcompat.scanview;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.scanview.RotateIconHelper;
import com.coui.appcompat.scanview.RotateLottieAnimationView;
import com.oplus.aiunit.vision.ugd;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ%\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\nJ\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u001b\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/coui/appcompat/scanview/RotateIconHelper;", "", "<init>", "()V", "Lcom/coui/appcompat/scanview/RotateLottieAnimationView;", "torchIv", "Lcom/oplus/aiunit/vision/ugd;", "onTorchStateChangeListener", "", "f", "(Lcom/coui/appcompat/scanview/RotateLottieAnimationView;Lcom/oplus/aiunit/vision/ugd;)V", "Lcom/coui/appcompat/scanview/TorchTipGroup;", "torchTipGroup", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/coui/appcompat/scanview/TorchTipGroup;Lcom/coui/appcompat/scanview/RotateLottieAnimationView;Lcom/oplus/aiunit/vision/ugd;)V", "ivAlbum", "Landroid/view/View$OnClickListener;", "onClickAlbumAction", "d", "(Lcom/coui/appcompat/scanview/RotateLottieAnimationView;Landroid/view/View$OnClickListener;)V", "j", "animationView", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/coui/appcompat/scanview/RotateLottieAnimationView;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "isTorchOn", "()Z", "k", "(Z)V", "b", "coui-support-scanview_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class RotateIconHelper {

    /* renamed from: a, reason: from kotlin metadata */
    public boolean isTorchOn;

    public static final boolean e(PressFeedbackHelper pressFeedbackHelper, RotateLottieAnimationView ivAlbum, View.OnClickListener onClickAlbumAction, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(pressFeedbackHelper, "$pressFeedbackHelper");
        Intrinsics.checkNotNullParameter(ivAlbum, "$ivAlbum");
        Intrinsics.checkNotNullParameter(onClickAlbumAction, "$onClickAlbumAction");
        int action = motionEvent.getAction();
        if (action == 0) {
            PressFeedbackHelper.d(pressFeedbackHelper, true, ivAlbum, null, 4, null);
            return true;
        }
        if (action != 1) {
            return false;
        }
        PressFeedbackHelper.d(pressFeedbackHelper, false, ivAlbum, null, 4, null);
        onClickAlbumAction.onClick(ivAlbum);
        return false;
    }

    public static final boolean g(PressFeedbackHelper pressFeedbackHelper, RotateLottieAnimationView torchIv, RotateIconHelper this$0, ugd onTorchStateChangeListener, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(pressFeedbackHelper, "$pressFeedbackHelper");
        Intrinsics.checkNotNullParameter(torchIv, "$torchIv");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(onTorchStateChangeListener, "$onTorchStateChangeListener");
        int action = motionEvent.getAction();
        if (action == 0) {
            PressFeedbackHelper.d(pressFeedbackHelper, true, torchIv, null, 4, null);
            return true;
        }
        if (action != 1) {
            return false;
        }
        PressFeedbackHelper.d(pressFeedbackHelper, false, torchIv, null, 4, null);
        this$0.j(torchIv, onTorchStateChangeListener);
        return false;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void d(@NotNull final RotateLottieAnimationView ivAlbum, @NotNull final View.OnClickListener onClickAlbumAction) {
        Intrinsics.checkNotNullParameter(ivAlbum, "ivAlbum");
        Intrinsics.checkNotNullParameter(onClickAlbumAction, "onClickAlbumAction");
        final PressFeedbackHelper pressFeedbackHelper = new PressFeedbackHelper();
        ivAlbum.setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.w5h
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return RotateIconHelper.e(pressFeedbackHelper, ivAlbum, onClickAlbumAction, view, motionEvent);
            }
        });
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void f(@NotNull final RotateLottieAnimationView torchIv, @NotNull final ugd onTorchStateChangeListener) {
        Intrinsics.checkNotNullParameter(torchIv, "torchIv");
        Intrinsics.checkNotNullParameter(onTorchStateChangeListener, "onTorchStateChangeListener");
        final PressFeedbackHelper pressFeedbackHelper = new PressFeedbackHelper();
        torchIv.setOnTouchListener(new View.OnTouchListener(torchIv, this, onTorchStateChangeListener) { // from class: com.oplus.aiunit.vision.v5h
            public final /* synthetic */ RotateLottieAnimationView j;
            public final /* synthetic */ RotateIconHelper k;

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return RotateIconHelper.g(this.i, this.j, this.k, null, view, motionEvent);
            }
        });
    }

    public final void h(@NotNull final TorchTipGroup torchTipGroup, @NotNull final RotateLottieAnimationView torchIv, @NotNull final ugd onTorchStateChangeListener) {
        Intrinsics.checkNotNullParameter(torchTipGroup, "torchTipGroup");
        Intrinsics.checkNotNullParameter(torchIv, "torchIv");
        Intrinsics.checkNotNullParameter(onTorchStateChangeListener, "onTorchStateChangeListener");
        final PressFeedbackHelper pressFeedbackHelper = new PressFeedbackHelper();
        final PressFeedbackHelper pressFeedbackHelper2 = new PressFeedbackHelper();
        torchTipGroup.d(new Function0<Unit>() { // from class: com.coui.appcompat.scanview.RotateIconHelper$bindTorchTipTouchEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                View viewI = torchTipGroup.i();
                if (viewI != null) {
                    PressFeedbackHelper.d(pressFeedbackHelper, true, viewI, null, 4, null);
                }
            }
        }, new Function0<Unit>(pressFeedbackHelper2, torchIv, pressFeedbackHelper, this, onTorchStateChangeListener) { // from class: com.coui.appcompat.scanview.RotateIconHelper$bindTorchTipTouchEvent$2
            final /* synthetic */ ugd $onTorchStateChangeListener;
            final /* synthetic */ PressFeedbackHelper $torchIconPressHelper;
            final /* synthetic */ RotateLottieAnimationView $torchIv;
            final /* synthetic */ PressFeedbackHelper $torchTipGroupPressHelper;
            final /* synthetic */ RotateIconHelper this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                View viewI = this.$torchTipGroup.i();
                if (viewI != null) {
                    PressFeedbackHelper.d(this.$torchTipGroupPressHelper, false, viewI, null, 4, null);
                }
                PressFeedbackHelper pressFeedbackHelper3 = this.$torchIconPressHelper;
                RotateLottieAnimationView rotateLottieAnimationView = this.$torchIv;
                pressFeedbackHelper3.c(true, rotateLottieAnimationView, new Function0<Unit>(rotateLottieAnimationView, this.this$0, null) { // from class: com.coui.appcompat.scanview.RotateIconHelper$bindTorchTipTouchEvent$2.2
                    final /* synthetic */ ugd $onTorchStateChangeListener;
                    final /* synthetic */ RotateLottieAnimationView $torchIv;
                    final /* synthetic */ RotateIconHelper this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        PressFeedbackHelper.d(this.$torchIconPressHelper, false, this.$torchIv, null, 4, null);
                        this.this$0.j(this.$torchIv, null);
                    }
                });
            }
        });
    }

    public final void i(RotateLottieAnimationView animationView) {
        if (this.isTorchOn) {
            animationView.u();
        } else {
            animationView.t();
            animationView.setFrame(0);
        }
    }

    public final void j(RotateLottieAnimationView torchIv, ugd onTorchStateChangeListener) {
        if (onTorchStateChangeListener.a(!this.isTorchOn)) {
            this.isTorchOn = !this.isTorchOn;
            i(torchIv);
        }
    }

    public final void k(boolean z) {
        this.isTorchOn = z;
    }
}
