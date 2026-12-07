package com.heytap.health.dataShare.tipcard;

import android.content.Context;
import com.oplus.aiunit.vision.bd1;
import com.oplus.aiunit.vision.pf1;
import com.platform.account.webview.constant.Constants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/heytap/health/dataShare/tipcard/TipContract;", "", "View", "Presenter", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface TipContract {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H&¢\u0006\u0004\b\f\u0010\u0007¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/dataShare/tipcard/TipContract$Presenter;", "Lcom/oplus/aiunit/vision/bd1;", "", "getTipPosition", "()I", "", "ignore", "()V", "Landroid/content/Context;", "context", "authorization", "(Landroid/content/Context;)V", Constants.JsbConstants.METHOD_REFRESH, "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Presenter extends bd1 {
        void authorization(@NotNull Context context);

        int getTipPosition();

        void ignore();

        void refresh();

        @Override // com.oplus.aiunit.vision.bd1
        /* synthetic */ void start();
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00032\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\"\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ+\u0010\u000e\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00032\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\"\u00020\nH&¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0003H&¢\u0006\u0004\b\u0010\u0010\u0007J\u0017\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0003H&¢\u0006\u0004\b\u0012\u0010\u0007J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H&¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/heytap/health/dataShare/tipcard/TipContract$View;", "Lcom/oplus/aiunit/vision/pf1;", "Lcom/heytap/health/dataShare/tipcard/TipContract$Presenter;", "", "mIconResourceId", "", "updateIcon", "(I)V", "mContentTextId", "", "", "format", "updateTitle", "(I[Ljava/lang/Object;)V", "updateContent", "mNegativeTextId", "updateNegative", "mPositiveTextId", "updatePositive", "", "isShow", "setVisibility", "(Z)V", "refreshUI", "()V", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface View extends pf1<Presenter> {
        void refreshUI();

        @Override // com.oplus.aiunit.vision.pf1
        /* synthetic */ void setPresenter(Presenter presenter);

        void setVisibility(boolean isShow);

        void updateContent(int mContentTextId, @NotNull Object... format);

        void updateIcon(int mIconResourceId);

        void updateNegative(int mNegativeTextId);

        void updatePositive(int mPositiveTextId);

        void updateTitle(int mContentTextId, @NotNull Object... format);
    }
}
