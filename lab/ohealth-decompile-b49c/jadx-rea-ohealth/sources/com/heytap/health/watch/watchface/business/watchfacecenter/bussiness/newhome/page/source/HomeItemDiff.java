package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.source;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import com.heytap.health.watch.watchface.business.watchfacecenter.net.bean.WatchFaceHomeCard;
import java.util.Objects;

/* loaded from: classes2.dex */
public class HomeItemDiff extends DiffUtil.ItemCallback<WatchFaceHomeCard> {
    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean areContentsTheSame(@NonNull WatchFaceHomeCard watchFaceHomeCard, @NonNull WatchFaceHomeCard watchFaceHomeCard2) {
        switch (watchFaceHomeCard.getCode()) {
            case 10001:
                return watchFaceHomeCard.getBanners().equals(watchFaceHomeCard2.getBanners());
            case 10002:
            case 10006:
            case 10011:
                return watchFaceHomeCard.getItems().equals(watchFaceHomeCard2.getItems());
            case 10003:
            case 10004:
            default:
                return false;
            case 10005:
                return d(watchFaceHomeCard, watchFaceHomeCard2);
            case 10007:
                return c(watchFaceHomeCard, watchFaceHomeCard2);
            case 10008:
                return watchFaceHomeCard.getMenuList().equals(watchFaceHomeCard2.getMenuList());
            case 10009:
                return watchFaceHomeCard.getTags().equals(watchFaceHomeCard2.getTags());
            case 10010:
                return Objects.equals(watchFaceHomeCard.getTitle(), watchFaceHomeCard2.getTitle());
        }
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean areItemsTheSame(@NonNull WatchFaceHomeCard watchFaceHomeCard, @NonNull WatchFaceHomeCard watchFaceHomeCard2) {
        return watchFaceHomeCard.getCode() == watchFaceHomeCard2.getCode();
    }

    public final boolean c(@NonNull WatchFaceHomeCard watchFaceHomeCard, @NonNull WatchFaceHomeCard watchFaceHomeCard2) {
        return Objects.equals(watchFaceHomeCard.getTitle(), watchFaceHomeCard2.getTitle()) && Objects.equals(watchFaceHomeCard.getSubTitle(), watchFaceHomeCard2.getSubTitle()) && Objects.equals(watchFaceHomeCard.getBackPicture(), watchFaceHomeCard2.getBackPicture()) && Objects.equals(watchFaceHomeCard.getThumbnailPic(), watchFaceHomeCard2.getThumbnailPic()) && Objects.equals(watchFaceHomeCard.getActionParam(), watchFaceHomeCard2.getActionParam()) && watchFaceHomeCard.getCreationWfType() == watchFaceHomeCard2.getCreationWfType();
    }

    public final boolean d(WatchFaceHomeCard watchFaceHomeCard, WatchFaceHomeCard watchFaceHomeCard2) {
        return Objects.equals(watchFaceHomeCard.getTitle(), watchFaceHomeCard2.getTitle()) && Objects.equals(watchFaceHomeCard.getSubTitle(), watchFaceHomeCard2.getSubTitle());
    }
}
