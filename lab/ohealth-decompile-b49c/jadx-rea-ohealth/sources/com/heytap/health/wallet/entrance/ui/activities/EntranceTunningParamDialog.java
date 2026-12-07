package com.heytap.health.wallet.entrance.ui.activities;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.panel.COUIBottomSheetBehavior;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.heytap.health.wallet.entrance.ui.activities.EntranceTunningParamDialog;
import com.heytap.health.wallet.entrance.vmodel.EntranceTunningParamVm;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.stc;
import com.oplus.aiunit.vision.y1b;
import com.oppo.lib.common.R;
import com.support.appcompat.R$id;
import com.support.panel.R$style;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Y\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0006*\u0001>\u0018\u00002\u00020\u0001:\u0001BB=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0011J\u000f\u0010\u0017\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0011J\u000f\u0010\u0018\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0011R\u001c\u0010\u001c\u001a\n \u0019*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001bR\u0018\u0010#\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001bR\u0018\u0010%\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010'R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010+R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010+R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00101\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u00100R\u0016\u00103\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00100R\u0016\u00105\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00100R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006C"}, d2 = {"Lcom/heytap/health/wallet/entrance/ui/activities/EntranceTunningParamDialog;", "Lcom/coui/appcompat/panel/COUIBottomSheetDialog;", "Landroid/content/Context;", "context", "", "appCode", "aid", "Lcom/heytap/health/wallet/entrance/ui/activities/EntranceTunningParamDialog$a;", "listener", "", "sumIndex", "Lcom/heytap/health/wallet/entrance/vmodel/EntranceTunningParamVm;", "viewModel", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/heytap/health/wallet/entrance/ui/activities/EntranceTunningParamDialog$a;ILcom/heytap/health/wallet/entrance/vmodel/EntranceTunningParamVm;)V", "", "n", "()V", "o", "currentIndex", TtmlNode.TAG_P, "(I)V", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.STREAMING_FORMAT_SS, "q", "kotlin.jvm.PlatformType", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "TAG", "j", "Landroid/content/Context;", "mContext", "k", "mAppCode", CmcdData.STREAM_TYPE_LIVE, "mAid", "Lcom/heytap/health/wallet/entrance/ui/activities/EntranceTunningParamDialog$a;", "mBackTunningParamListener", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "mTvTitleHint", "mTvSubTitleHint", "Lcom/coui/appcompat/button/COUIButton;", "Lcom/coui/appcompat/button/COUIButton;", "mBtnOpenFail", "mBtnOpenSuc", "r", "Lcom/heytap/health/wallet/entrance/vmodel/EntranceTunningParamVm;", "I", "mCurrentIndex", "t", "mTotleIndex", "u", "mCurrentTime", "", "v", "Z", "mParamSuc", "Landroid/os/Handler;", "w", "Landroid/os/Handler;", "mHandle", "com/heytap/health/wallet/entrance/ui/activities/EntranceTunningParamDialog$c", "x", "Lcom/heytap/health/wallet/entrance/ui/activities/EntranceTunningParamDialog$c;", "mCountDown", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "walletmain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class EntranceTunningParamDialog extends COUIBottomSheetDialog {

    /* renamed from: i, reason: from kotlin metadata */
    public final String TAG;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public Context mContext;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public String mAppCode;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public String mAid;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public a mBackTunningParamListener;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public TextView mTvTitleHint;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public TextView mTvSubTitleHint;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public COUIButton mBtnOpenFail;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public COUIButton mBtnOpenSuc;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final EntranceTunningParamVm viewModel;

    /* renamed from: s, reason: from kotlin metadata */
    public int mCurrentIndex;

    /* renamed from: t, reason: from kotlin metadata */
    public int mTotleIndex;

    /* renamed from: u, reason: from kotlin metadata */
    public int mCurrentTime;

    /* renamed from: v, reason: from kotlin metadata */
    public boolean mParamSuc;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final Handler mHandle;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public c mCountDown;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/wallet/entrance/ui/activities/EntranceTunningParamDialog$a;", "", "", "currentIndex", "", "isWorkSuc", "", "t3", "(IZ)V", "walletmain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void t3(int currentIndex, boolean isWorkSuc);
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/wallet/entrance/ui/activities/EntranceTunningParamDialog$b", "Lcom/oplus/aiunit/vision/stc;", "Landroid/view/View;", "v", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/view/View;)V", "walletmain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends stc {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.stc
        public void a(View v) {
            if (Intrinsics.areEqual(v, EntranceTunningParamDialog.this.mBtnOpenFail)) {
                EntranceTunningParamDialog.this.mHandle.removeCallbacks(EntranceTunningParamDialog.this.mCountDown);
                EntranceTunningParamDialog.this.q();
            } else if (Intrinsics.areEqual(v, EntranceTunningParamDialog.this.mBtnOpenSuc)) {
                EntranceTunningParamDialog.this.mHandle.removeCallbacks(EntranceTunningParamDialog.this.mCountDown);
                EntranceTunningParamDialog.this.s();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/heytap/health/wallet/entrance/ui/activities/EntranceTunningParamDialog$c", "Ljava/lang/Runnable;", "", "run", "()V", "walletmain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            COUIButton cOUIButton = EntranceTunningParamDialog.this.mBtnOpenFail;
            if (cOUIButton != null) {
                cOUIButton.setText(jf8.a().getString(R.string.entrance_open_door_fail, String.valueOf(EntranceTunningParamDialog.this.mCurrentTime)));
            }
            if (EntranceTunningParamDialog.this.mCurrentTime <= 0) {
                EntranceTunningParamDialog.this.q();
                return;
            }
            EntranceTunningParamDialog.this.mCurrentTime--;
            EntranceTunningParamDialog.this.mHandle.postDelayed(this, 1000L);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntranceTunningParamDialog(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable a aVar, int i, @NotNull EntranceTunningParamVm viewModel) {
        super(context, R$style.DefaultBottomSheetDialog);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.TAG = EntranceTunningParamDialog.class.getSimpleName();
        this.mContext = context;
        this.mAppCode = str;
        this.mAid = str2;
        this.mBackTunningParamListener = aVar;
        this.viewModel = viewModel;
        this.mCurrentIndex = 1;
        this.mTotleIndex = i;
        this.mCurrentTime = 5;
        this.mHandle = new Handler();
        this.mCountDown = new c();
        View viewInflate = View.inflate(this.mContext, R.layout.dialog_entrance_tunning_param, null);
        setContentView(viewInflate);
        this.mTvTitleHint = (TextView) viewInflate.findViewById(R.id.tv_title);
        this.mTvSubTitleHint = (TextView) viewInflate.findViewById(R.id.tv_subtitle);
        this.mBtnOpenFail = (COUIButton) viewInflate.findViewById(R.id.btn_fail);
        this.mBtnOpenSuc = (COUIButton) viewInflate.findViewById(R.id.btn_success);
        FrameLayout frameLayout = (FrameLayout) findViewById(R$id.design_bottom_sheet);
        if (frameLayout != null) {
            COUIBottomSheetBehavior cOUIBottomSheetBehaviorFrom = COUIBottomSheetBehavior.from(frameLayout);
            cOUIBottomSheetBehaviorFrom.setState(3);
            cOUIBottomSheetBehaviorFrom.setDraggable(false);
        }
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        n();
        o();
        m();
    }

    private final void n() {
        this.mCurrentTime = 8;
        this.mParamSuc = false;
        if (this.mCurrentIndex == 1) {
            TextView textView = this.mTvTitleHint;
            if (textView != null) {
                textView.setText(jf8.a().getResources().getString(R.string.entrance_tunning_first_hint, String.valueOf(this.mCurrentIndex), String.valueOf(this.mTotleIndex)));
            }
            TextView textView2 = this.mTvSubTitleHint;
            if (textView2 != null) {
                textView2.setText(jf8.a().getResources().getString(R.string.entrance_tunning_check_hint, String.valueOf(this.mCurrentIndex)));
            }
        } else {
            TextView textView3 = this.mTvTitleHint;
            if (textView3 != null) {
                textView3.setText(jf8.a().getResources().getString(R.string.entrance_tunning_durring_hint, String.valueOf(this.mCurrentIndex), String.valueOf(this.mCurrentIndex), String.valueOf(this.mTotleIndex)));
            }
            TextView textView4 = this.mTvSubTitleHint;
            if (textView4 != null) {
                textView4.setText(jf8.a().getResources().getString(R.string.entrance_tunning_check_hint, String.valueOf(this.mCurrentIndex)));
            }
        }
        COUIButton cOUIButton = this.mBtnOpenFail;
        if (cOUIButton != null) {
            cOUIButton.setText(jf8.a().getResources().getString(R.string.entrance_open_door_fail, String.valueOf(this.mCurrentTime)));
        }
    }

    private final void o() {
        b bVar = new b();
        COUIButton cOUIButton = this.mBtnOpenFail;
        if (cOUIButton != null) {
            cOUIButton.setOnClickListener(bVar);
        }
        COUIButton cOUIButton2 = this.mBtnOpenSuc;
        if (cOUIButton2 != null) {
            cOUIButton2.setOnClickListener(bVar);
        }
    }

    public static final void r(EntranceTunningParamDialog entranceTunningParamDialog) {
        a aVar = entranceTunningParamDialog.mBackTunningParamListener;
        if (aVar != null) {
            aVar.t3(entranceTunningParamDialog.mCurrentIndex, false);
        }
    }

    public final void m() {
        y1b.e(this.TAG, "initCountDown setEntranceParam index" + this.mCurrentIndex + " ,mCurrentTime " + this.mCurrentTime);
        this.viewModel.K(this.mAid, this.mAppCode, this.mCurrentIndex);
        this.mHandle.postDelayed(this.mCountDown, 1000L);
    }

    public final void p(int currentIndex) {
        this.mCurrentIndex = currentIndex + 1;
        y1b.e(this.TAG, "refreshDialog");
        n();
        m();
    }

    public final void q() {
        y1b.e(this.TAG, "resetCounter");
        this.mHandle.removeCallbacks(this.mCountDown);
        dismiss();
        this.mHandle.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.oy6
            @Override // java.lang.Runnable
            public final void run() {
                EntranceTunningParamDialog.r(this.i);
            }
        }, 1000L);
    }

    public final void s() {
        y1b.e(this.TAG, "success " + this.mCurrentIndex);
        this.mParamSuc = true;
        dismiss();
        a aVar = this.mBackTunningParamListener;
        if (aVar != null) {
            aVar.t3(this.mCurrentIndex, true);
        }
    }
}
