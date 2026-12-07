package com.oplus.aiunit.vision;

import android.view.View;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.watch.watchface.business.flexible.bean.AlbumPhotoBean;
import com.heytap.health.watch.watchface.business.flexible.bean.ComplicationSummaryBean;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0002H&¢\u0006\u0004\b\u0012\u0010\u0007J/\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0005H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001e\u001a\u00020\u0013H&¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0005H&¢\u0006\u0004\b\"\u0010\u001dJ\u000f\u0010#\u001a\u00020\u0005H&¢\u0006\u0004\b#\u0010\u001d¨\u0006$À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/cp9;", "Lcom/oplus/aiunit/vision/gp9;", "", "Lcom/oplus/aiunit/vision/d40;", "previewList", "", "K6", "(Ljava/util/List;)V", "Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumPhotoBean;", "photoBean", "y9", "(Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumPhotoBean;)V", "", "styleColor", "f9", "(Ljava/lang/String;)V", "Lcom/heytap/health/watch/watchface/business/flexible/bean/ComplicationSummaryBean;", "complicationSummaryBeans", "c4", "", "stage", "str", "", "progress", "", XmlReader.VALUE_ENABLE, "g6", "(ILjava/lang/String;FZ)V", "T2", "()V", CityBean.POS, "Landroid/view/View;", "B7", "(I)Landroid/view/View;", "Y", "E8", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public interface cp9 extends gp9 {
    @Nullable
    View B7(int pos);

    void E8();

    void K6(@NotNull List<d40> previewList);

    void T2();

    void Y();

    void c4(@NotNull List<ComplicationSummaryBean> complicationSummaryBeans);

    void f9(@NotNull String styleColor);

    void g6(int stage, @NotNull String str, float progress, boolean enable);

    void y9(@NotNull AlbumPhotoBean photoBean);
}
