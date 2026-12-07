package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.AspectFrameLayout;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateStrokeParams;
import com.heytap.sporthealth.blib.adapter.face.IRecvDataDiff;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.holder.JViewHolder;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0018\b\u0087\b\u0018\u0000 G2\u00020\u0001:\u0001,B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ?\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\b2\u0010\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u00132\f\u0010\u0017\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001f\u0010 J#\u0010!\u001a\u00020\u001e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b!\u0010 J\u001a\u0010#\u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010\u000fJ\u0010\u0010&\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b&\u0010'J'\u0010,\u001a\u00020\u00182\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020\bH\u0002¢\u0006\u0004\b,\u0010-J\u0019\u00101\u001a\u0002002\b\u0010/\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b1\u00102R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010\u000fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010'R\u0014\u0010F\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\bE\u0010C¨\u0006H"}, d2 = {"Lcom/oplus/aiunit/vision/t4a;", "Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "Lcom/heytap/health/watch/watchface/business/album/bean/ImageItem;", "imageItem", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "template", "", "imageIndex", "", "optionName", "<init>", "(Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Lcom/heytap/health/watch/watchface/business/album/bean/ImageItem;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ILjava/lang/String;)V", "bindLayout", "()I", "Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;", "holder", "position", "", "", "payloads", "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "viewClickListener", "", "onBindViewHolder", "(Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;ILjava/util/List;Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;)V", "Lcom/heytap/sporthealth/blib/adapter/face/IRecvDataDiff;", "oldData", "newData", "", "areContentsTheSame", "(Lcom/heytap/sporthealth/blib/adapter/face/IRecvDataDiff;Lcom/heytap/sporthealth/blib/adapter/face/IRecvDataDiff;)Z", "areItemsTheSame", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "()Ljava/lang/String;", "Lcom/coui/appcompat/imageview/COUIRoundImageView;", "view", "isRound", "radiusPx", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/coui/appcompat/imageview/COUIRoundImageView;ZI)V", "Landroid/graphics/Bitmap;", "bitmap", "", "d", "(Landroid/graphics/Bitmap;)J", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "getDeviceInfo", "()Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "j", "Lcom/heytap/health/watch/watchface/business/album/bean/ImageItem;", "getImageItem", "()Lcom/heytap/health/watch/watchface/business/album/bean/ImageItem;", "k", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "c", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", CmcdData.STREAM_TYPE_LIVE, "I", "b", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/String;", "getOptionName", "n", "TAG", "o", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImgAlbumItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImgAlbumItem.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/ImgAlbumItem\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n*L\n1#1,164:1\n1#2:165\n200#3:166\n200#3:167\n200#3:168\n*S KotlinDebug\n*F\n+ 1 ImgAlbumItem.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/ImgAlbumItem\n*L\n120#1:166\n121#1:167\n141#1:168\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.t4a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ImgAlbumItem extends JViewBean {
    public static final int p = 8;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    public final Proto.DeviceInfo deviceInfo;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    public final ImageItem imageItem;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @Nullable
    public final TemplateImageItem template;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final int imageIndex;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @Nullable
    public final String optionName;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "ImgAlbumItem";

    public ImgAlbumItem(@Nullable Proto.DeviceInfo deviceInfo, @Nullable ImageItem imageItem, @Nullable TemplateImageItem templateImageItem, int i, @Nullable String str) {
        this.deviceInfo = deviceInfo;
        this.imageItem = imageItem;
        this.template = templateImageItem;
        this.imageIndex = i;
        this.optionName = str;
    }

    public final void a(COUIRoundImageView view, boolean isRound, int radiusPx) {
        if (isRound) {
            view.setType(0);
        } else {
            view.setType(1);
            view.setBorderRectRadius(radiusPx);
        }
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean, com.heytap.sporthealth.blib.adapter.face.IRecvDataDiff
    public boolean areContentsTheSame(@Nullable IRecvDataDiff oldData, @Nullable IRecvDataDiff newData) {
        if (!(oldData instanceof ImgAlbumItem)) {
            oldData = null;
        }
        ImgAlbumItem imgAlbumItem = (ImgAlbumItem) oldData;
        if (imgAlbumItem == null) {
            return false;
        }
        if (!(newData instanceof ImgAlbumItem)) {
            newData = null;
        }
        ImgAlbumItem imgAlbumItem2 = (ImgAlbumItem) newData;
        if (imgAlbumItem2 == null) {
            return false;
        }
        TemplateImageItem templateImageItem = imgAlbumItem.template;
        TemplateImageItem templateImageItem2 = imgAlbumItem2.template;
        if (Intrinsics.areEqual(imgAlbumItem.imageItem, imgAlbumItem2.imageItem) && imgAlbumItem.imageIndex == imgAlbumItem2.imageIndex && Intrinsics.areEqual(imgAlbumItem.optionName, imgAlbumItem2.optionName)) {
            if (Intrinsics.areEqual(templateImageItem != null ? Long.valueOf(templateImageItem.getEditVersion()) : null, templateImageItem2 != null ? Long.valueOf(templateImageItem2.getEditVersion()) : null)) {
                if (Intrinsics.areEqual(templateImageItem != null ? templateImageItem.getFgPath() : null, templateImageItem2 != null ? templateImageItem2.getFgPath() : null)) {
                    if (Intrinsics.areEqual(templateImageItem != null ? templateImageItem.getBgPath() : null, templateImageItem2 != null ? templateImageItem2.getBgPath() : null)) {
                        if (Intrinsics.areEqual(templateImageItem != null ? templateImageItem.getCover() : null, templateImageItem2 != null ? templateImageItem2.getCover() : null)) {
                            if (Intrinsics.areEqual(templateImageItem != null ? Boolean.valueOf(templateImageItem.getCutoutEnabled()) : null, templateImageItem2 != null ? Boolean.valueOf(templateImageItem2.getCutoutEnabled()) : null)) {
                                if (Intrinsics.areEqual(templateImageItem != null ? templateImageItem.getBgColor() : null, templateImageItem2 != null ? templateImageItem2.getBgColor() : null)) {
                                    if (Intrinsics.areEqual(templateImageItem != null ? templateImageItem.getStrokeParams() : null, templateImageItem2 != null ? templateImageItem2.getStrokeParams() : null)) {
                                        if (d(templateImageItem != null ? templateImageItem.getBorder() : null) == d(templateImageItem2 != null ? templateImageItem2.getBorder() : null)) {
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean, com.heytap.sporthealth.blib.adapter.face.IRecvDataDiff
    public boolean areItemsTheSame(@Nullable IRecvDataDiff oldData, @Nullable IRecvDataDiff newData) {
        if (!(oldData instanceof ImgAlbumItem)) {
            oldData = null;
        }
        ImgAlbumItem imgAlbumItem = (ImgAlbumItem) oldData;
        if (!(newData instanceof ImgAlbumItem)) {
            newData = null;
        }
        return Intrinsics.areEqual(imgAlbumItem, (ImgAlbumItem) newData);
    }

    /* renamed from: b, reason: from getter */
    public final int getImageIndex() {
        return this.imageIndex;
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean
    public int bindLayout() {
        return com.heytap.health.watch.watchface.R$layout.watch_face_flexible_item_template_image_style;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final TemplateImageItem getTemplate() {
        return this.template;
    }

    public final long d(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return 0L;
        }
        return System.identityHashCode(bitmap);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(ImgAlbumItem.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.heytap.health.watchface.business.creation.category.template.fragment.image.ImgAlbumItem");
        ImgAlbumItem imgAlbumItem = (ImgAlbumItem) other;
        return Intrinsics.areEqual(this.imageItem, imgAlbumItem.imageItem) && this.imageIndex == imgAlbumItem.imageIndex && Intrinsics.areEqual(this.template, imgAlbumItem.template) && Intrinsics.areEqual(this.optionName, imgAlbumItem.optionName);
    }

    public int hashCode() {
        ImageItem imageItem = this.imageItem;
        int iHashCode = (((imageItem != null ? imageItem.hashCode() : 0) * 31) + this.imageIndex) * 31;
        TemplateImageItem templateImageItem = this.template;
        int iHashCode2 = (iHashCode + (templateImageItem != null ? templateImageItem.hashCode() : 0)) * 31;
        String str = this.optionName;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @Override // com.heytap.sporthealth.blib.adapter.face.IRecvData
    public void onBindViewHolder(@NotNull JViewHolder holder, int position, @Nullable List<? extends Object> payloads, @Nullable OnViewClickListener<?> viewClickListener) {
        String previewUrl;
        TemplateStrokeParams strokeParams;
        Intrinsics.checkNotNullParameter(holder, "holder");
        COUIRoundImageView cOUIRoundImageView = (COUIRoundImageView) holder.getView(com.heytap.health.watch.watchface.R$id.iv_img);
        Proto.DeviceInfo deviceInfo = this.deviceInfo;
        if (deviceInfo != null) {
            AspectFrameLayout aspectFrameLayout = (AspectFrameLayout) holder.getView(com.heytap.health.watch.watchface.R$id.asp);
            Proto.ScreenType screenType = deviceInfo.getScreenType();
            Proto.ScreenType screenType2 = Proto.ScreenType.SCREEN_TYPE_OVAL;
            if (screenType == screenType2) {
                aspectFrameLayout.setRatio(1.0f);
            }
            float fA = oth.a(cOUIRoundImageView.getContext(), 100.0f) / RangesKt.coerceAtLeast(deviceInfo.getScreenWidth(), 1.0f);
            boolean z = deviceInfo.getScreenType() == screenType2;
            int iCoerceAtLeast = RangesKt.coerceAtLeast(MathKt.roundToInt(deviceInfo.getScreenRadius() * fA), 0);
            Intrinsics.checkNotNull(cOUIRoundImageView);
            a(cOUIRoundImageView, z, iCoerceAtLeast);
        } else {
            hnp.b(this.TAG, "device info is null");
        }
        Boolean boolValueOf = null;
        cOUIRoundImageView.setImageDrawable(null);
        if (this.imageItem == null) {
            cOUIRoundImageView.setImageResource(com.heytap.health.watch.watchface.R$drawable.watch_face_flexible_add_photo);
        } else {
            TemplateImageItem templateImageItem = this.template;
            if (templateImageItem == null || (previewUrl = stm.a.n(templateImageItem)) == null) {
                previewUrl = this.imageItem.getPreviewUrl();
            }
            if (previewUrl == null || StringsKt.isBlank(previewUrl)) {
                cOUIRoundImageView.setImageResource(com.heytap.health.watch.watchface.R$drawable.watch_face_flexible_add_photo);
            } else {
                StringBuilder sb = new StringBuilder();
                TemplateImageItem templateImageItem2 = this.template;
                sb.append(templateImageItem2 != null ? templateImageItem2.getEditVersion() : 0L);
                sb.append('_');
                TemplateImageItem templateImageItem3 = this.template;
                String fgPath = templateImageItem3 != null ? templateImageItem3.getFgPath() : null;
                if (fgPath == null) {
                    fgPath = "";
                }
                sb.append(fgPath);
                sb.append('_');
                TemplateImageItem templateImageItem4 = this.template;
                String bgPath = templateImageItem4 != null ? templateImageItem4.getBgPath() : null;
                if (bgPath == null) {
                    bgPath = "";
                }
                sb.append(bgPath);
                sb.append('_');
                TemplateImageItem templateImageItem5 = this.template;
                String cover = templateImageItem5 != null ? templateImageItem5.getCover() : null;
                if (cover == null) {
                    cover = "";
                }
                sb.append(cover);
                sb.append('_');
                TemplateImageItem templateImageItem6 = this.template;
                sb.append(templateImageItem6 != null ? Boolean.valueOf(templateImageItem6.getCutoutEnabled()) : null);
                sb.append('_');
                TemplateImageItem templateImageItem7 = this.template;
                String bgColor = templateImageItem7 != null ? templateImageItem7.getBgColor() : null;
                if (bgColor == null) {
                    bgColor = "";
                }
                sb.append(bgColor);
                sb.append('_');
                TemplateImageItem templateImageItem8 = this.template;
                if (templateImageItem8 != null && (strokeParams = templateImageItem8.getStrokeParams()) != null) {
                    boolValueOf = Boolean.valueOf(strokeParams.getEnabled());
                }
                sb.append(boolValueOf);
                Intrinsics.checkNotNull(com.bumptech.glide.a.t(cOUIRoundImageView.getContext()).x(previewUrl).m0(new gcd(sb.toString())).o0(true).f(ta6.b).I0(cOUIRoundImageView));
            }
        }
        TextView textView = (TextView) holder.getView(com.heytap.health.watch.watchface.R$id.tv_item_title);
        String str = this.optionName;
        if (str == null || StringsKt.isBlank(str)) {
            textView.setVisibility(8);
            textView.setText("");
        } else {
            textView.setVisibility(0);
            textView.setText(this.optionName);
        }
    }

    @NotNull
    public String toString() {
        return "ImgAlbumItem(deviceInfo=" + this.deviceInfo + ", imageItem=" + this.imageItem + ", template=" + this.template + ", imageIndex=" + this.imageIndex + ", optionName=" + this.optionName + ")";
    }
}
