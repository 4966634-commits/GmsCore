package com.heytap.health.dataShare.tipcard;

import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.sp.MultiProgressDataStoreRepository;
import com.heytap.health.dataShare.GoogleFitConnectActivity;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.health.dataShare.tipcard.TipContract;
import com.heytap.health.health.impl.R$drawable;
import com.heytap.health.health.impl.R$string;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.rca;
import com.platform.account.webview.constant.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010\u0010\u001a\u00020\u000eH\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\b\u0010\u0014\u001a\u00020\fH\u0016J\b\u0010\u0015\u001a\u00020\u000eH\u0016J\u0010\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/dataShare/tipcard/TipPresenter;", "Lcom/heytap/health/dataShare/tipcard/TipContract$Presenter;", "context", "Landroid/content/Context;", "view", "Lcom/heytap/health/dataShare/tipcard/TipContract$View;", "<init>", "(Landroid/content/Context;Lcom/heytap/health/dataShare/tipcard/TipContract$View;)V", "getContext", "()Landroid/content/Context;", "mView", "mTipPosition", "", Constants.JsbConstants.METHOD_REFRESH, "", "showGoogleFit", "showStrava", "canShowStrava", "", TtmlNode.START, "getTipPosition", "ignore", "authorization", "Companion", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class TipPresenter implements TipContract.Presenter {
    public static final int DEFAULT = -1;
    public static final int GOOGLE_FIT = 1;
    public static final int STRAVA = 2;

    @NotNull
    public static final String STRAVA_PACKAGE_NAME = "com.strava";

    @NotNull
    public static final String TAG = "TipPresenter";

    @NotNull
    private final Context context;
    private int mTipPosition;

    @NotNull
    private final TipContract.View mView;
    public static final int $stable = 8;

    public TipPresenter(@NotNull Context context, @NotNull TipContract.View view) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        this.context = context;
        this.mView = view;
        this.mTipPosition = -1;
    }

    private final boolean canShowStrava() {
        MultiProgressDataStoreRepository.Companion companion = MultiProgressDataStoreRepository.INSTANCE;
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        return companion.a(contextA, "strava").l("strava_connect_state", 0) == 0 && rca.c(this.context, STRAVA_PACKAGE_NAME);
    }

    private final void showGoogleFit() {
        if (hnh.l().h("google_fit_ignore", false)) {
            showStrava();
            return;
        }
        f2b.o(TAG, "showGoogleFit()");
        this.mView.updateIcon(R$drawable.health_ic_google_fit_small);
        this.mView.updateTitle(R$string.health_google_fit_share, new Object[0]);
        this.mView.updateContent(R$string.health_sync_to_google_fit, new Object[0]);
        this.mView.updatePositive(R$string.health_go_to_set);
        this.mView.refreshUI();
        this.mTipPosition = 1;
    }

    private final void showStrava() {
        if (hnh.l().h("strava_ignore", false) || !canShowStrava()) {
            f2b.o(TAG, "show nothing!");
            this.mView.setVisibility(false);
            this.mView.refreshUI();
            return;
        }
        f2b.o(TAG, "showStrava()");
        this.mView.updateIcon(R$drawable.strava_icon);
        this.mView.updateTitle(R$string.health_strava_title, new Object[0]);
        this.mView.updateContent(R$string.health_strava_sub_title, new Object[0]);
        this.mView.updatePositive(R$string.health_go_to_set);
        this.mView.refreshUI();
        this.mTipPosition = 2;
    }

    @Override // com.heytap.health.dataShare.tipcard.TipContract.Presenter
    public void authorization(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        f2b.o(TAG, "authorization mTipPosition = " + this.mTipPosition);
        int i = this.mTipPosition;
        if (i == 1) {
            context.startActivity(new Intent(context, (Class<?>) GoogleFitConnectActivity.class));
            hnh.l().D("google_fit_ignore", true);
            showStrava();
        } else {
            if (i != 2) {
                this.mView.setVisibility(false);
                return;
            }
            context.startActivity(new Intent(context, (Class<?>) StravaActivity.class));
            hnh.l().D("strava_ignore", true);
            this.mView.setVisibility(false);
        }
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Override // com.heytap.health.dataShare.tipcard.TipContract.Presenter
    /* renamed from: getTipPosition, reason: from getter */
    public int getMTipPosition() {
        return this.mTipPosition;
    }

    @Override // com.heytap.health.dataShare.tipcard.TipContract.Presenter
    public void ignore() {
        f2b.o(TAG, "ignore mTipPosition = " + this.mTipPosition);
        int i = this.mTipPosition;
        if (i == 1) {
            hnh.l().D("google_fit_ignore", true);
            showStrava();
        } else if (i != 2) {
            this.mView.setVisibility(false);
            this.mView.refreshUI();
        } else {
            hnh.l().D("strava_ignore", true);
            this.mView.setVisibility(false);
            this.mView.refreshUI();
        }
    }

    @Override // com.heytap.health.dataShare.tipcard.TipContract.Presenter
    public void refresh() {
        showGoogleFit();
    }

    @Override // com.heytap.health.dataShare.tipcard.TipContract.Presenter, com.oplus.aiunit.vision.bd1
    public void start() {
    }
}
