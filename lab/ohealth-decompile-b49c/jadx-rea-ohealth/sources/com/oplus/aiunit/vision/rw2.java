package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.wallet.bean.CardPackageListBean;
import com.heytap.health.wallet.bean.CardPackageRspVo;
import com.heytap.health.wallet.model.response.PayCardInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/rw2;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "walletmain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class rw2 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\fR\u0014\u0010\u0010\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\fR\u0014\u0010\u0012\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/rw2$a;", "", "<init>", "()V", "", "Lcom/heytap/health/wallet/bean/CardPackageRspVo;", "originalList", "Lcom/heytap/health/wallet/bean/CardPackageListBean;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "", "TYPE_EMPTY_VIEW", "I", "TYPE_RECYCLER_VIEW", "ITEM_TYPE_HEADER_TITLE", "ITEM_TYPE_HEADER_CARD", "ITEM_TYPE_CARD_TITLE", "ITEM_TYPE_BOTTOM_TITLE", "ITEM_TYPE_BOTTOM_CARD", "walletmain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.rw2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
        @JvmStatic
        @NotNull
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final List<CardPackageListBean> a(@NotNull List<? extends CardPackageRspVo> originalList) {
            Intrinsics.checkNotNullParameter(originalList, "originalList");
            ArrayList arrayList = new ArrayList();
            for (CardPackageRspVo cardPackageRspVo : originalList) {
                CardPackageListBean cardPackageListBean = new CardPackageListBean();
                if (cardPackageRspVo != null) {
                    cardPackageListBean.setName(cardPackageRspVo.getName());
                }
                if (cardPackageRspVo != null) {
                    cardPackageListBean.setSubName(cardPackageRspVo.getSubName());
                }
                if (cardPackageRspVo != null) {
                    cardPackageListBean.setCardType(cardPackageRspVo.getCardType());
                }
                if (cardPackageRspVo != null) {
                    cardPackageListBean.setPayCardInfos(cardPackageRspVo.getPayCardInfos());
                }
                if (cardPackageRspVo != null) {
                    if (cardPackageRspVo.getPayCardInfos() != null) {
                        List<PayCardInfo> payCardInfos = cardPackageRspVo.getPayCardInfos();
                        Intrinsics.checkNotNullExpressionValue(payCardInfos, "getPayCardInfos(...)");
                        if (payCardInfos.isEmpty()) {
                            cardPackageListBean.setViewType(1);
                        } else {
                            cardPackageListBean.setViewType(2);
                        }
                    }
                }
                arrayList.add(cardPackageListBean);
            }
            return arrayList;
        }

        public Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final List<CardPackageListBean> a(@NotNull List<? extends CardPackageRspVo> list) {
        return INSTANCE.a(list);
    }
}
